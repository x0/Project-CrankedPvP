package net.crankedpvp.crankedenchants.tasks;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Bukkit;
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

    private final Player player;

    private final List<Block> blockList;
    private final List<Block> blocksToClear;
    private List<Block> previousBlockList;
    private int countDown;

    public RotAndDecayTask(Player player, int abilityDurationInSeconds) {
        this.player = player;
        this.countDown = abilityDurationInSeconds * 2;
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
                    if (!block.getType().isSolid() || block.getType() == Material.AIR) {
                        continue;
                    }
                    this.blockList.add(block);
                }
            }
        }

        for (Player nearbyPlayer : PVPUtils.getNearbyPlayers(this.player, 30)) {
            Material material = nearbyPlayer.equals(this.player) ? Material.GLOWSTONE : Material.NETHERRACK;
            this.blockList.forEach(block -> {
                nearbyPlayer.sendBlockChange(block.getLocation(), material, (byte) 0);
            });
        }
    }
}