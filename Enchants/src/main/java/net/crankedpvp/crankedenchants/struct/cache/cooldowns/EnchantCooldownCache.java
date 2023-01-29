package net.crankedpvp.crankedenchants.struct.cache.cooldowns;

import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class EnchantCooldownCache extends CurrentCooldown {

    public EnchantCooldownCache(Enchantment enchantment, long duration) {
        super("enchant_cooldown_" + enchantment.getID(), duration);
    }

    public EnchantCooldownCache(String enchantmentID, long duration) {
        super("enchant_cooldown_" + enchantmentID, duration);
    }

}
