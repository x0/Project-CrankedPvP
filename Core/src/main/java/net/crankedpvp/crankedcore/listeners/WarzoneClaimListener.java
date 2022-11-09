package net.crankedpvp.crankedcore.listeners;

import com.massivecraft.factions.FLocation;
import com.massivecraft.factions.Faction;
import com.massivecraft.factions.event.LandClaimEvent;
import com.sk89q.worldedit.BlockVector;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.HashMap;
import java.util.Map;

public class WarzoneClaimListener implements Listener {

    private Map<String, String> regions;
    private String warzoneRegionName;
    private String claimLimiterRegionName;

    public void setWarzoneRegionName(String warzoneRegionName) {
        this.warzoneRegionName = warzoneRegionName;
    }

    public String getWarzoneRegionName() {
        return this.warzoneRegionName;
    }

    public void setClaimLimiterRegionName(String claimLimiterRegionName) {
        this.claimLimiterRegionName = claimLimiterRegionName;
    }

    public String getClaimLimiterRegionName() {
        return this.claimLimiterRegionName;
    }

    public WarzoneClaimListener() {
        this.regions = new HashMap<>();
        this.regions.put("spawn_warzone", "spawnwarzoneclaimlimiter");
        this.regions.put("desert_warzone", "desertwarzoneclaimlimiter");
        this.regions.put("demonic_warzone", "demonicwarzoneclaimlimiter");

    }

    @EventHandler
    public void onLandClaim(LandClaimEvent event) {
        World w = event.getLocation().getWorld();
        FLocation fl = event.getLocation();
        if (isCloseToWarzone(w.getChunkAt((int)fl.getX(), (int)fl.getZ()))) {
            String rn = getFixedRegionName();
            if (!canClaim(event.getFaction(), getClaimLimiterRegionName(), Bukkit.getWorld(w.getName()))) {
                String msg = Language.CLAIM_MAX_REACHED.getMessage().replace("%max%", Language.max_warzone_claims.getMessage());
                msg = msg.replace("%region%", rn);
                event.getPlayer().sendMessage(CC.translate(msg));
                event.setCancelled(true);
                return;
            }
            System.out.println("Deb 3");
            event.getPlayer().sendMessage(CC.translate(Language.CLAIM_OBTAINED.getMessage().replace("%region%", rn)));
            event.getFaction().getOnlinePlayers().forEach(p -> {
                if (p != event.getPlayer()) {
                    String msg = Language.CLAIM_OBTAINED_OTHER.getMessage().replace("%claimer%", event.getPlayer().getName());
                    msg = msg.replace("%region%", rn);
                    p.sendMessage(CC.translate(msg));
                }
            });
        }
    }

    private boolean canClaim(Faction faction, String region, World world) {
        if (faction.isWarZone()) return true;
        return getClaimsInRadius(faction, region, world) < Integer.parseInt(Language.max_warzone_claims.getValue());
    }

    private int getClaimsInRadius(Faction faction, String regionName, World world) {
        WorldGuardPlugin worldGaurd = WorldGuardPlugin.inst();
        RegionManager manager = worldGaurd.getRegionManager(world);
        ProtectedRegion region = manager.getRegion(regionName);
        BlockVector topLeft = region.getMaximumPoint();
        BlockVector bottom = region.getMinimumPoint();
        int maxChunkX = topLeft.getBlockX() >> 4;
        int maxChunkZ = topLeft.getBlockZ() >> 4;
        int minChunkX = bottom.getBlockX() >> 4;
        int minChunkZ = bottom.getBlockZ() >> 4;
        int claims = 0;
        for (int x = minChunkX; x <= maxChunkX; x++) {
            for (int z = minChunkZ; z <= maxChunkZ; z++) {
                FLocation flocation = new FLocation(world.getName(), x, z);
                Faction at = FactionUtils.getFactionAt(flocation);
                if (at == faction)
                    claims++;
            }
        }
        return claims;
    }

    private boolean isCloseToWarzone(Chunk c) {
        int x;
        if (checkChunk(c)) return true;
        return checkChunk(c);
    }

    private boolean checkChunk(Chunk c) {
        int x;
        for (x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                if (x != 0 || z != 0) {
                    Chunk ch = c.getWorld().getChunkAt(c.getX() + x, c.getZ() + z);
                    Location l = ch.getBlock(8, 8, 8).getLocation();
                    FLocation fl = new FLocation(l);
                    if (FactionUtils.getFactionAt(fl).isWarZone() && WorldGuardUtils.canPvPInRegion(l)) {
                        String regionName = WorldGuardUtils.getRegionName(l);
                        if (regionName.contains("warzone")) {
                            setWarzoneRegionName(regionName);
                            setClaimLimiterRegionName(this.regions.get(regionName));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private String getFixedRegionName() {
        String regionName;
        if (getWarzoneRegionName() != null) {
            int endoff = getWarzoneRegionName().indexOf("w");
            regionName = getWarzoneRegionName().substring(0, endoff);
            regionName = regionName.replace(regionName.substring(0, 1), regionName.substring(0, 1).toUpperCase());
        } else {
            regionName = "UNKNOWN";
        }
        if (regionName.equalsIgnoreCase("Spa"))
            regionName = "Spawn";
        regionName = regionName.replace("_", "");
        return regionName;
    }
}
