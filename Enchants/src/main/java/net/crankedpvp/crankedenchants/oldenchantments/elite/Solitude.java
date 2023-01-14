package net.crankedpvp.crankedenchants.oldenchantments.elite;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;

public class Solitude extends Enchantment {

    public Solitude() {
        super("Solitude", EnchantTier.ELITE, false, 3, GearType.WEAPON, "Increases chance and length of the Silence enchantment", "procing on enemy players by up to 3X. ");
    }
}
