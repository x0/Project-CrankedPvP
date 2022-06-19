package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.struct.enchantstruct.BlockBreakEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Haste extends BlockBreakEventEnchant {

    public Haste() {
        super("Haste", EnchantTier.ELITE, 3, EnchantType.PICKAXE, "allows you to swing your tools faster.");
    }

    @Override
    public void runBlockBreakEvent(BlockBreakEvent event, EnchantedItemBuilder enchantedItemBuilder) {
        event.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.FAST_DIGGING, 100, enchantedItemBuilder.getEnchantmentLevel(this) - 1, true));
    }
}
