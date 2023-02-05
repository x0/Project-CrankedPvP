package net.crankedpvp.scoreboard.listeners;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class ForceUpdatePlaceholderListener implements Listener {

    private static final Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
    private static Objective objective = scoreboard.getObjective("health");

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDamage(EntityDamageEvent event) {
        if(event.getEntity() instanceof Player) {
            updateHealthObjective(((Player) event.getEntity()));
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDamage(EntityRegainHealthEvent event) {
        if(event.getEntity() instanceof Player) {
            updateHealthObjective(((Player) event.getEntity()));
        }
    }

    public static void updateHealthObjective(Player player) {
        double health = player.getHealth() + ((CraftPlayer)player).getHandle().getAbsorptionHearts();
        if (objective == null) {
            String string = ((CraftPlayer)player).getHandle().getAbsorptionHearts() > 0 ? "&e❤" : "&c❤";
            objective = scoreboard.registerNewObjective(string, string);
            objective.setDisplaySlot(DisplaySlot.BELOW_NAME);
        }
        objective.getScore(player.getName()).setScore((int) health);
    }
}
