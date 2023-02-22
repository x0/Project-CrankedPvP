package net.crankedpvp.crankedenchants.tasks;

import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class RotAndDecayTask extends BukkitRunnable {

    private static final int RADIUS = 7;

    private DamageHandler damageHandler;
    private final Player player;

    private final List<Block> blockList;
    private final List<Block> blocksToClear;
    private List<Block> previousBlockList;
    private int countDown;
    private double damage;

    public RotAndDecayTask(DamageHandler damageHandler, Player player, int abilityDurationInSeconds, double damage) {
        this.damageHandler = damageHandler;
        this.player = player;
        this.countDown = abilityDurationInSeconds;
        this.damage = damage;
        this.blockList = new ArrayList<>();
        this.blocksToClear = new ArrayList<>();
        this.previousBlockList = new ArrayList<>();
    }

    @Override
    public void run() {

        this.previousBlockList.clear();
        this.previousBlockList.addAll(this.blockList);

        if (this.countDown <= 0) {
            this.cancel();

            for (Block block : this.blockList) {
                block.getState().update();
                block.getRelative(BlockFace.UP).getState().update();
            }

            this.blockList.clear();
            return;
        }

        this.blockList.clear();
        this.setBlocks();

        this.blocksToClear.addAll(this.previousBlockList);
        this.blocksToClear.removeAll(this.blockList);

        for (Block block : this.blocksToClear) {
            block.getState().update();
            block.getRelative(BlockFace.UP).getState().update();
        }

        this.blocksToClear.clear();

        this.countDown--;
    }

    public void setBlocks() {
        Location loc = this.player.getLocation();

        int cx = loc.getBlockX();
        int cy = loc.getBlockY() - 1;
        int cz = loc.getBlockZ();

        for (int x = cx - RADIUS; x <= cx + RADIUS; x++) {
            for (int z = cz - RADIUS; z <= cz + RADIUS; z++) {
                if ((cx - x) * (cx - x) + (cz - z) * (cz - z) <= RADIUS * RADIUS) {
                    Block block = loc.getWorld().getBlockAt(x, cy, z);
                    if (block.getType() != Material.AIR && block.getType().isSolid()) {
                        this.blockList.add(block);
                    }

                    Block blockAbove = loc.getWorld().getBlockAt(x, cy + 1, z);
                    if (blockAbove.getType() != Material.AIR && blockAbove.getType().isSolid()) {
                        this.blockList.add(blockAbove);
                    }

                    Block blockBellow = loc.getWorld().getBlockAt(x, cy - 1, z);
                    if (blockBellow.getType() != Material.AIR && blockBellow.getType().isSolid()) {
                        this.blockList.add(blockBellow);
                    }
                }
            }
        }

        for (Player nearbyPlayer : PVPUtils.getNearbyPlayers(this.player, 30)) {
            Material material = nearbyPlayer.equals(this.player) ? Material.GLOWSTONE : Material.REDSTONE_BLOCK;
            this.blockList.forEach(block -> {
                nearbyPlayer.sendBlockChange(block.getLocation(), material, (byte) 0);
            });
        }

        for (Player nearbyPlayer : PVPUtils.getNearbyPlayersExceptPlayer(this.player, RADIUS)) {
            if (FactionUtils.cantPvPFaction(this.player, nearbyPlayer)) continue;
            if (!WorldGuardUtils.canPvPInRegion(this.player)) continue;
            if (!WorldGuardUtils.canPvPInRegion(nearbyPlayer)) continue;
            this.damageHandler.damage(nearbyPlayer, this.damage, "Rot And Decay Circle");
        }
    }
}