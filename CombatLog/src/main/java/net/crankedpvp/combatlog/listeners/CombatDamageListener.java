package net.crankedpvp.combatlog.listeners;

import com.lunarclient.bukkitapi.cooldown.LunarClientAPICooldown;
import net.crankedpvp.combatlog.CombatTagAPI;
import net.crankedpvp.combatlog.tasks.CombatTimer;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.GameMode;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CombatDamageListener implements Listener {

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if (!WorldGuardUtils.canPvPInRegion(player)) return;
        if (CombatTimer.playersInCombat.containsKey(player)) player.setHealth(0.0);
    }

    @EventHandler
    public void onPlayerKick(PlayerKickEvent event) {
        Player player = event.getPlayer();
        if (!WorldGuardUtils.canPvPInRegion(player)) return;
        if (CombatTimer.playersInCombat.containsKey(player)) player.setHealth(0.0);
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        //if (event.getEntity().getWorld().getName().equals("world_arenas")) return;

        if(event.getDamage() <= 0) return;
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
        LunarClientAPICooldown.clearCooldown(event.getEntity(), "CombatTag");
        CombatTimer.playersInCombat.remove(event.getEntity());
    }

    private void handleCombatTag(@NotNull Player victim, @Nullable Player attacker) {

        if (attacker != null) {
            if (victim.getUniqueId().equals(attacker.getUniqueId())) {
                /*
                if (!CombatTimer.playersInCombat.containsKey(attacker)) {
                    attacker.sendMessage(CC.translate(Language.ENTER_COMBAT.getMessage().replace("%duration%", Language.COMBAT_DURATION.getValue())));
                }

                 */
                this.handleTagActions(attacker);
                return;
            }
            /*
            if (!CombatTimer.playersInCombat.containsKey(victim)) {
                victim.sendMessage(CC.translate(Language.ENTER_COMBAT.getMessage().replace("%duration%", Language.COMBAT_DURATION.getValue())));
            }
            if (!CombatTimer.playersInCombat.containsKey(attacker)) {

                attacker.sendMessage(CC.translate(Language.ENTER_COMBAT.getMessage().replace("%duration%", Language.COMBAT_DURATION.getValue())));
            }

             */
            this.handleTagActions(attacker);

        } else {
            /*
            if (!CombatTimer.playersInCombat.containsKey(victim)) {

                victim.sendMessage(CC.translate(Language.ENTER_COMBAT.getMessage().replace("%duration%", Language.COMBAT_DURATION.getValue())));
            }

             */
        }

        this.handleTagActions(victim);
    }

    private void handleTagActions(Player combatPlayer) {
        CombatTagAPI.putPlayerInCombat(combatPlayer);
        /*
        if (combatPlayer == null) return;

        if (combatPlayer.getAllowFlight()) {
            combatPlayer.setAllowFlight(false);
        }
        if (combatPlayer.isFlying()) {
            combatPlayer.setFlying(false);

        }

        LunarClientAPICooldown.sendCooldown(combatPlayer, "CombatTag");
        CombatTimer.playersInCombat.put(combatPlayer, 0);

         */
    }


}