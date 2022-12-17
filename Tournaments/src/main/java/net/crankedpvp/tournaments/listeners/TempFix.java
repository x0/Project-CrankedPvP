package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.tournaments.CrankedTournaments;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class TempFix implements Listener {

    private final CrankedTournaments plugin;
    public TempFix(CrankedTournaments plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void fixDmg(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || event.getDamager() == null) return;
        if(event.getEntity() instanceof Player && event.getDamager() instanceof Player) {
            if (!event.getDamager().getWorld().getName().equals("world_tournament")) return;
            Player victim = ((Player) event.getEntity());
            Player attacker = ((Player) event.getDamager());

            if(!TeamsAPI.hasTeam(victim) || !TeamsAPI.hasTeam(attacker)) return;
            if(TeamsAPI.getTeamFromPlayer(victim) == TeamsAPI.getTeamFromPlayer(attacker)) {
                if(plugin.getTournamentManager().isActive()){
                    attacker.sendMessage(CC.translate("&cYou cannot hit team members during a tournament!"));
                    event.setCancelled(true);
                }
            }
        }
    }
}
