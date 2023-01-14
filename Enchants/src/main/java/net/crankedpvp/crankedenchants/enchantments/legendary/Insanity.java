package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class Insanity extends WeaponDamageEventEnchant {

    @ConfigValue
    private double damageBuffMultiplier = 0.006;

    public Insanity() {
        super("Insanity", EnchantTier.LEGENDARY, 8, GearType.AXE, "Multiplies damage against players who", "are wielding a sword at the time", "they are hit");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (!(victim instanceof Player)) return;
        Player playerVictim = (Player) victim;
        if (playerVictim.getItemInHand() == null) return;
        if (!GearType.SWORD.getItems().contains(playerVictim.getItemInHand().getType())) return;
        double damageBuff = enchantedItemBuilder.getEnchantmentLevel(this) * damageBuffMultiplier;
        event.setDamage(event.getDamage(EntityDamageEvent.DamageModifier.BASE) * (1.0D + damageBuff));
    }
}
