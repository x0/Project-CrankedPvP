package net.crankedpvp.conquests.listeners;

import net.crankedpvp.conquests.ConquestsPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileLaunchEvent;

public class PlayerListener implements Listener {

    private final ConquestsPlugin plugin;
    public PlayerListener(ConquestsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onProjectileShoot(ProjectileLaunchEvent event) {
        if(event.getEntity() == null) return;
        if(event.getEntity().getShooter() == null || !(event.getEntity().getShooter() instanceof Player)) return;

        if(!event.getEntity().getType().equals(EntityType.ENDER_PEARL)) return;
        Player shooter = (Player) event.getEntity().getShooter();
        if(shooter.getWorld().getName().equals(ConquestsPlugin.WORLD)) {
            event.setCancelled(true);
            shooter.playSound(shooter.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0f, 1.0f);
            shooter.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "You cannot use ender pearls at conquest"));
        }
    }
}
