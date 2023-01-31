package net.crankedpvp.crankedenchants.enchantments.common;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class FeatherWeight extends WeaponDamageEventEnchant {


    public FeatherWeight() {
        super("Feather Weight", EnchantTier.COMMON,  3, GearType.SWORD, "Has a chance to give a burst of haste");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (attacker.hasPotionEffect(PotionEffectType.FAST_DIGGING)) return;

        if (Math.random() <= level * 0.2) {
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.FAST_DIGGING, level - 1, this.getID(), level * 20);
        }
    }
}
