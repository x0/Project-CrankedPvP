package net.crankedpvp.crankedenchants.enchantments.common;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;

public class Ghost extends Enchantment {

    public Ghost() {
        super("Ghost", EnchantTier.COMMON, false, 1, GearType.ARMOR, "&fInvisible to /near lookups");
    }

    //TODO: effect needs to be done
}
