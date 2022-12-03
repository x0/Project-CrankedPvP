package net.crankedpvp.adminarmor.struct;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;

import java.util.Map;

public interface CustomEnchantments {
    Map<Enchantment, Integer> getCustomEnchantments();
    boolean isWhitescrolled();
    boolean isHolyWhitescrolled();
    int getArmorOrbLevel();
    ArmorSet getArmorSet();
}
