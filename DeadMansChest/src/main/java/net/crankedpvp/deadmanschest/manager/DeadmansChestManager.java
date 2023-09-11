package net.crankedpvp.deadmanschest.manager;

import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.deadmanschest.DeadmansChestPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.inventory.meta.FireworkMeta;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class DeadmansChestManager {

    private final DeadmansChestPlugin plugin;
    public DeadmansChestManager(DeadmansChestPlugin plugin) {
        this.plugin = plugin;
        this.locationList = new ArrayList<>();
        this.hitsPerFaction = new HashMap<>();
        this.cooldownToHit = new ArrayList<>();
    }

    public final static int HEALTH = 150;

    @Getter
    private final List<Player> cooldownToHit;

    @Getter
    private final List<Location> locationList;

    @Getter
    private final Map<Faction, Integer> hitsPerFaction;

    @Getter @Setter
    private Faction lastFactionWon;

    @Getter @Setter
    private Location currentLocation;

    @Getter
    private boolean active;

    @Getter
    private long startTime = 0L;

    public void start() {
        if(this.isActive()) return;
        this.startTime = System.currentTimeMillis();
        this.spawnDeadmansChest();
        this.hitsPerFaction.clear();
        this.cooldownToHit.clear();
        this.active = true;

        for(Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendMessage("");
            onlinePlayer.sendMessage(CC.translate("&d&lDead Mans Chest"));
            onlinePlayer.sendMessage(CC.translate(" &f• Status: &a&lACTIVE"));
            onlinePlayer.sendMessage(CC.translate(" &f• Located: &d/warp nether &7(West)"));
            onlinePlayer.sendMessage(CC.translate(" &f• Information: &d/deadmanschest"));
            onlinePlayer.sendMessage("");
        }
    }

    private void spawnDeadmansChest() {
        final List<Location> locationList = new ArrayList<>(this.locationList);
        final Location location = locationList.get(ThreadLocalRandom.current().nextInt(locationList.size()));

        if(location.getBlock().getType() == Material.AIR) {

            this.plugin.getDeadmansChestManager().setCurrentLocation(location);

            this.active = true;
            location.getBlock().setType(Material.ENDER_CHEST);

            this.spawnFirework(location);
            this.addHologram(location);
        } else {
            System.out.println("[-] Theres a block in the way for the dead mans chest, buddy.");
        }
    }

    private void addHologram(Location location) {
        ArmorStand armorStand = (ArmorStand)location.getWorld().spawnEntity(location.clone().add(0.5D, 0.9D, 0.5D), EntityType.ARMOR_STAND);
        armorStand.setCustomName(CC.translate("&d&lDead Mans Chest"));
        armorStand.setCustomNameVisible(true);
        armorStand.setGravity(false);
        armorStand.setVisible(false);
        armorStand.setSmall(true);
    }

    private void spawnFirework(Location location) {
        Firework firework = location.getWorld().spawn(location.clone().add(0.5D, 0.0D, 0.5D), Firework.class);
        FireworkMeta fireworkMeta = firework.getFireworkMeta();
        fireworkMeta.setPower(0);
        fireworkMeta.addEffect(FireworkEffect.builder().withColor(Color.AQUA).withFade(Color.PURPLE)
                .with(FireworkEffect.Type.STAR).trail(true).flicker(true).build());
        firework.setFireworkMeta(fireworkMeta);
    }

    public void stop() {
        if(!this.isActive()) return;

        this.hitsPerFaction.clear();
        this.active = false;
        this.cooldownToHit.clear();

        Location location = this.getCurrentLocation();
        Location hologramloc = location.clone();
        hologramloc.setY(location.getY() + 0.9);
        for (Entity entity : location.getWorld().getNearbyEntities(hologramloc, 0.3D, 0.6D, 0.3D)) {
            if (!(entity instanceof ArmorStand))
                continue;
            entity.remove();
        }
        if(location.getBlock().getType() == Material.ENDER_CHEST)
            location.getBlock().setType(Material.AIR);

        this.setCurrentLocation(null);
    }


    public void debugAndRemoveDeadMansChests() {
        for(Location location : this.getLocationList()) {
            Location newLoc = location.clone();
            newLoc.setY(newLoc.getY() + 0.9);
            for (Entity entity : location.getWorld().getNearbyEntities(newLoc, 0.3D, 0.6D, 0.3D)) {
                if (!(entity instanceof ArmorStand))
                    continue;
                entity.remove();
            }
            if(location.getBlock().getType() == Material.ENDER_CHEST) {
                location.getBlock().setType(Material.AIR);
            }

        }
    }
}
