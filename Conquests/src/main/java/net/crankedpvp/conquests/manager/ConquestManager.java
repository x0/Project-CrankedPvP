package net.crankedpvp.conquests.manager;

import com.massivecraft.factions.Faction;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.conquests.ConquestsPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.inventory.meta.FireworkMeta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class ConquestManager {

    private final ConquestsPlugin plugin;
    public ConquestManager(ConquestsPlugin plugin) {
        this.plugin = plugin;
        this.locationList = new ArrayList<>();
        this.hitsPerFaction = new HashMap<>();
        this.cooldownToHit = new ArrayList<>();
    }

    public final static int HEALTH = 50;

    @Getter
    private List<Player> cooldownToHit;

    @Getter
    private List<Location> locationList;

    @Getter
    private Map<Faction, Integer> hitsPerFaction;

    @Getter @Setter
    private Faction lastFactionWon;

    @Getter @Setter
    private Location currentLocation;

    @Getter
    private boolean active;

    public void start() {
        this.plugin.setupCalendar();
        if(this.isActive()) return;
        this.spawnConquestBeacon();
        this.hitsPerFaction.clear();
        this.cooldownToHit.clear();
        this.active = true;
    }

    private void spawnConquestBeacon() {
        final List<Location> locationList = new ArrayList<>(this.locationList);
        final Location location = locationList.get(ThreadLocalRandom.current().nextInt(locationList.size()));

        if(location.getBlock().getType() == Material.AIR) {

            this.plugin.getConquestManager().setCurrentLocation(location);

            this.active = true;
            location.getBlock().setType(Material.BEACON);

            this.spawnFirework(location);
            this.addHologram(location);
        } else {
            System.out.println("[-] Theres a block in the way for the conquest, buddy.");
        }
    }

    private void addHologram(Location location) {
        ArmorStand armorStand = (ArmorStand)location.getWorld().spawnEntity(location.clone().add(0.5D, 0.1D, 0.5D), EntityType.ARMOR_STAND);
        armorStand.setCustomName(CC.translate("&d&lConquest Beacon"));
        armorStand.setCustomNameVisible(true);
        armorStand.setGravity(false);
        armorStand.setVisible(false);
        armorStand.setSmall(true);
    }

    private void spawnFirework(Location location) {
        Firework firework = location.getWorld().spawn(location.clone().add(0.5D, 0.0D, 0.5D), Firework.class);
        FireworkMeta fireworkMeta = firework.getFireworkMeta();
        fireworkMeta.setPower(0);
        fireworkMeta.addEffect(FireworkEffect.builder().withColor(Color.PURPLE).withFade(Color.AQUA)
                .with(FireworkEffect.Type.STAR).trail(true).flicker(true).build());
        firework.setFireworkMeta(fireworkMeta);
    }

    public void stop() {
        this.plugin.setupCalendar();
        if(!this.isActive()) return;

        Location location = this.getCurrentLocation();
        for (Entity entity : location.getWorld().getNearbyEntities(location, 0.3D, 0.6D, 0.3D)) {
            if (!(entity instanceof ArmorStand))
                continue;
            entity.remove();
        }
        if(location.getBlock().getType() == Material.BEACON)
            location.getBlock().setType(Material.AIR);

        this.setCurrentLocation(null);
        this.hitsPerFaction.clear();
        this.active = false;
        this.cooldownToHit.clear();
    }


    public void debugAndRemoveConquestChests() {
        for(Location location : this.getLocationList()) {
            for (Entity entity : location.getWorld().getNearbyEntities(location, 0.3D, 0.6D, 0.3D)) {
                if (!(entity instanceof ArmorStand))
                    continue;
                entity.remove();
            }
            if(location.getBlock().getType() == Material.BEACON)
                location.getBlock().setType(Material.AIR);
        }
    }
}
