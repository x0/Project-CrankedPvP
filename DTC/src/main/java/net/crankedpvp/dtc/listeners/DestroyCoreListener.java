package net.crankedpvp.dtc.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import net.crankedpvp.dtc.DTCPlugin;
import net.crankedpvp.dtc.struct.DTCManager;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class DestroyCoreListener implements Listener {

    private int taskID;

    private final DTCPlugin plugin;
    private final DTCManager manager;
    public DestroyCoreListener(DTCPlugin plugin) {
        this.plugin = plugin;
        this.manager = plugin.getDtcManager();
    }

    @EventHandler
    public void destroyCore(PlayerInteractEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getClickedBlock() == null) return;
        final Location location = event.getClickedBlock().getLocation();
        if(this.manager.getCurrentLocation() == null) return;
        if(!locationEquals(location, this.manager.getCurrentLocation())) return;
        event.setCancelled(true);
        Player player = event.getPlayer();
        if(this.manager.getCooldownToHit().contains(player)) return;
        this.manager.getCooldownToHit().add(player);
        this.manager.setHealth(this.manager.getHealth() - 1);
        player.playSound(player.getLocation(), Sound.GLASS, 2.0F, 2.0F);

        if(this.manager.getHealth() <= 0) {
            LeaderboardsAPI.getPlayerStats(player.getUniqueId()).incrementCoresBroken();
            this.manager.endEvent();
            int max = ThreadLocalRandom.current().nextInt(3, 14);
            //this.handleRewards(location, max);
            Bukkit.broadcastMessage("");
            Bukkit.broadcastMessage(CC.translate(" &e&l✧&6&l✧&e&l✧ &6&lDestroy The Core &e&l✧&6&l✧&e&l✧ "));
            Bukkit.broadcastMessage(CC.translate(" &eCore Location: &6" + LocationUtils.locationToFancySav(location)));
            Bukkit.broadcastMessage(CC.translate(" &eCore Breaker: &6" + player.getDisplayName()));
            Bukkit.broadcastMessage(CC.translate(" &eCore Rewards: &6" + max + " Items"));
            Bukkit.broadcastMessage("");
            int current = 0;
            while (current != max) {
                if(current >= max-2) {
                    location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.SEASON_KEY));
                } else if(current >= max-6) {
                    location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.MYTHIC_KEY));
                } else {
                    location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.LEGENDARY_KEY));
                }
                current++;
            }

        }

        player.sendMessage(CC.translate("&6&lCore &8➥ &eYou are destroying the core &8- &cHealth&8: " + getHealth(this.manager.getHealth())));
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> {
            this.manager.getCooldownToHit().remove(player);
        }, 20L);
    }

    private void handleRewards(Location location, int max) {
        AtomicInteger test = new AtomicInteger(0);
        this.taskID = this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask(this.plugin, () -> {
            test.addAndGet(1);
            if(test.get() >= max) {
                location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.SEASON_KEY));
                this.plugin.getServer().getScheduler().cancelTask(this.taskID);
                return;
            }
            if(test.get() >= max-3) {
                location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.MYTHIC_KEY));
            } else {
                location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.LEGENDARY_KEY));
            }

        }, 5L, 45 - max);
    }

    private Location getUppedLocation(Location location) {
        location.setY(location.getY() + 1.5);
        return location;
    }

    private String getHealth(int health) {
        return
                health > 55 ? ("&a" + health + "HP") :
                health > 40 ? ("&e" + health + "HP") :
                health > 25 ? ("&6" + health + "HP") :
                health > 9 ? ("&c" + health + "HP") :
                ("&4" + health + "HP");
    }

    private boolean locationEquals(Location location1, Location location2) {
        if(location1.getWorld() != location2.getWorld()) return false;
        if(location1.getX() != location2.getX()) return false;
        if(location1.getY() != location2.getY()) return false;
        return location1.getZ() == location2.getZ();
    }
}
