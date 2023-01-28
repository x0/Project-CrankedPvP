package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;

public class TreasureHunter extends Enchantment {

    public TreasureHunter(String name, EnchantTier tier, boolean stackable, int max, GearType type, String... description) {
        super(name, tier, stackable, max, type, description);
    }
}
