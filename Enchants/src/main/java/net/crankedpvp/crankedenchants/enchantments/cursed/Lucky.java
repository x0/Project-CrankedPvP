package net.crankedpvp.crankedenchants.enchantments.cursed;


import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;

public class Lucky extends Enchantment {

    public Lucky() {
        super("Lucky", EnchantTier.CURSED, false, 10, GearType.ARMOR, "Gain an increased chance of defensive.", "enchantments from activating for a", "limited time.");
    }
}