package net.crankedpvp.staritems.abilities;

import com.google.common.collect.Maps;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;

import java.util.Map;

public class IceTrapAbility {

    private final static int ABILITY_DURATION = 4;

    private final Map<Player, Location> playersAffected;

    private final StarItemsPlugin plugin;
    public IceTrapAbility(StarItemsPlugin plugin) {
        this.plugin = plugin;
        this.playersAffected = Maps.newConcurrentMap();
    }

    public void procAbility(Player sender, Player affected) {
        this.procAbility(sender, affected, "&bFrostbite");
    }

    public void procAbility(Player sender, Player affected, String reason) {
        PlayerUtils.teleportPlayerToClosestLocation(affected);
        this.setSurroundingBlocksToIce(affected);
        for(Player nearbyPlayer : PlayerUtils.getNearbyPlayers(affected, 10)) {
            nearbyPlayer.sendMessage(CC.translate("&6&lStar Items &8" + Arrow.arrow() + " " + reason + " &7has been activated by &c" + sender.getName() + "&7!"));
        }
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> this.finishAbility(affected), ABILITY_DURATION * 20L);
    }

    public void finishAbility(Player affected) {
        this.setSurroundingBlocksToAir(affected);
        affected.sendMessage(CC.translate("&6&lStar Items &8" + Arrow.arrow() + " &7You are no longer affected by the &bFrostbite &7ability"));
    }

    public void setSurroundingBlocksToAir(Player player) {
        Location eyeLoc = this.playersAffected.get(player);
        this.playersAffected.remove(player);
        Block block = eyeLoc.getBlock();
        if(block.getRelative(BlockFace.NORTH).getType() == Material.ICE) block.getRelative(BlockFace.NORTH).setType(Material.AIR);
        if(block.getRelative(BlockFace.EAST).getType() == Material.ICE) block.getRelative(BlockFace.EAST).setType(Material.AIR);
        if(block.getRelative(BlockFace.SOUTH).getType() == Material.ICE) block.getRelative(BlockFace.SOUTH).setType(Material.AIR);
        if(block.getRelative(BlockFace.WEST).getType() == Material.ICE) block.getRelative(BlockFace.WEST).setType(Material.AIR);
        if(block.getRelative(BlockFace.UP).getType() == Material.ICE) block.getRelative(BlockFace.UP).setType(Material.AIR);
    }

    public void setSurroundingBlocksToIce(Player player) {
        Location eyeLoc = player.getEyeLocation();
        this.playersAffected.put(player, eyeLoc);
        Block block = eyeLoc.getBlock();
        if(block.getRelative(BlockFace.NORTH).getType() == Material.AIR) block.getRelative(BlockFace.NORTH).setType(Material.ICE);
        if(block.getRelative(BlockFace.EAST).getType() == Material.AIR) block.getRelative(BlockFace.EAST).setType(Material.ICE);
        if(block.getRelative(BlockFace.SOUTH).getType() == Material.AIR) block.getRelative(BlockFace.SOUTH).setType(Material.ICE);
        if(block.getRelative(BlockFace.WEST).getType() == Material.AIR) block.getRelative(BlockFace.WEST).setType(Material.ICE);
        if(block.getRelative(BlockFace.UP).getType() == Material.AIR) block.getRelative(BlockFace.UP).setType(Material.ICE);
    }
}
