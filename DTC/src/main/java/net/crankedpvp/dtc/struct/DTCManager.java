package net.crankedpvp.dtc.struct;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import net.crankedpvp.dtc.DTCPlugin;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.inventory.meta.FireworkMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class DTCManager {

    private DTCPlugin plugin;
    public DTCManager(DTCPlugin plugin) {
        this.plugin = plugin;
        this.locationList = new ArrayList<>();
        this.cooldownToHit = new ArrayList<>();
    }

    public static String prefix = "&6&lCore &8➥ ";

    @Getter
    private List<Location> locationList;

    @Getter @Setter
    private Location currentLocation;

    @Getter @Setter
    private boolean active = false;

    @Getter @Setter
    private int health = 0;

    @Getter
    private List<Player> cooldownToHit;

    public Location startEvent() {
        if(this.isActive()) return null;

        final List<Location> locationList = new ArrayList<>(this.plugin.getDtcManager().getLocationList());
        final Location location = locationList.get(ThreadLocalRandom.current().nextInt(locationList.size()));

        if(location.getBlock().getType() == Material.AIR) {

            this.plugin.getDtcManager().setCurrentLocation(location);

            this.plugin.getDtcManager().setActive(true);
            this.plugin.getDtcManager().setCurrentLocation(location);
            this.plugin.getDtcManager().setHealth(15);
            location.getBlock().setType(Material.BEACON);
            ArmorStand armorStand = (ArmorStand)location.getWorld().spawnEntity(location.clone().add(0.5D, 0.1D, 0.5D), EntityType.ARMOR_STAND);
            armorStand.setCustomName(CC.translate("&6&l✧&e&l✧ &6&lCore &e&l✧&6&l✧"));
            armorStand.setCustomNameVisible(true);
            armorStand.setGravity(false);
            armorStand.setVisible(false);
            armorStand.setSmall(true);
            Firework firework = location.getWorld().spawn(location.clone().add(0.5D, 0.0D, 0.5D), Firework.class);
            FireworkMeta fireworkMeta = firework.getFireworkMeta();
            fireworkMeta.setPower(0);
            fireworkMeta.addEffect(FireworkEffect.builder().withColor(Color.ORANGE).withFade(Color.YELLOW)
                    .with(FireworkEffect.Type.STAR).trail(true).flicker(true).build());
            firework.setFireworkMeta(fireworkMeta);
            this.plugin.getServer().getOnlinePlayers().forEach(player -> player.sendMessage(CC.translate(prefix + "&eA destroy the core event has started at: &7" + LocationUtils.locationToFancy(location))));
            return location;

        } else {
            System.out.println("[-] DTC Event force ended due to dtc block obstruction");
        }

        return null;
    }

    public void endEvent() {
        if(this.getCurrentLocation() == null) return;
        Location location = this.getCurrentLocation();
        for (Entity entity : location.getWorld().getNearbyEntities(location, 0.3D, 0.6D, 0.3D)) {
            if (!(entity instanceof ArmorStand))
                continue;
            entity.remove();
        }
        if(location.getBlock().getType() == Material.BEACON)
            location.getBlock().setType(Material.AIR);
        this.setActive(false);
        this.setHealth(0);
        this.setCurrentLocation(null);
        this.getCooldownToHit().clear();
    }

    public void removeAllCores() {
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
