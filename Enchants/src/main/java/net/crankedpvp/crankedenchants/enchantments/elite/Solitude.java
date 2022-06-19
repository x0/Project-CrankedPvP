package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;

public class Solitude extends Enchantment {

    public Solitude() {
        super("Solitude", EnchantTier.ELITE, false, 3, EnchantType.WEAPON, "Increases chance and length of the Silence enchantment", "procing on enemy players by up to 3X. ");
    }
}
