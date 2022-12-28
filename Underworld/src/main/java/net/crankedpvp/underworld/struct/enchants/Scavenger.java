package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;

public class Scavenger extends Enchantment {

    public Scavenger() {
        super("Scavenger", EnchantTier.UNDERWORLD, false, 3, GearType.CHESTPLATE, "Has a chance to get more loot from underworld chests");
    }
}
