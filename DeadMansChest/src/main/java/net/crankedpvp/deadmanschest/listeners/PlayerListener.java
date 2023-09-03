package net.crankedpvp.deadmanschest.listeners;

import net.crankedpvp.deadmanschest.DeadmansChestPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileLaunchEvent;

public class PlayerListener implements Listener {

    private final DeadmansChestPlugin plugin;
    public PlayerListener(DeadmansChestPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onProjectileShoot(ProjectileLaunchEvent event) {
        if(event.getEntity() == null) return;
        if(event.getEntity().getShooter() == null || !(event.getEntity().getShooter() instanceof Player)) return;

        if(!event.getEntity().getType().equals(EntityType.ENDER_PEARL)) return;
        Player shooter = (Player) event.getEntity().getShooter();
        if(shooter.getWorld().getName().equals(DeadmansChestPlugin.WORLD)) {
            event.setCancelled(true);
            shooter.playSound(shooter.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0f, 1.0f);
            shooter.sendMessage(CC.translate(DeadmansChestPlugin.PREFIX + "You cannot use ender pearls at dead mans chest"));
        }
    }
}
