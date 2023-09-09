package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.utils.DetonateUtils;
import org.bukkit.Material;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.Arrays;
import java.util.List;

public class Detonate extends BlockBreakEventEnchant {

    public static List<Material> trenchBlackListedBlocks = Arrays.asList(Material.AIR, Material.BEDROCK, Material.MOB_SPAWNER, Material.WATER,
            Material.LAVA, Material.STATIONARY_WATER,
            Material.STATIONARY_LAVA, Material.SIGN, Material.GLOWSTONE, Material.LADDER, Material.WALL_SIGN, Material.SIGN_POST, Material.SPONGE, Material.CHEST, Material.ENDER_CHEST,
            Material.TRAPPED_CHEST, Material.PISTON_BASE, Material.PISTON_EXTENSION, Material.PISTON_MOVING_PIECE, Material.PISTON_STICKY_BASE, Material.DISPENSER, Material.ENDER_PORTAL_FRAME,
            Material.ENDER_PORTAL, Material.PORTAL, Material.SUGAR_CANE, Material.SUGAR_CANE_BLOCK, Material.JUKEBOX, Material.ENCHANTMENT_TABLE, Material.COBBLESTONE, Material.OBSIDIAN);

    public Detonate() {
        super("Detonate", EnchantTier.ULTIMATE, 5, GearType.PICKAXE_SHOVEL, "Mine blocks in a large radius.");
    }


    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        if (event.isCancelled()) return;
        int level = enchantedItemBuilder.getEnchantmentLevel(this);
        DetonateUtils.trenchEffect(event.getBlock(), level, event.getPlayer(), trenchBlackListedBlocks);
    }
}
