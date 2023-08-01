package net.crankedpvp.dtc.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import net.crankedpvp.dtc.DTCPlugin;
import net.crankedpvp.dtc.struct.DTCManager;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.*;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.meta.FireworkMeta;

import java.util.concurrent.ThreadLocalRandom;

public class DestroyCoreListener implements Listener {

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
        player.playSound(player.getLocation(), Sound.GLASS, 4.0F, 2.0F);

        if(this.manager.getHealth() <= 0) {
            LeaderboardsAPI.getPlayerStats(player.getUniqueId()).incrementCoresBroken();
            this.manager.endEvent();
            int max = ThreadLocalRandom.current().nextInt(3, 14);
            Bukkit.broadcastMessage("");
            Bukkit.broadcastMessage(CC.translate("&6&lCore Destroyed: &f" + LocationUtils.locationToFancySav(location)));
            Bukkit.broadcastMessage(CC.translate(" &6• &eBroken By: &f" + player.getDisplayName()));
            Bukkit.broadcastMessage(CC.translate(" &6• &eRewards: &f" + max + " Items"));
            Bukkit.broadcastMessage("");
            this.sendFirework();
            int current = 0;
            while (current != max) {
                if(current >= max-2) {
                    location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.SEASON_KEY));
                } else if(current >= max-6) {
                    location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.LEGENDARY_KEY));
                } else {
                    location.getWorld().dropItem(getUppedLocation(location), LootTableAPI.getRandomLootItem(LootTableType.MYTHIC_KEY));
                }
                current++;
            }
            this.manager.getCooldownToHit().remove(player);
            return;

        }

        player.sendMessage(CC.translate("&6&lCore &8➥ &eYou are destroying the core &8- &cHealth&8: " + getHealth(this.manager.getHealth())));
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> {
            this.manager.getCooldownToHit().remove(player);
        }, 20L);
    }

    private void sendFirework() {
        Location location = this.plugin.getDtcManager().getCurrentLocation();
        Firework firework = location.getWorld().spawn(location.clone().add(0.5D, 0.0D, 0.5D), Firework.class);
        FireworkMeta fireworkMeta = firework.getFireworkMeta();
        fireworkMeta.addEffect(FireworkEffect.builder().withColor(Color.YELLOW).withFade(Color.ORANGE)
                .with(FireworkEffect.Type.BURST).flicker(true).withTrail().build());
        firework.setFireworkMeta(fireworkMeta);
        fireworkMeta.setPower(6);
        Bukkit.getScheduler().runTaskLater(this.plugin, firework::detonate, 25L);
    }


    private Location getUppedLocation(Location location) {
        Location newLocation = location.clone();
        newLocation.setY(location.getY() + 1.5);
        return newLocation;
    }

    private String getHealth(int health) {
        return
                health > 55 ? ("&a" + health + " ♥") :
                health > 40 ? ("&e" + health + " ♥") :
                health > 25 ? ("&6" + health + " ♥") :
                health > 9 ? ("&c" + health + " ♥") :
                ("&4" + health + " ♥");
    }

    private boolean locationEquals(Location location1, Location location2) {
        if(location1.getWorld() != location2.getWorld()) return false;
        if(location1.getX() != location2.getX()) return false;
        if(location1.getY() != location2.getY()) return false;
        return location1.getZ() == location2.getZ();
    }
}
