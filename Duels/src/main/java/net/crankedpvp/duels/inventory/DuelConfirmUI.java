package net.crankedpvp.duels.inventory;

import de.tr7zw.nbtapi.NBTItem;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.crankedutils.utils.MiscUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.struct.DuelManager;
import net.crankedpvp.duels.struct.DuelMatch;
import net.crankedpvp.duels.struct.DuelPlayer;
import net.crankedpvp.duels.struct.DuelStatus;
import net.crankedpvp.duels.utils.InventorySettings;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DuelConfirmUI {
    private boolean forceClose = false;
    private List<String> settingsLore;
    private List<Player> clickCooldown;
    private DuelMatch duelMatch;
    private int maxPlayers;
    private int acceptedPlayers = 0;

    private boolean closed = false;

    private int countdownTaskID;

    @Getter
    private final Gui duelConfirmUI;

    public DuelConfirmUI(DuelMatch duelMatch) {
        this.registerValues(duelMatch);
        this.duelConfirmUI = new Gui(6, "Duel Accept");
        this.duelConfirmUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.duelConfirmUI.setCloseGuiAction(inventoryCloseEvent -> {
            if(!this.forceClose) {
                this.closed = true;
                duelMatch.setDuelStatus(DuelStatus.CANCELLED);
                Player closingPlayer = (Player)inventoryCloseEvent.getPlayer();
                List<Player> players = duelMatch.getAllPlayers();
                players.remove(closingPlayer);
                this.stopCountdown();
                closingPlayer.sendMessage(CC.translate(DuelManager.prefix + "&cYou have aborted your duel"));
                DuelsPlugin.getInstance().getDuelManager().getDuelMatches().remove(duelMatch);
                players.forEach(player -> {
                    player.closeInventory();
                    player.sendMessage(CC.translate(DuelManager.prefix + "&cThis duel has been aborted by " + closingPlayer.getName()));
                });
            }
            if(duelMatch.getDuelStatus() == DuelStatus.CANCELLED) return;
            if(this.closed) return;
            this.closed = true;
            List<Player> players = duelMatch.getAllPlayers();
            duelMatch.setDuelStatus(DuelStatus.ACTIVE);
            players.forEach(player -> {
                EssentialsUtils.clearTeleportRequests(player);
                player.closeInventory();
                player.sendMessage(CC.translate(DuelManager.prefix + "&aThe duel has started"));
            });
            this.startDuel();
        });

        splitGui(0);
        addPlayersConfirmButtonsToUI();
    }

    private void startDuel() {
        for(Player teamOnePlayer : duelMatch.getTeamOne().getDuelPlayersAsPlayers()) {
            resetInventory(teamOnePlayer);
            teamOnePlayer.teleport(duelMatch.getDuelArena().getSpawnPointOne(), PlayerTeleportEvent.TeleportCause.PLUGIN);
            InventorySettings.applyInventorySettings(teamOnePlayer, this.duelMatch.getSettings());
        }

        for(Player teamTwoPlayer : duelMatch.getTeamTwo().getDuelPlayersAsPlayers()) {
            resetInventory(teamTwoPlayer);
            teamTwoPlayer.teleport(duelMatch.getDuelArena().getSpawnPointTwo(), PlayerTeleportEvent.TeleportCause.PLUGIN);
            InventorySettings.applyInventorySettings(teamTwoPlayer, this.duelMatch.getSettings());
        }
    }

    private void registerValues(DuelMatch duelMatch) {
        duelMatch.setDuelStatus(DuelStatus.CONFIRMING);
        this.duelMatch = duelMatch;
        this.maxPlayers = duelMatch.getAllPlayers().size();
        this.clickCooldown = new ArrayList<>();
        List<String> settingsLore = new ArrayList<>();
        duelMatch.getSettings().forEach((key, value) -> settingsLore.add("&4&l* &c" + key.getSettingName() + ": " + getEnabled(value)));
        this.settingsLore = settingsLore;
    }

    private void addPlayersConfirmButtonsToUI() {
        List<Player> teamOne = duelMatch.getTeamOne().getDuelPlayersAsPlayers();
        List<Player> teamTwo = duelMatch.getTeamTwo().getDuelPlayersAsPlayers();
        int[] teamOneSlots = new int[] {0, 1, 2, 3, 9, 10, 11, 12, 18, 19, 20, 21};
        int[] teamTwoSlots = new int[] {8, 7, 6, 5, 17, 16, 15, 14, 26, 25, 24, 23};
        for(int i = 0; i < teamOne.size(); i++) {
            this.duelConfirmUI.updateItem(teamOneSlots[i], new GuiItem(setupPlayersAcceptButton(teamOne.get(i), false), this::runAcceptCheck));
        }
        for(int i = 0; i < teamTwo.size(); i++) {
            this.duelConfirmUI.updateItem(teamTwoSlots[i], new GuiItem(setupPlayersAcceptButton(teamTwo.get(i), false), this::runAcceptCheck));
        }
    }

    private void runAcceptCheck(InventoryClickEvent event) {
        if(this.clickCooldown.contains((Player) event.getWhoClicked())) return;
        this.clickCooldown.add((Player) event.getWhoClicked());
        Bukkit.getScheduler().runTaskLater(DuelsPlugin.getInstance(), () -> this.clickCooldown.remove((Player) event.getWhoClicked()), 10L);
        NBTItem nbtItem = new NBTItem(event.getCurrentItem());
        UUID playerUUID = UUID.fromString(nbtItem.getString("playerUUID"));
        if(!event.getWhoClicked().getUniqueId().equals(playerUUID)) return;
        this.duelConfirmUI.updateItem(event.getSlot(), new GuiItem(setupPlayersAcceptButton(Bukkit.getPlayer(playerUUID), !nbtItem.getBoolean("accepted")), this::runAcceptCheck));
        this.updateGuiForAllPlayers();
    }

    private void updateGuiForAllPlayers() {
        duelMatch.getAllPlayers().forEach(Player::updateInventory);
    }

    private ItemStack setupPlayersAcceptButton(Player player, boolean accepted) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, "&a&lAccept? &7(" + player.getName() + ")", "&fClick to accept the duel");
        if(accepted) {
            this.acceptedPlayers++;
            itemBuilder.setDurability((short) 5);
            itemBuilder.setGlowing();
            if(this.acceptedPlayers == this.maxPlayers) this.startCountdown();

        } else {
            itemBuilder.setDurability((short) 14);
            if(this.acceptedPlayers != 0) {
                this.acceptedPlayers--;
                this.stopCountdown();
            }

        }
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("playerUUID", player.getUniqueId().toString());
        nbtItem.setBoolean("accepted", accepted);
        return nbtItem.getItem();
    }

    private void stopCountdown() {
        DuelsPlugin.getInstance().getServer().getScheduler().cancelTask(this.countdownTaskID);
        this.splitGui(0);
    }

    private void startCountdown() {
        AtomicInteger countdown = new AtomicInteger(5);
        this.countdownTaskID = DuelsPlugin.getInstance().getServer().getScheduler().scheduleAsyncRepeatingTask(DuelsPlugin.getInstance(), () -> {
            this.splitGui(countdown.get());
            if(countdown.get() == 0) {
                this.stopCountdown();
                this.forceClose = true;
                this.duelMatch.getAllPlayers().forEach(HumanEntity::closeInventory);
                return;
            }

            countdown.getAndDecrement();
            this.getAllPlayers().forEach(player -> player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0f, 2.0f));
        }, 0L, 20);
    }

    private List<Player> getAllPlayers() {
        return this.duelMatch.getAllPlayers();
    }

    private void splitGui(int num) {
        for(int i = 1; i < 7; i++) {
            this.duelConfirmUI.updateItem(i, 5, new GuiItem(this.getSplitterItem(num)));
        }
    }

    private ItemStack getSplitterItem(int num) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, (num == 0 ? 1 : num));
        itemBuilder.setLore(this.settingsLore);
        switch(num) {
            case 0:
                if(this.maxPlayers == this.acceptedPlayers) {
                    itemBuilder.setName("&a&lStarting Duel..");
                } else {
                    itemBuilder.setName("&fWaiting for players to accept...");
                }
                break;
            case 4:
            case 3:
                itemBuilder.setDurability((short) 1);
                itemBuilder.setName("&6&l" + num + "..");
                break;
            case 2:
            case 1:
                itemBuilder.setDurability((short) 14);
                itemBuilder.setName("&c&l" + num + "..");
                break;
            default:
                itemBuilder.setDurability((short) 4);
                itemBuilder.setName("&e&l" + num + "..");
        }
        return itemBuilder.colorize().build();
    }

    private String getEnabled(boolean enabled) {
        return enabled ? "&a&lENABLED" : "&c&lDISABLED";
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

}
