package net.crankedpvp.crankedenchants.enchantments.common;

import com.massivecraft.factions.*;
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

public class Tray extends BlockBreakEventEnchant {

    private final FPlayers fPlayers;
    public final List<Material> trayWhiteListedBlocks;
    private final Board board;

    public Tray() {
        super("Tray", EnchantTier.COMMON, 4, GearType.TOOL, "&fSummons up to a 9x9 explosion around you", "&fthat destroys netherrack and dirt.");
        this.fPlayers = FPlayers.getInstance();
        this.board = Board.getInstance();
        this.trayWhiteListedBlocks = Arrays.asList(Material.NETHERRACK, Material.DIRT);
    }

    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        FPlayer fplayer = fPlayers.getByPlayer(event.getPlayer());
        Block block = event.getBlock();
        Block target;
        Faction locFac;

        int level = enchantedItemBuilder.getEnchantmentLevel(this);

        double borderRadius = block.getWorld().getWorldBorder().getSize() / 2;

        final World world = block.getWorld();
        final int startX = block.getX();
        final int startY = block.getY();
        final int startZ = block.getZ();
        for (int x = -level; x <= level; x++) {
            for (int z = -level; z <= level; z++) {
                if (Math.abs(getAccurateCoord(startX + x)) >= borderRadius || Math.abs(getAccurateCoord(startZ + z)) >= borderRadius) continue;

                target = world.getBlockAt(startX + x, startY, startZ + z);
                locFac = board.getFactionAt(new FLocation(target.getLocation()));

                if (!fplayer.getFaction().equals(locFac) && !locFac.isWilderness()) continue;

                Material type = target.getType();
                if (trayWhiteListedBlocks.contains(type)) {
                    BlockUtil.setAir(world, startX + x, startY, startZ + z, false);
                }
                if (type == Material.WATER || type == Material.STATIONARY_WATER || type == Material.NETHERRACK) {
                    BlockUtil.updatePhysics(world, startX + x, startY, startZ + z);
                }
            }
        }
    }

    // Fix for negative coordinates being floored resulting in wrong coordinates
    private double getAccurateCoord(double coord) {
        if (coord < 0) return coord + 1.0;
        return coord;
    }
}
