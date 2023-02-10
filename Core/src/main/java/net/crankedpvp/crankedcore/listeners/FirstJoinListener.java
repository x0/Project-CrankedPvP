package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class FirstJoinListener implements Listener {

    private CrankedCore plugin;
    public FirstJoinListener(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getPlayer().hasPlayedBefore()) return;
        if(this.plugin.getCrankedUserManager().containsKey(event.getPlayer().getUniqueId().toString())) return;
        CrankedLootboxes.getInstance().getLootboxManager().giveLootbox(event.getPlayer(), CrankedLootboxes.getInstance().getLootboxRegister().getLootbox("StarterBundle"), 1);
        Bukkit.getScheduler().runTaskLater(CrankedCore.getInstance(), ()-> {
            event.getPlayer().teleport(EssentialsUtils.getEssentials().getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
        }, 3L);
    }
}
