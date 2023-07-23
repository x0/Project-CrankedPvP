package net.crankedpvp.duels.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.Clickable;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.struct.*;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

public class DuelSettingsUI {

    private boolean forceClose = false;

    private EnumMap<DuelSetting, Boolean> currentSettings;

    @Getter
    private final Gui settingsUI;

    public DuelSettingsUI(DuelTeam teamOne, DuelTeam teamTwo, EnumMap<DuelSetting, Boolean> currentSettings) {
        this.currentSettings = currentSettings;
        this.settingsUI = new Gui(3, "Duel Settings");
        this.settingsUI.setDefaultClickAction(event -> event.setCancelled(true));

        /*
        this.settingsUI.setCloseGuiAction(inventoryCloseEvent -> {
            if(forceClose) return;
        });

         */

        updateConfirmButton(teamOne, teamTwo);

        for(DuelSetting duelSetting : DuelSetting.values()) {
            this.settingsUI.addItem(new GuiItem(buildSetting(duelSetting), event -> {
                this.currentSettings.put(duelSetting, !currentSettings.get(duelSetting));
                this.settingsUI.updateItem(event.getSlot(), buildSetting(duelSetting));
                updateConfirmButton(teamOne, teamTwo);
                SoundUtils.tryPlaySuccessSound(event.getWhoClicked());
            }));
        }
        this.settingsUI.getFiller().fill(new GuiItem(GuiUtil.createFillerItem()));
    }

    private void updateConfirmButton(DuelTeam senderTeam, DuelTeam receiverTeam) {
        this.settingsUI.updateItem(3, 5, new GuiItem(createConfirmButton(), event -> {
            forceClose = true;
            event.getWhoClicked().closeInventory();
            SoundUtils.tryPlaySuccessSound(event.getWhoClicked());
            DuelArena duelArena = DuelsAPI.findOpenArena();
            if(duelArena == null) {
                senderTeam.getDuelTeamLeader().sendMessage(DuelManager.prefix + "&eYou cannot duel as there are no open arenas");
                return;
            }
            DuelMatch duelMatch = new DuelMatch(senderTeam, receiverTeam, this.currentSettings, duelArena, DuelStatus.INACTIVE);
            duelMatch.setDuelStatus(DuelStatus.SELECTING);
            DuelsPlugin.getInstance().getDuelManager().getDuelMatches().add(duelMatch);
            Clickable clickable = new Clickable(CC.translate(DuelManager.prefix + "&eThe player &7" + senderTeam.getDuelTeamLeader().getName() + " &ehas sent your team a duel request"),
                    "&7Click &fhere &7to accept the duel",
                    "/duel accept " + senderTeam.getDuelTeamLeader().getName());
            clickable.sendToPlayer(receiverTeam.getDuelTeamLeader());
            senderTeam.getDuelTeamLeader().sendMessage(CC.translate(DuelManager.prefix + "&eDuel request sent to " + receiverTeam.getDuelTeamLeader().getName() + "'s team"));
            senderTeam.getDuelTeamLeader().sendMessage(CC.translate(DuelManager.prefix + "&eThis duel request will expire in &730 seconds"));

            DuelsPlugin.getInstance().getServer().getScheduler().runTaskLater(DuelsPlugin.getInstance(), () -> {
                if(duelMatch.getDuelStatus() == DuelStatus.INACTIVE) {
                    DuelsPlugin.getInstance().getDuelManager().getDuelMatches().remove(duelMatch);
                    duelMatch.getTeamOne().getDuelTeamLeader().sendMessage(CC.translate(DuelManager.prefix + "&cYour duel request to " + duelMatch.getTeamTwo().getDuelTeamLeader().getName() + " has expired"));
                    duelMatch.getTeamTwo().getDuelTeamLeader().sendMessage(CC.translate(DuelManager.prefix + "&cThe incoming duel request from "  + duelMatch.getTeamOne().getDuelTeamLeader().getName() + " has expired"));
                    SoundUtils.tryPlayErrorSound(duelMatch.getTeamTwo().getDuelTeamLeader());
                    SoundUtils.tryPlayErrorSound(duelMatch.getTeamOne().getDuelTeamLeader());
                }
            }, 20L * 30);
        }));
    }

    private ItemStack createConfirmButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.LIME.getWoolData());
        itemBuilder.setName("&a&lConfirm Selection");
        List<String> lore = new ArrayList<>();
        this.currentSettings.forEach((key, value) -> lore.add("&4&l* &c" + key.getSettingName() + ": " + getEnabled(value)));
        itemBuilder.setLore(lore);
        return itemBuilder.colorize().build();
    }

    private String getEnabled(boolean enabled) {
        return enabled ? "&a&lENABLED" : "&c&lDISABLED";
    }

    private ItemStack buildSetting(DuelSetting duelSetting) {
        List<String> lore = new ArrayList<>();
        boolean enabled = this.currentSettings.get(duelSetting);
        for(String line : duelSetting.getDisplayLore()) {
            if(line.contains("{enabled}")) line = line.replace("{enabled}", getEnabled(enabled));
            lore.add(line);
        }
        ItemBuilder itemBuilder = new ItemBuilder(duelSetting.getDisplayMaterial(), duelSetting.getDisplayName(), lore);
        if(enabled) itemBuilder.setGlowing();
        return itemBuilder.colorize().build();
    }
}
