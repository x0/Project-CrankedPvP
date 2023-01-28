package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;

public class Backbone extends Enchantment {

    public Backbone() {
        super("Backbone", EnchantTier.MYTHIC, false, 5, GearType.CHESTPLATE, "Chance of being immune to execute.");
    }
}
