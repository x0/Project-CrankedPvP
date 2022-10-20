package net.crankedpvp.crankedenchants.enchantments.unique;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class FeatherWeight extends WeaponDamageEventEnchant {


    public FeatherWeight() {
        super("Feather Weight", EnchantTier.UNIQUE,  3, EnchantType.SWORD, "&fHas a chance to give a burst of haste");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (attacker.hasPotionEffect(PotionEffectType.FAST_DIGGING)) return;

        if (Math.random() <= enchantedItemBuilder.getEnchantmentLevel(this) * 0.2) {
            int level = enchantedItemBuilder.getEnchantmentLevel(this);
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.SPEED, level - 1, "featherweight", level* 20);
            //attacker.addPotionEffect(new PotionEffect(PotionEffectType.FAST_DIGGING, level* 20, level - 1), true);
        }
    }
}
