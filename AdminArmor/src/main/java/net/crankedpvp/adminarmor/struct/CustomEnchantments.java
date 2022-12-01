package net.crankedpvp.adminarmor.struct;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;

import java.util.Map;

public interface CustomEnchantments {
    Map<Enchantment, Integer> getCustomEnchantments();
    boolean isWhitescrolled();
    int getArmorOrbLevel();
}
