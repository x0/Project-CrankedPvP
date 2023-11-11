package net.crankedpvp.underworld.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldWarpCooldown;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Collections;

public class UnderworldWarpTask extends BukkitRunnable {

    private final Player player;
    private final UnderworldPlayer underworldPlayer;
    private final Location location;
    private int teleportWarmupTime;
    private final Location playerLocation;

    public UnderworldWarpTask(Player player, UnderworldPlayer underworldPlayer, Location location) {
        this.player = player;
        this.underworldPlayer = underworldPlayer;
        this.location = location;
        this.teleportWarmupTime = 5;
        this.playerLocation = player.getLocation();

        this.player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7Warping you in &c5s&7, do not move..."));
        CooldownUtils.registerCooldown(this.player, new UnderworldWarpCooldown());
    }


    //TODO: gotta look into this, was causing a distance error cause in other world
    @Override
    public void run() {
        if (!this.playerLocation.getWorld().getName().equals(this.player.getLocation().getWorld().getName())) {
            this.cancel();
            return;
        }

        if (this.playerLocation.distance(this.player.getLocation()) > 0.5) {
            this.player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7Pending teleportation request &ccancelled&7."));
            CooldownUtils.removeCooldown(this.player, UnderworldWarpCooldown.COOLDOWN_NAME);
            this.cancel();
            return;
        }

        if (this.teleportWarmupTime <= 0) {

            if (!InventoryUtils.isEmptyInventory(this.player)) {
                this.player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7Pending teleportation request &ccancelled&7, You need an &cempty&7 inventory to warp to the underworld."));
                CooldownUtils.removeCooldown(this.player, UnderworldWarpCooldown.COOLDOWN_NAME);
                this.cancel();
                return;
            }

            this.player.teleport(this.location);
            this.player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7Warping you to the &cUnderworld&7."));
            this.player.setFlying(false);
            this.player.setAllowFlight(false);
            this.underworldPlayer.giveGear();
            UnderworldPlugin.getInstance().getGlobalEventManager().sendAllEventsMessage(Collections.singletonList(this.player));
            this.cancel();

            Bukkit.getScheduler().runTaskLater(UnderworldPlugin.getInstance(), () -> {
                this.player.setFlying(false);
                this.player.setAllowFlight(false);
            }, 20L);

            return;
        }

        this.decrementTime();
    }

    private void decrementTime() {
        this.teleportWarmupTime--;
    }
}
