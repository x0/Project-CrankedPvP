package net.crankedpvp.pvptop.listeners;

import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.pvptop.PvPTopPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeathListener implements Listener {

    private final PvPTopPlugin plugin;
    public PlayerDeathListener(PvPTopPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void handlePlayerDeath(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        if(event.getEntity().getKiller() == null) return;

        Player attacker = event.getEntity().getKiller();
        Player victim = event.getEntity();

        this.plugin.getPvpTopManager().getOrCreate(FactionUtils.getFaction(victim)).removePoints(1);
        this.plugin.getPvpTopManager().getOrCreate(FactionUtils.getFaction(attacker)).addPoints(1);
    }
}
