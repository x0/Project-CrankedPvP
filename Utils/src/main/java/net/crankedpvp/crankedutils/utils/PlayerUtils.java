package net.crankedpvp.crankedutils.utils;


import io.netty.util.internal.ThreadLocalRandom;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;

import java.text.DecimalFormat;
import java.util.List;
import java.util.stream.Collectors;

public class PlayerUtils {

    public static void giveOrDropProtectedItem(Player player, ItemStack item, int protectionTimer) {
        if (player.getInventory().firstEmpty() != -1) {
            player.getInventory().addItem(item);
            return;
        }
        dropProtectedItem(player, player.getLocation(), item, protectionTimer);

    }

    public static int getSpoofedPing(Player player) {
        /*int ping = ((CraftPlayer) player).getHandle().ping;
        if (ping == 0) {
            ping = ThreadLocalRandom.current().nextInt(90, 150);
        } else if (ping > 80 && ping < 210) {
            ping = ThreadLocalRandom.current().nextInt(40, 80);

        } else if
        (ping > 210) {
            ping = ThreadLocalRandom.current().nextInt(100, 140);
        }
        return ping;*/
        int ping = ((CraftPlayer) player).getHandle().ping;
        return ping < 45 ? ping : ping - 30;
    }

    public static void dropProtectedItem(Player player, Location location, ItemStack itemStack, int protectionTimer) {
        Item itemEntity = location.getWorld().dropItem(location, itemStack);
        itemEntity.setMetadata("protectedItem", new FixedMetadataValue(CrankedUtils.getInstance(), protectionTimer == -1 ? (long) protectionTimer : System.currentTimeMillis() + (protectionTimer * 1000L)));
        itemEntity.setMetadata("protectedOwner", new FixedMetadataValue(CrankedUtils.getInstance(), player.getUniqueId().toString()));
    }

    public static boolean isPlayerBehind(final Player player, final Entity theEntity) {
        Location playerLoc = player.getLocation();
        Location targetLoc = theEntity.getLocation();
        double pvecy = -Math.sin(Math.toRadians(playerLoc.getPitch()));
        double pvecx = -Math.cos(Math.toRadians(playerLoc.getPitch())) * Math.sin(Math.toRadians(playerLoc.getYaw()));
        double pvecz = Math.cos(Math.toRadians(playerLoc.getPitch())) * Math.cos(Math.toRadians(playerLoc.getYaw()));
        double tvecy = -Math.sin(Math.toRadians(targetLoc.getPitch()));
        double tvecx = -Math.cos(Math.toRadians(targetLoc.getPitch())) * Math.sin(Math.toRadians(targetLoc.getYaw()));
        double tvecz = Math.cos(Math.toRadians(targetLoc.getPitch())) * Math.cos(Math.toRadians(targetLoc.getYaw()));
        double dot = tvecx * pvecx + tvecy * pvecy + tvecz * pvecz;
        return dot > 0.6;
    }

    public static List<Player> getNearbyPlayers(Player player, double radius) {
        return player.getNearbyEntities(radius, radius, radius).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player) entity)
                .filter(player::canSee)
                .collect(Collectors.toList());
    }

    public static void teleportPlayerToClosestLocation(Player player) {
        Location location = player.getLocation().getBlock().getLocation();
        location.setX(location.getX() + 0.5);
        location.setZ(location.getZ() + 0.5);
        player.teleport(location);
    }
}
