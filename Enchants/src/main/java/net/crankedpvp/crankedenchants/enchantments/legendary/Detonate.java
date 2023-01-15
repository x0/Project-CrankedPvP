package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.utils.DetonateUtils;
import org.bukkit.event.block.BlockBreakEvent;

public class Detonate extends BlockBreakEventEnchant {

    public Detonate() {
        super("Detonate", EnchantTier.LEGENDARY, 4, GearType.TOOL, "&fSummons up to a 9x9x9 explosion around you", "&fthat destroys any blocks.");
    }

    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        if (event.isCancelled()) return;
        int level = enchantedItemBuilder.getEnchantmentLevel(this);
        DetonateUtils.trenchEffect(event.getBlock(), level, event.getPlayer());
    }
}