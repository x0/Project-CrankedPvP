package net.crankedpvp.factionlogs.listeners;

import com.massivecraft.factions.Faction;
import com.massivecraft.factions.event.*;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.factionlogs.struct.impl.*;
import net.crankedpvp.factionlogs.utils.FactionsLogsAPI;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

public class FactionListeners implements Listener {

    @EventHandler
    public void onCBusterPlace(BlockPlaceEvent event) {
        if (ItemUtils.isAirOrNull(event.getItemInHand())) return;
        if (event.getItemInHand().getType() != Material.ENDER_PORTAL_FRAME) return;
        NBTItem nbtItem = new NBTItem(event.getItemInHand());
        if(!nbtItem.hasKey("kore.chunkbuster.isbuster")) return;
        Faction faction = FactionUtils.getFaction(event.getPlayer());
        FactionsLogsAPI.log(faction.getId(), new ChunkBust(event.getBlock().getLocation(), event.getPlayer().getUniqueId()));
    }

    @EventHandler
    public void onLandClaim(LandClaimEvent event) {
        if (event.isCancelled()) return;
        FactionsLogsAPI.log(event.getFactionId(), new LandClaim(event.getfPlayer().getPlayer().getUniqueId(), event.getPlayer().getLocation()));
    }

    @EventHandler
    public void onLandUnClaim(LandUnclaimEvent event) {
        if (event.isCancelled()) return;
        FactionsLogsAPI.log(event.getFactionId(), new LandUnclaim(event.getfPlayer().getPlayer().getUniqueId(), event.getPlayer().getLocation()));
    }

    @EventHandler
    public void onLandUnClaimAll(LandUnclaimAllEvent event) {
        if (event.isCancelled()) return;
        FactionsLogsAPI.log(event.getFactionId(), new LandUnclaimAll(event.getfPlayer().getPlayer().getUniqueId()));
    }

    @EventHandler
    public void onRadiusLandClaim(LandClaimRadiusEvent event) {
        if (event.isCancelled()) return;
        FactionsLogsAPI.log(event.getFactionId(), new RadiusLandClaim(event.getfPlayer().getPlayer().getUniqueId(), event.getfPlayer().getLocation(), event.getRadius()));
    }


    @EventHandler
    public void onPlayerJoinFaction(FPlayerJoinEvent event) {
        if (event.isCancelled()) return;
        FactionsLogsAPI.log(event.getFaction().getId(), new PlayerJoin(event.getfPlayer().getPlayer().getUniqueId(), event.getReason()));
    }

    @EventHandler
    public void onPlayerLeaveFaction(FPlayerLeaveEvent event) {
        if (event.isCancelled()) return;
        if (event.getfPlayer() == null) return;
        if (event.getfPlayer().getPlayer() == null) return;
        if (event.getfPlayer().getPlayer().getUniqueId() == null) return;
        if (event.getReason() == null) return;
        FactionsLogsAPI.log(event.getFaction().getId(), new PlayerLeave(event.getfPlayer().getPlayer().getUniqueId(), event.getReason()));
    }

    @EventHandler
    public void onRelationChange(FactionRelationEvent event) {
        FactionsLogsAPI.log(event.getFaction().getId(), new RelationEdits(event.getFaction(), event.getTargetFaction(), event.getOldRelation(), event.getRelation()));
        FactionsLogsAPI.log(event.getTargetFaction().getId(), new RelationEdits(event.getFaction(), event.getTargetFaction(), event.getOldRelation(), event.getRelation()));
    }

    @EventHandler
    public void onFactionRename(FactionRenameEvent event) {
        if (event.isCancelled()) return;
        FactionsLogsAPI.log(event.getFaction().getId(), new FactionRename(event.getPlayer().getUniqueId(), event.getOldFactionTag(), event.getFactionTag()));
    }

    @EventHandler
    public void onFactionCreate(FactionCreateEvent event) {
        FactionsLogsAPI.getFactionLogs(event.getFaction()).clear();
    }
}