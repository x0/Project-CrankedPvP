package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.utils.DetonateUtils;
import org.bukkit.event.block.BlockBreakEvent;

public class Detonate extends BlockBreakEventEnchant {

    public Detonate() {
        super("Detonate", EnchantTier.ULTIMATE, 5, EnchantType.PICKAXE_SHOVEL, "&fMine blocks in a large radius.");
    }


    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        if (event.isCancelled()) return;
        int level = enchantedItemBuilder.getEnchantmentLevel(this);
        DetonateUtils.trenchEffect(event.getBlock(), level, event.getPlayer());
    }
}
