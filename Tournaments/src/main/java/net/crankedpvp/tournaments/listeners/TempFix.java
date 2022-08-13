package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.tournaments.CrankedTournaments;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class TempFix implements Listener {

    private final CrankedTournaments plugin;
    public TempFix(CrankedTournaments plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void fixDmg(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || event.getDamager() == null) return;
        if(event.getEntity() instanceof Player && event.getDamager() instanceof Player) {
            Player victim = ((Player) event.getEntity());
            Player attacker = ((Player) event.getDamager());

            if(!TeamsAPI.hasTeam(victim) || !TeamsAPI.hasTeam(attacker)) return;
            if(TeamsAPI.getTeamFromPlayer(victim) == TeamsAPI.getTeamFromPlayer(attacker)) {
                if(plugin.getTournamentManager().isActive()){
                    event.setCancelled(true);
                }
            }
        }
    }
}
