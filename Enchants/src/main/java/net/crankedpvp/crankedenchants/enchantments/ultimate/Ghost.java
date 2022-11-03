package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;

public class Ghost extends Enchantment {

    public Ghost() {
        super("Ghost", EnchantTier.ULTIMATE, false, 1, GearType.ARMOR, "&fInvisible to /near lookups");
    }
}
