package net.crankedpvp.crankedcore.listeners;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.util.Vector;

public class AntiBlockGlitchListener implements Listener {
    @EventHandler
    public void preventBlockGlitch(BlockPlaceEvent event) {
        if (!event.isCancelled()) return;

        Player player = event.getPlayer();
        Location location = player.getLocation();
        Location blockLocation = event.getBlock().getLocation();

        blockLocation.setX(getAccurateCoord(blockLocation.getX()));
        blockLocation.setZ(getAccurateCoord(blockLocation.getZ()));

        if ((int) location.getX() != (int) blockLocation.getX() ) return;

        if ((int) location.getZ() != (int) blockLocation.getZ()) return;

        player.setVelocity(new Vector(0, -1, 0));
    }

    private double getAccurateCoord(double coord) {
        if (coord < 0) return coord + 1.0;
        return coord;
    }
}
