package net.crankedpvp.crankedenchants.enchantments.unique;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;

public class DeepWounds extends Enchantment {

    public DeepWounds() {
        super("Deep Wounds", EnchantTier.UNIQUE, false, 3, EnchantType.WEAPON, "Increases the chance of you giving the bleed effect.");
    }
}
