package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class Valor extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double damageNegationMultiplier = 0.005;

    public Valor() {
        super("Valor", EnchantTier.MYTHIC, false, 5, GearType.ARMOR, "Reduces incoming damage while wilding", "a sword up to 22.5%");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (victim.getItemInHand() == null) return;
        if (!GearType.SWORD.getItems().contains(victim.getItemInHand().getType())) return;
        double damageNegation = enchantInfo.getLevel() * damageNegationMultiplier;
        event.setDamage(event.getDamage(EntityDamageEvent.DamageModifier.BASE) * (1.0D - damageNegation));
    }
}
