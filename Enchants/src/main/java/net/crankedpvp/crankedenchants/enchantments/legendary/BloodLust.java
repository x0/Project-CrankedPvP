package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;

public class BloodLust extends Enchantment {

    public BloodLust() {
        super("Blood Lust", EnchantTier.LEGENDARY, false, 6, EnchantType.CHESTPLATE, "A chance to heal you whenever an enemy", "player within 7x7 blocks is damaged", "by the Bleed enchantment. ");
    }
}
