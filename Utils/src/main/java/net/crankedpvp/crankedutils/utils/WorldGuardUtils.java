package net.crankedpvp.crankedutils.utils;

import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.flags.DefaultFlag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class WorldGuardUtils {

    private static final WorldGuardPlugin worldGuard = getWorldGuard();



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
}
