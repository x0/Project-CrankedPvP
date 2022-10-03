package net.crankedpvp.crankedutils.utils;

import com.sk89q.worldedit.Vector;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.flags.DefaultFlag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

public class WorldGuardUtils {

    private static final WorldGuardPlugin worldGuard = getWorldGuard();
    private static Class<?> bukkitUtil;

    static {
        try {
            bukkitUtil = worldGuard.getClass().getClassLoader().loadClass("com.sk89q.worldguard.bukkit.BukkitUtil");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static Method toVector;

    static {
        try {
            toVector = bukkitUtil.getMethod("toVector", Block.class);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    ;




    public static boolean canPvPInRegion(Player player) {
        return canPvPInRegion(player.getLocation());
    }

    public static boolean canPvPInRegion(LivingEntity entity) {
        return canPvPInRegion(entity.getLocation());
    }

    public static boolean canPvPInRegion(Location location) {
        RegionManager regionManager = worldGuard.getRegionManager(location.getWorld());
        ApplicableRegionSet set = regionManager.getApplicableRegions(location);
        return set.queryState(null, DefaultFlag.PVP) != StateFlag.State.DENY;
    }

    public static WorldGuardPlugin getWorldGuard() {
        Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("WorldGuard");
        if (!(plugin instanceof WorldGuardPlugin)) return null;
        return (WorldGuardPlugin) plugin;
    }

    public static String getRegionName(Location l) {
        try {
            Vector blockVector = (Vector)toVector.invoke((Object)null, l.getBlock());
            List<String> regionSet = worldGuard.getGlobalRegionManager().get(l.getWorld()).getApplicableRegionsIDs(blockVector);
            if (regionSet.size() < 1) {
                return "";
            } else {
                String return_region = "";
                int return_priority = -1;

                for (String region : regionSet) {
                    int region_priority = worldGuard.getGlobalRegionManager().get(l.getWorld()).getRegion(region).getPriority();
                    if (return_region.equalsIgnoreCase("")) {
                        return_region = worldGuard.getGlobalRegionManager().get(l.getWorld()).getRegion(region).getId();
                        return_priority = region_priority;
                    }

                    if (region_priority > return_priority) {
                        return_region = worldGuard.getGlobalRegionManager().get(l.getWorld()).getRegion(region).getId();
                        return_priority = region_priority;
                    }
                }

                if (return_region.contains("global")) {
                    return_region = "";
                }

                return return_region;
            }
        } catch (Exception var8) {
            return "";
        }
    }
}
