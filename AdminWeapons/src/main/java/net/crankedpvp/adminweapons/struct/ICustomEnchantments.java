package net.crankedpvp.adminweapons.struct;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import java.util.Map;

public interface ICustomEnchantments {
    Map<Enchantment, Integer> getCustomEnchantments();
}
