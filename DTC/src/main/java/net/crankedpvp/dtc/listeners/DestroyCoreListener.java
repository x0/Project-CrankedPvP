package net.crankedpvp.dtc.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.dtc.DTCPlugin;
import net.crankedpvp.dtc.struct.DTCManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class DestroyCoreListener implements Listener {

    private final DTCPlugin plugin;
    private final DTCManager manager;
    public DestroyCoreListener(DTCPlugin plugin) {
        this.plugin = plugin;
        this.manager = plugin.getDtcManager();
    }

    @EventHandler
    public void destroyCore(PlayerInteractEvent event) {
        final Location location = event.getClickedBlock().getLocation();
        if(!locationEquals(location, this.manager.getCurrentLocation())) return;
        Player player = event.getPlayer();
        if(this.manager.getCooldownToHit().contains(player)) return;
        this.manager.getCooldownToHit().add(player);
        System.out.println("4");
        this.manager.setHealth(this.manager.getHealth() - 1);
        player.sendMessage(CC.translate("&6&lDTC &8➥ &eYou are destroying the core &8- &cHealth&8: " + getHealth(this.manager.getHealth())));
        if(this.manager.getHealth() <= 0) {
            Bukkit.broadcastMessage("CORE BROKEN BY " + player.getName());
            this.manager.getCooldownToHit().clear();
            this.manager.setActive(false);
            this.manager.setHealth(0);
            this.manager.setCurrentLocation(null);
        }

        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> {
            this.manager.getCooldownToHit().remove(player);
        }, 40L);


    }

    private String getHealth(int health) {
        return health > 7 ? ("&a" + health + "HP") : health > 4 ? ("&6" + health + "HP") : ("&c" + health + "HP");
    }

    private boolean locationEquals(Location location1, Location location2) {
        if(location1.getWorld() != location2.getWorld()) return false;
        if(location1.getX() != location2.getX()) return false;
        if(location1.getY() != location2.getY()) return false;
        return location1.getZ() == location2.getZ();
    }
}
