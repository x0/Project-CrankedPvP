package net.astropvp.combatlog.listeners;

import net.astropvp.combatlog.language.Language;
import net.astropvp.combatlog.tasks.CombatTimer;
import org.bukkit.GameMode;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CombatDamageListener implements Listener {

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if (CombatTimer.playersInCombat.containsKey(player)) player.setHealth(0.0);
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getEntity().getWorld().getName().equals("world_arenas")) return;

        Player victim = null;
        Player attacker = null;

        // Handle projectile hits on players and bosses
        if (event.getDamager() instanceof Projectile) {
            if (!(event.getEntity() instanceof Player)) return;

            if (event.getDamager() instanceof EnderPearl) return;

            Projectile projectile = (Projectile) event.getDamager();

            if (!(projectile.getShooter() instanceof Player)) return;


            victim = (Player) event.getEntity();
            attacker = (Player) projectile.getShooter();

        }

        // Handle direct hits by players
        else if (event.getEntity() instanceof Player && event.getDamager() instanceof Player) {
            victim = (Player) event.getEntity();
            attacker = (Player) event.getDamager();
        }

        if (victim == null) return;

        if (attacker != null &&
                attacker.getGameMode() != GameMode.SURVIVAL &&
                attacker.getGameMode() != GameMode.ADVENTURE) return;

        this.handleCombatTag(victim, attacker);
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (event.getEntity() == null) return;
        CombatTimer.playersInCombat.remove(event.getEntity());
    }

    private void handleCombatTag(@NotNull Player victim, @Nullable Player attacker) {

        if (attacker != null) {
            Language.ENTER_COMBAT.send(victim);
            Language.ENTER_COMBAT.send(attacker);
            this.handleTagActions(attacker);
        } else {
            Language.ENTER_COMBAT.send(victim);
        }

        this.handleTagActions(victim);
    }

    private void handleTagActions(Player combatPlayer) {
        if (combatPlayer == null) return;

        combatPlayer.setAllowFlight(false);
        combatPlayer.setFlying(false);

        CombatTimer.playersInCombat.put(combatPlayer, 0);
    }


}