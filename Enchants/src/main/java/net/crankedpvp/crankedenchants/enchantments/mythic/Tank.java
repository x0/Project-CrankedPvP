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

public class Tank extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double damageNegationMultiplier = 0.00185;

    public Tank() {
        super("Tank", EnchantTier.MYTHIC, true, 4, GearType.ARMOR, "Decreases damage from enemy axes by", "x1.85 per level");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
        if (((Player) attacker).getItemInHand() == null) return;
        if (!GearType.AXE.getItems().contains(((Player) attacker).getItemInHand().getType())) return;
        double damageNegation = enchantInfo.getLevel() * damageNegationMultiplier;
        event.setDamage(event.getDamage(EntityDamageEvent.DamageModifier.BASE) * (1.0 - damageNegation));
    }
}
