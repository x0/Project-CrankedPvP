package net.crankedpvp.underworld.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.events.UnderworldPlayerLevelUpEvent;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerGear;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class UnderworldPlayerListeners implements Listener {

    private final UnderworldPlayerManager underworldPlayerManager;

    public UnderworldPlayerListeners(UnderworldPlugin plugin) {
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (this.underworldPlayerManager.getCacheKeys().contains(event.getPlayer().getUniqueId())) return;
        this.underworldPlayerManager.addToCache(new UnderworldPlayer(event.getPlayer().getUniqueId(), 0, 0, WaveSpawnerTier.TIER_I, 0, new UnderworldPlayerGear()));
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
    }

    private WaveSpawnerTier getPlayerTier(double level) {
        int tierValue = (int) Math.min(Math.floor(level / 16), 5);
        return WaveSpawnerTier.values()[tierValue];
    }
}
