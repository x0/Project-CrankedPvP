package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Block extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.045;
    @ConfigValue
    private int cooldown = 10;
    @ConfigValue
    private int damageDecrease = 20;

    public Block() {
        super("Block", EnchantTier.ULTIMATE, 3, EnchantType.SWORD, "A chance to increase damage and redirect an attack.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (!(victim instanceof Player)) return;
        if (super.isOnCooldown(attacker)) return;

        if (Math.random() < this.procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {
            Player victimPlayer = ((Player) victim);
            super.getDamageHandler().reduceDamage(this.damageDecrease, event, this.getName());
            super.registerCooldown(attacker, this.cooldown);
            if (Math.random() < this.procChance * enchantedItemBuilder.getEnchantmentLevel(this) && victimPlayer.isBlocking()) {
                victimPlayer.playSound(victimPlayer.getLocation(), Sound.ITEM_BREAK, 0.7f, 0.2f);
            }
        }
    }
}
