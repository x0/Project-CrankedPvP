package net.crankedpvp.underworld.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.events.UnderworldPlayerLevelUpEvent;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerGear;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryInteractEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.PlayerInventory;

public class UnderworldPlayerListeners implements Listener {

    private final UnderworldPlayerManager underworldPlayerManager;

    public UnderworldPlayerListeners(UnderworldPlugin plugin) {
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (this.underworldPlayerManager.getCacheKeys().contains(event.getPlayer().getUniqueId())) return;
        this.underworldPlayerManager.getOrCreate(event.getPlayer());
    }

    @EventHandler
    public void onPlayerLeave(PlayerJoinEvent event) {
        if (!event.getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;

        //TODO: do shit when players leaves underworld
    }

    @EventHandler
    public void onCommandInUnderworld(PlayerCommandPreprocessEvent event) {

    }

    @EventHandler
    public void onClickArmorAndSwordInUnderworld(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();
        if (!player.getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;

        if (event.getSlotType() == InventoryType.SlotType.ARMOR) {
            event.setCancelled(true);
        }

        if (event.getSlotType() == InventoryType.SlotType.QUICKBAR && event.getSlot() == 0) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDropItemInUnderworld(PlayerDropItemEvent event) {
        if (!event.getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;
        if (event.getPlayer().hasPermission("cranked.admin")) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onPlayerDeathUpdateUnderworldBanTime(PlayerDeathEvent event) {
        if (!event.getEntity().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;

        event.getDrops().clear();

        if (event.getEntity().hasPermission("cranked.admin")) {
            event.getEntity().sendMessage(CC.translate("&c&lUnderworld &8➥ &7You were &c&lNOT&r&7 banned from the underworld because you have the \"cranked.admin\" permission."));
            return;
        }

        this.underworldPlayerManager.getOrCreate(event.getEntity()).updateBanTime();
        event.getEntity().sendMessage(CC.translate("&c&lUnderworld &8➥ &7You are now &cbanned&7 from the Underworld for &c" + TimeUtils.formatSeconds(UnderworldPlayer.BAN_LENGTH_IN_MS/1000) + "&7."));
    }

    @EventHandler
    public void onPlayerLevelUp(UnderworldPlayerLevelUpEvent event) {
        event.getUnderworldPlayer().setWaveSpawnerTier(this.getPlayerTier(event.getUnderworldPlayer().getLevel()));
        if (!event.getUnderworldPlayer().getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;
        event.getUnderworldPlayer().giveArmor();
    }

    private WaveSpawnerTier getPlayerTier(double level) {
        int tierValue = (int) Math.min(Math.floor(level / 16), 5);
        return WaveSpawnerTier.values()[tierValue];
    }
}
