package net.crankedpvp.envoys.struct;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.envoys.EnvoyPlugin;
import org.bukkit.*;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.inventory.meta.FireworkMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class EnvoyManager {

    public static String prefix = "&d&lEnvoys &8➥ ";

    private EnvoyPlugin plugin;
    public EnvoyManager(EnvoyPlugin plugin) {
        this.plugin = plugin;
        this.active = false;
    }

    @Getter @Setter
    private int remainingCrates = 0;

    @Getter @Setter
    private boolean active;

    @Getter @Setter
    private List<Location> locations = new ArrayList<>();


    public void handleCrateSpawning() {
        List<Location> locations = new ArrayList<>(getLocations());
        List<Location> finalLocations = new ArrayList<>();
        int crates = Bukkit.getOnlinePlayers().size() > 15 ? Bukkit.getOnlinePlayers().size() / 3 : 7;
        for(int i = 0; i < crates; i++) {
            Location location = locations.get(ThreadLocalRandom.current().nextInt(0, locations.size() - 1));
            locations.remove(location);
            finalLocations.add(location);
        }
        this.remainingCrates = finalLocations.size();
        finalLocations.stream()
                .filter(location -> location.getBlock().getType() == Material.AIR)
                .collect(Collectors.toList())
                .forEach(crateLocation -> {
                    crateLocation.getBlock().setType(Material.CHEST);
                    ArmorStand armorStand = (ArmorStand)crateLocation.getWorld().spawnEntity(crateLocation.clone().add(0.5D, 0.1D, 0.5D), EntityType.ARMOR_STAND);
                    armorStand.setCustomName(CC.translate("&6✧ &e&lEnvoy Crate &6✧"));
                    armorStand.setCustomNameVisible(true);
                    armorStand.setGravity(false);
                    armorStand.setVisible(false);
                    armorStand.setSmall(true);
                    Firework firework = crateLocation.getWorld().spawn(crateLocation.clone().add(0.5D, 0.0D, 0.5D), Firework.class);
                    FireworkMeta fireworkMeta = firework.getFireworkMeta();
                    fireworkMeta.setPower(0);
                    fireworkMeta.addEffect(FireworkEffect.builder().withColor(Color.RED).withFade(Color.WHITE)
                            .with(FireworkEffect.Type.BALL_LARGE).flicker(true).build());
                    firework.setFireworkMeta(fireworkMeta);
                });
    }

    public void handleCrateRemoving() {
        this.locations.stream()
                .filter(Objects::nonNull)
                .filter(location -> location.getBlock().getType() == Material.CHEST)
                .forEach(this::removeCrateAt);
    }

    public void removeCrateAt(Location location) {
        location.getBlock().setType(Material.AIR);
        removeNearbyHologram(location);
    }

    public void removeNearbyHologram(Location location) {
        for (Entity entity : location.getWorld().getNearbyEntities(location, 0.3D, 0.6D, 0.3D)) {
            if (!(entity instanceof ArmorStand))
                continue;
            entity.remove();
        }
    }

    public void endEnvoyEvent() {
        this.plugin.getEnvoyManager().setActive(false);
        this.plugin.getServer().getOnlinePlayers()
                .stream()
                .filter(Objects::nonNull) //TODO filter people with envoy messages enabled
                .forEach(player -> player.sendMessage(CC.translate(EnvoyManager.prefix + "&cThe envoy event has ended")));
        this.handleCrateRemoving();
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, this::startEnvoyEvent, 20L * 60 * ThreadLocalRandom.current().nextInt(25, 35));
    }

    public void startEnvoyEvent() {
        if(this.isActive()) return;
        this.plugin.getEnvoyManager().setActive(true);
        this.handleCrateSpawning();
        this.plugin.getServer().getOnlinePlayers()
                .stream()
                .filter(Objects::nonNull) //TODO filter people with envoy messages enabled
                .forEach(player -> player.sendMessage(CC.translate(EnvoyManager.prefix + "&aAn envoy event has just started &7(" + this.getRemainingCrates() + " Crates)")));
    }
}
