package net.crankedpvp.voyages.tasks;

import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.voyage.Voyage;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.scheduler.BukkitRunnable;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

public class SpawnPortalTask extends BukkitRunnable {

    private final Location location;
    private final Voyage voyage;
    private boolean finishedPlacingEndPortal;
    private boolean finishedPlacingEndPortalFrame;
    private final ParticleBuilder particleBuilder;
    private final ParticleBuilder finalParticleBuilder;

    private int i;
    private int y;

    public SpawnPortalTask(Location location, Voyage voyage) {
        this.location = location;
        this.voyage = voyage;
        this.finishedPlacingEndPortal = false;
        this.finishedPlacingEndPortalFrame = false;
        this.i = -1;
        this.y = -1;
        this.particleBuilder = new ParticleBuilder(ParticleEffect.SPELL_WITCH);
        this.finalParticleBuilder = new ParticleBuilder(ParticleEffect.FIREWORKS_SPARK);
    }

    @Override
    public void run() {
        if (finishedPlacingEndPortal && finishedPlacingEndPortalFrame) {
            UpdatePortalTask updatePortalTask = new UpdatePortalTask(this.voyage);
            updatePortalTask.runTaskTimer(VoyagePlugin.getInstance(), 0L, 20L);
            this.location.getWorld().playSound(this.location, Sound.PORTAL_TRAVEL, 0.5f, 0.5f);
            this.finalParticleBuilder.setAmount(100).setSpeed(0.1f).setLocation(this.location.clone().add(0.5, 1, 0.5)).display();
            this.cancel();
            return;
        }

        if (!finishedPlacingEndPortalFrame) {
            this.placeEndPortalFrames();
            return;
        }

        this.placeEndPortalBlock();
    }

    public void placeEndPortalBlock() {
        Location blockSpawnLocation = new Location(this.location.getWorld(), location.getBlockX() + i, location.getBlockY(), location.getBlockZ() + y);
        blockSpawnLocation.getBlock().setType(Material.ENDER_PORTAL);
        this.location.getWorld().playSound(blockSpawnLocation, Sound.ENDERMAN_TELEPORT, 1.0f, 1.0f);
        this.particleBuilder.setAmount(100).setSpeed(0.1f).setLocation(blockSpawnLocation.add(0.5, 1, 0.5)).display();

        if (i == 1 && y == 1) {
            this.finishedPlacingEndPortal = true;
        }

        if (i == 1) {
            this.y++;
            this.i = -1;
            return;
        }

        this.i++;
    }

    public void placeEndPortalFrames() {
        this.createSquareWithoutCorners();

        this.finishedPlacingEndPortalFrame = true;
    }

    public void createSquareWithoutCorners() {
        new Location(location.getWorld(), location.getX() + 2, location.getY(), location.getZ() + 1).getBlock().setType(Material.ENDER_PORTAL_FRAME);
        new Location(location.getWorld(), location.getX() + 2, location.getY(), location.getZ()).getBlock().setType(Material.ENDER_PORTAL_FRAME);
        new Location(location.getWorld(), location.getX() + 2, location.getY(), location.getZ() - 1).getBlock().setType(Material.ENDER_PORTAL_FRAME);

        new Location(location.getWorld(), location.getX() - 2, location.getY(), location.getZ() + 1).getBlock().setType(Material.ENDER_PORTAL_FRAME);
        new Location(location.getWorld(), location.getX() - 2, location.getY(), location.getZ()).getBlock().setType(Material.ENDER_PORTAL_FRAME);
        new Location(location.getWorld(), location.getX() - 2, location.getY(), location.getZ() - 1).getBlock().setType(Material.ENDER_PORTAL_FRAME);

        new Location(location.getWorld(), location.getX() + 1, location.getY(), location.getZ() + 2).getBlock().setType(Material.ENDER_PORTAL_FRAME);
        new Location(location.getWorld(), location.getX(), location.getY(), location.getZ() + 2).getBlock().setType(Material.ENDER_PORTAL_FRAME);
        new Location(location.getWorld(), location.getX() - 1, location.getY(), location.getZ() + 2).getBlock().setType(Material.ENDER_PORTAL_FRAME);

        new Location(location.getWorld(), location.getX() + 1, location.getY(), location.getZ() - 2).getBlock().setType(Material.ENDER_PORTAL_FRAME);
        new Location(location.getWorld(), location.getX(), location.getY(), location.getZ() - 2).getBlock().setType(Material.ENDER_PORTAL_FRAME);
        new Location(location.getWorld(), location.getX() - 1, location.getY(), location.getZ() - 2).getBlock().setType(Material.ENDER_PORTAL_FRAME);
    }
}
