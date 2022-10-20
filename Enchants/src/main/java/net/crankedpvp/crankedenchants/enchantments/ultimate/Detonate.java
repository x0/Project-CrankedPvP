package net.crankedpvp.crankedenchants.enchantments.ultimate;

import com.massivecraft.factions.Board;
import com.massivecraft.factions.FLocation;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.Faction;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.BlockUtil;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.Arrays;
import java.util.List;

public class Detonate extends BlockBreakEventEnchant {

    public static List<Material> trenchBlackListedBlocks = Arrays.asList(Material.AIR, Material.BEDROCK, Material.MOB_SPAWNER, Material.WATER,
            Material.LAVA, Material.STATIONARY_WATER,
            Material.STATIONARY_LAVA, Material.SIGN, Material.GLOWSTONE, Material.LADDER, Material.WALL_SIGN, Material.SIGN_POST, Material.SPONGE, Material.CHEST, Material.ENDER_CHEST,
            Material.TRAPPED_CHEST, Material.PISTON_BASE, Material.PISTON_EXTENSION, Material.PISTON_MOVING_PIECE, Material.PISTON_STICKY_BASE, Material.DISPENSER, Material.ENDER_PORTAL_FRAME,
            Material.ENDER_PORTAL, Material.PORTAL, Material.SUGAR_CANE, Material.SUGAR_CANE_BLOCK, Material.JUKEBOX, Material.ENCHANTMENT_TABLE);
    private final Board board = Board.getInstance();
    private final FPlayers fPlayers = FPlayers.getInstance();

    public Detonate() {
        super("Detonate", EnchantTier.ULTIMATE, 5, EnchantType.PICKAXE_SHOVEL, "&fMine blocks in a large radius.");
    }


    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        if (event.isCancelled()) return;
        int level = enchantedItemBuilder.getEnchantmentLevel(this);
        trenchEffect(event.getBlock(), level, event.getPlayer());

    }

    public void trenchEffect(Block block, int r, Player p) {
        int chunkX = block.getChunk().getX();
        int chunkZ = block.getChunk().getZ();
        Block target;

        final double borderRadius = block.getWorld().getWorldBorder().getSize() / 2;
        final Faction playerFac = fPlayers.getByPlayer(p).getFaction();
        final World world = block.getWorld();
        final int startX = block.getX();
        final int startY = block.getY();
        final int startZ = block.getZ();

        Faction facAtChunk;
        boolean chunkSkip = false;

        for (int x = -r; x <= r; x++) {
            for (int z = -r; z <= r; z++) {
                if (chunkX != FLocation.blockToChunk(startX + x) || chunkZ != FLocation.blockToChunk(startZ + z)) {
                    chunkX = FLocation.blockToChunk(startX + x);
                    chunkZ = FLocation.blockToChunk(startZ + z);

                    facAtChunk = board.getFactionAt(new FLocation(world.getName(), chunkX, chunkZ));
                    chunkSkip = !facAtChunk.isWilderness() && !playerFac.equals(facAtChunk);
                }

                if (chunkSkip) continue;

                if (Math.abs(getAccurateCoord(startX + x)) >= borderRadius || Math.abs(getAccurateCoord(startZ + z)) >= borderRadius) continue;

                for (int y = -r; y <= r; y++) {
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
