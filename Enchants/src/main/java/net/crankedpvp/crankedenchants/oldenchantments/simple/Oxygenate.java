package net.crankedpvp.crankedenchants.oldenchantments.simple;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.event.block.BlockBreakEvent;

public class Oxygenate extends BlockBreakEventEnchant {

    public Oxygenate() {
        super("Oxygenate", EnchantTier.SIMPLE, 1, GearType.TOOL, "Refills oxygen levels when breaking blocks under water.");
    }

    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        event.getPlayer().setRemainingAir(event.getPlayer().getMaximumAir());
    }
}
