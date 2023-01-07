package net.crankedpvp.crankedutils.utils;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public final class PVPUtils {

    private PVPUtils() {

    }

    public static boolean canPVP(Player firstPlayer, LivingEntity secondEntity) {
        if (!WorldGuardUtils.canPvPInRegion(firstPlayer.getLocation())) return false;
        if (!WorldGuardUtils.canPvPInRegion(secondEntity.getLocation())) return false;
        if (!(secondEntity instanceof Player)) return true;
        Player secondPlayer = (Player) secondEntity;
        return FactionUtils.cantPvPFaction(firstPlayer, secondPlayer) ||
                (firstPlayer.getWorld().getName().equals("tournament_world") && secondPlayer.getWorld().getName().equals("tournament_world"));
    }

    public static boolean canPvPInRegion(Player player) {
        return WorldGuardUtils.canPvPInRegion(player.getLocation());
    }

    public static boolean isCritical(Player p) {
        return (p.getVelocity().getY() + 0.0784000015258789) <= 0;
    }

    public static boolean canPvPInRegion(Location location) {
        return WorldGuardUtils.canPvPInRegion(location);
    }

    public static List<Player> getNearbyPlayers(Player player, int radius) {
        List<Player> nearbyPlayers = new ArrayList<>();
        nearbyPlayers.add(player);
        for (Entity nearbyEntity : player.getNearbyEntities(radius, radius, radius)) {
            if (nearbyEntity instanceof Player)
                nearbyPlayers.add((Player) nearbyEntity);
        }
        return nearbyPlayers;
    }

    public static List<Player> getNearbyPlayers(Location location, int radius) {
        List<Player> nearbyPlayers = new ArrayList<>();
        for (Entity nearbyEntity : location.getWorld().getNearbyEntities(location, radius, radius, radius)) {
            if (nearbyEntity instanceof Player)
                nearbyPlayers.add((Player) nearbyEntity);
        }
        return nearbyPlayers;
    }


    public static List<Player> getNearbyPlayersExceptPlayer(Player player, int radius) {
        List<Player> nearbyPlayers = new ArrayList<>();
        for (Entity nearbyEntity : player.getNearbyEntities(radius, radius, radius)) {
            if (nearbyEntity instanceof Player)
                nearbyPlayers.add((Player) nearbyEntity);
        }
        return nearbyPlayers;
    }

    public static List<Player> getNearbyEnemyPlayers(Player player, int radius) {
        List<Player> nearbyPlayers = new ArrayList<>();
        nearbyPlayers.add(player);
        for (Entity nearbyEntity : player.getNearbyEntities(radius, radius, radius)) {
            if (nearbyEntity instanceof Player)
                nearbyPlayers.add((Player) nearbyEntity);
        }
        return nearbyPlayers;
    }

    public static List<Player> getNearbyEnemyPlayersExceptPlayer(Player player, int radius) {
        List<Player> nearbyPlayers = new ArrayList<>();
        for (Entity nearbyEntity : player.getNearbyEntities(radius, radius, radius)) {
            if (nearbyEntity instanceof Player) {
                if (canPVP(player, (LivingEntity) nearbyEntity)) {
                    nearbyPlayers.add((Player) nearbyEntity);
                }
            }
        }
        return nearbyPlayers;
    }
}
