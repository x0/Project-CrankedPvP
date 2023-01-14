package net.crankedpvp.crankedenchants.enchantments.legendary;

import com.massivecraft.factions.Board;
import com.massivecraft.factions.FLocation;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.Faction;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.BlockUtil;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.Arrays;
import java.util.List;

public class Detonate extends BlockBreakEventEnchant {

    private final FPlayers fPlayers;
    private final List<Material> trenchBlackListedBlocks;
    private final Board board;

    public Detonate() {
        super("Detonate", EnchantTier.LEGENDARY, 4, GearType.TOOL, "&fSummons up to a 9x9x9 explosion around you", "&fthat destroys any blocks.");
        this.fPlayers = FPlayers.getInstance();
        this.board = Board.getInstance();
        this.trenchBlackListedBlocks = Arrays.asList(Material.AIR, Material.BEDROCK, Material.MOB_SPAWNER, Material.WATER,
                Material.LAVA, Material.STATIONARY_WATER,
                Material.STATIONARY_LAVA, Material.SIGN, Material.GLOWSTONE, Material.LADDER, Material.WALL_SIGN, Material.SIGN_POST, Material.SPONGE, Material.CHEST, Material.ENDER_CHEST,
                Material.TRAPPED_CHEST, Material.PISTON_BASE, Material.PISTON_EXTENSION, Material.PISTON_MOVING_PIECE, Material.PISTON_STICKY_BASE, Material.DISPENSER, Material.ENDER_PORTAL_FRAME,
                Material.ENDER_PORTAL, Material.PORTAL, Material.SUGAR_CANE, Material.SUGAR_CANE_BLOCK, Material.JUKEBOX, Material.ENCHANTMENT_TABLE);
    }

    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        int chunkX = event.getBlock().getChunk().getX();
        int chunkZ = event.getBlock().getChunk().getZ();
        Block target;

        int level = enchantedItemBuilder.getEnchantmentLevel(this);

        final double borderRadius = event.getBlock().getWorld().getWorldBorder().getSize() / 2;
        final Faction playerFac = fPlayers.getByPlayer(event.getPlayer()).getFaction();
        final World world = event.getBlock().getWorld();
        final int startX = event.getBlock().getX();
        final int startY = event.getBlock().getY();
        final int startZ = event.getBlock().getZ();

        Faction facAtChunk;
        boolean chunkSkip = false;

        for (int x = -level; x <= level; x++) {
            for (int z = -level; z <= level; z++) {
                if (chunkX != FLocation.blockToChunk(startX + x) || chunkZ != FLocation.blockToChunk(startZ + z)) {
                    chunkX = FLocation.blockToChunk(startX + x);
                    chunkZ = FLocation.blockToChunk(startZ + z);

                    facAtChunk = board.getFactionAt(new FLocation(world.getName(), chunkX, chunkZ));
                    chunkSkip = !facAtChunk.isWilderness() && !playerFac.equals(facAtChunk);
                }

                if (chunkSkip) continue;

                if (Math.abs(getAccurateCoord(startX + x)) >= borderRadius || Math.abs(getAccurateCoord(startZ + z)) >= borderRadius) continue;

                for (int y = -level; y <= level; y++) {
                    if (startY + y < 0 || startY + y > 256) continue;
                    target = world.getBlockAt(startX + x,startY + y, startZ + z);

                    Material type = target.getType();
                    if (!trenchBlackListedBlocks.contains(type)) {
                        BlockUtil.setAir(world, startX + x, startY + y, startZ + z, false);
                    }
                    if (type == Material.WATER || type == Material.STATIONARY_WATER) {
                        BlockUtil.updatePhysics(world, startX + x, startY + y, startZ + z);
                    }
                }
            }
        }
    }

    private double getAccurateCoord(double coord) {
        if (coord < 0) return coord + 1.0;
        return coord;
    }
}