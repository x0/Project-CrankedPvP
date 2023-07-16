package net.crankedpvp.crankedarmor.cooldowns;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class ArmorSetCooldownCache extends CurrentCooldown {

    public ArmorSetCooldownCache(ArmorSet armorSet, int duration) {
        super("armor_cooldown_" + armorSet.getID(), duration);
    }

    public ArmorSetCooldownCache(String armorID, int duration) {
        super("armor_cooldown_" + armorID, duration);
    }

}
