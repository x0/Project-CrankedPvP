package net.crankedpvp.duels.listeners;

import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.struct.DuelPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class DamageListener implements Listener {

    private DuelsPlugin plugin;
    public DamageListener(DuelsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void entityDamage(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null) return;
        if(event.getDamager() == null) return;
        if(!(event.getEntity() instanceof Player)) return;
        if(!(event.getDamager() instanceof Player)) return;

        Player entity = (Player) event.getEntity();
        Player damager = (Player) event.getDamager();

        if(!DuelsAPI.isPlayerInDuel(entity)) return;
        if(!DuelsAPI.isPlayerInDuel(damager)) return;

        DuelPlayer duelPlayerEntity = DuelsAPI.getDuelPlayerByPlayer(entity);
        DuelPlayer duelPlayerDamager = DuelsAPI.getDuelPlayerByPlayer(damager);

        assert duelPlayerEntity != null;
        duelPlayerEntity.setDamageReceived(duelPlayerEntity.getDamageReceived() + event.getFinalDamage());
        duelPlayerEntity.setHitsReceived(duelPlayerEntity.getHitsReceived() + 1);

        assert duelPlayerDamager != null;
        duelPlayerDamager.setDamageSent(duelPlayerDamager.getDamageSent() + event.getFinalDamage());
        duelPlayerDamager.setHitsSent(duelPlayerDamager.getHitsSent() + 1);
    }

    @EventHandler
    public void noTeamDamage(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null) return;
        if(event.getDamager() == null) return;
        if(!(event.getEntity() instanceof Player)) return;
        if(!(event.getDamager() instanceof Player)) return;
        Player entity = (Player) event.getEntity();
        Player damager = (Player) event.getDamager();
        if(!DuelsAPI.isPlayerInDuel(entity)) return;
        if(!DuelsAPI.isPlayerInDuel(damager)) return;
        if(DuelsAPI.getDuelTeamByPlayer(entity) == DuelsAPI.getDuelTeamByPlayer(damager)) {
            event.setCancelled(true);
            System.out.println(entity.getName() + " attempting to dmg duel tm8 " + damager.getName());
            return;
        }
    }
}
