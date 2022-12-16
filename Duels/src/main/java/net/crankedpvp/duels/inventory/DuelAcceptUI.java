package net.crankedpvp.duels.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.MiscUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.struct.DuelManager;
import net.crankedpvp.duels.struct.DuelMatch;
import net.crankedpvp.duels.struct.DuelPlayer;
import net.crankedpvp.duels.struct.DuelSetting;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;

public class DuelAcceptUI {

    private boolean forceClose = false;
    private final EnumMap<DuelSetting, Boolean> currentSettings;

    @Getter
    private final Gui acceptUI;

    public DuelAcceptUI(DuelMatch duelMatch) {
        this.currentSettings = duelMatch.getSettings();
        this.acceptUI = new Gui(GuiType.HOPPER, "Duel Accept");
        this.acceptUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.acceptUI.setCloseGuiAction(inventoryCloseEvent -> {
            if(forceClose) return;
            DuelManager duelManager = DuelsPlugin.getInstance().getDuelManager();
            duelMatch.getTeamOne().getDuelPlayersAsPlayers().forEach(player -> {
                player.sendMessage(CC.translate(DuelManager.prefix + "&c" + duelMatch.getTeamTwo().getDuelTeamLeader().getName() + "'s team has declined the duel"));
                SoundUtils.tryPlayErrorSound(player);
            });
            duelMatch.getTeamTwo().getDuelPlayersAsPlayers().forEach(player -> {
                player.sendMessage(CC.translate(DuelManager.prefix + "&cYour team has declined the duel against " + duelMatch.getTeamOne().getDuelTeamLeader().getName() + "'s team"));
                SoundUtils.tryPlayErrorSound(player);
            });
            duelManager.getDuelMatches().remove(duelMatch);
        });

        updateConfirmButton(duelMatch);

    }

    private void updateConfirmButton(DuelMatch duelMatch) {
        this.acceptUI.updateItem(2, new GuiItem(createConfirmButton(), event -> {
            this.forceClose = true;
            event.getWhoClicked().closeInventory();
            SoundUtils.tryPlaySuccessSound(event.getWhoClicked());
            event.getWhoClicked().sendMessage(CC.translate(DuelManager.prefix + "&aAccepted duel against " + duelMatch.getTeamOne().getDuelTeamLeader().getName() + "'s team"));
            duelMatch.getTeamOne().getDuelTeamLeader().sendMessage(CC.translate(DuelManager.prefix + "&aThe player &6" + duelMatch.getReceivingTeam().getDuelTeamLeader().getName() + " &ahas accepted your teams duel request"));

            DuelConfirmUI duelConfirmUI = new DuelConfirmUI(duelMatch);
            Gui gui = duelConfirmUI.getDuelConfirmUI();
            duelMatch.getAllPlayers().forEach(gui::open);
            /*
            for(Player teamOnePlayer : duelMatch.getTeamOne().getDuelPlayersAsPlayers()) {
                resetInventory(teamOnePlayer);
                teamOnePlayer.teleport(duelMatch.getDuelArena().getSpawnPointOne(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                InventorySettings.applyInventorySettings(teamOnePlayer, this.currentSettings);
            }

            for(Player teamTwoPlayer : duelMatch.getTeamTwo().getDuelPlayersAsPlayers()) {
                resetInventory(teamTwoPlayer);
                teamTwoPlayer.teleport(duelMatch.getDuelArena().getSpawnPointTwo(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                InventorySettings.applyInventorySettings(teamTwoPlayer, this.currentSettings);
            }

             */
        }));
    }


    private void resetInventory(Player player) {
        DuelPlayer duelPlayer = DuelsAPI.getDuelPlayerByPlayer(player);
        assert duelPlayer != null;
        ItemStack[] itemStacks = Arrays.stream(player.getInventory().getContents())
                .filter(Objects::nonNull)
                .map(ItemStack::clone)
                .toArray(ItemStack[]::new);
        duelPlayer.setInitialInventory(itemStacks);
        duelPlayer.setHelmet(MiscUtils.defaultIfNull(player.getInventory().getHelmet(), new ItemStack(Material.AIR)).clone());
        duelPlayer.setChestplate(MiscUtils.defaultIfNull(player.getInventory().getChestplate(), new ItemStack(Material.AIR)).clone());
        duelPlayer.setLeggings(MiscUtils.defaultIfNull(player.getInventory().getLeggings(), new ItemStack(Material.AIR)).clone());
        duelPlayer.setBoots(MiscUtils.defaultIfNull(player.getInventory().getBoots(), new ItemStack(Material.AIR)).clone());
    }

    /*
    private void equipPlayer(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(new ItemBuilder(Material.DIAMOND_HELMET, "&b&lDuel Armor").addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).colorize().build());
        player.getInventory().setChestplate(new ItemBuilder(Material.DIAMOND_CHESTPLATE, "&b&lDuel Armor").addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).colorize().build());
        player.getInventory().setLeggings(new ItemBuilder(Material.DIAMOND_LEGGINGS, "&b&lDuel Armor").addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).colorize().build());
        player.getInventory().setBoots(new ItemBuilder(Material.DIAMOND_BOOTS, "&b&lDuel Armor").addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).colorize().build());
        player.getInventory().setHeldItemSlot(0);
        player.getInventory().setItemInHand(new ItemBuilder(Material.DIAMOND_SWORD, "&b&lDuel Weapon").addEnchantment(Enchantment.DAMAGE_ALL, 5).colorize().build());
    }

     */

    private ItemStack createConfirmButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.LIME.getWoolData());
        itemBuilder.setName("&a&lAccept Duel");
        List<String> lore = new ArrayList<>();
        this.currentSettings.forEach((key, value) -> lore.add("&4&l* &c" + key.getSettingName() + ": " + getEnabled(value)));
        itemBuilder.setLore(lore);
        return itemBuilder.colorize().build();
    }

    private String getEnabled(boolean enabled) {
        return enabled ? "&a&lENABLED" : "&c&lDISABLED";
    }
}
