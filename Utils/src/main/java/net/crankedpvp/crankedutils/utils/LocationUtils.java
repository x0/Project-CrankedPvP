package net.crankedpvp.crankedutils.utils;

import org.bukkit.Location;
import org.bukkit.block.Block;

import java.util.Random;

public class LocationUtils {
    public static Location getNearbyLocation(Location l, int radius, int minDistance, int yBoost) {
        Random rand = new Random();
        Location rand_loc = l.clone();
        rand_loc.add((rand.nextBoolean() ? 1 : -1) * (rand.nextInt(radius) + minDistance), 0.0, (rand.nextBoolean() ? 1 : -1) * (rand.nextInt(radius) + minDistance));
        rand_loc.add(0.5, yBoost, 0.5);
        Block b = rand_loc.getWorld().getHighestBlockAt(rand_loc).getLocation().getBlock();
        return (double) b.getY() < rand_loc.getY() ? b.getLocation() : rand_loc;
    }

    public static String locationToFancy(Location location) {
        return "[" + location.getWorld().getName() + "," + Math.round(location.getX()) + "," + Math.round(location.getY()) + "," + Math.round(location.getZ()) + "]";
    }

    public static String locationToFancySav(Location location) {
        return "X: " + Math.round(location.getX()) + " Y: " + Math.round(location.getY()) + " Z: " + Math.round(location.getZ());
    }
}
