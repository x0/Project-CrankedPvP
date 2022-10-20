package net.crankedpvp.crankedenchants.enchantments.legendary;

import com.massivecraft.factions.*;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.BlockUtil;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

public class Tray extends BlockBreakEventEnchant {
    private final Board board = Board.getInstance();
    private final FPlayers fPlayers = FPlayers.getInstance();

    public Tray() {
        super("Tray", EnchantTier.LEGENDARY, 1, EnchantType.PICKAXE, "&fMine netherrack blocks in a large radius.");
    }

    public static List<Material> trayWhiteListedBlocks = Arrays.asList(Material.NETHERRACK);

    @ConfigValue
    private int radius = 6;

    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
            if (event.isCancelled()) return;
            trayEffect(event.getBlock(), radius, event.getPlayer());

        }

    public void trayEffect(Block block, int r, Player p) {
        FPlayer fplayer = fPlayers.getByPlayer(p);
        Block target;
        Faction locFac;

        double borderRadius = block.getWorld().getWorldBorder().getSize() / 2;

        final World world = block.getWorld();
        final int startX = block.getX();
        final int startY = block.getY();
        final int startZ = block.getZ();
        for (int x = -r; x <= r; x++) {
            for (int z = -r; z <= r; z++) {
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

    private double getAccurateCoord(double coord) {
        if (coord < 0) return coord + 1.0;
        return coord;
    }


}
