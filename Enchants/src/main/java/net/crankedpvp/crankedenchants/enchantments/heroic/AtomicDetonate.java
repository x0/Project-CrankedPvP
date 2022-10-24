package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.utils.DetonateUtils;
import org.bukkit.event.block.BlockBreakEvent;

public class AtomicDetonate extends BlockBreakEventEnchant implements HeroicEnchantment {

    public AtomicDetonate() {
        super("Atomic Detonate", EnchantTier.HEROIC, 2, EnchantType.TOOL, "&fMine blocks in a very large radius.");
    }

    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        if (event.isCancelled()) return;
        int level = enchantedItemBuilder.getEnchantmentLevel(this);
        DetonateUtils.trenchEffect(event.getBlock(), 5 + level, event.getPlayer());
    }

    @Override
    public String getBaseEnchantment() {
        return "detonate";
    }
}
