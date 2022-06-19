package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Tank extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double damageNegation = 1.85;

    public Tank() {
        super("Tank", EnchantTier.ULTIMATE, true, 4, EnchantType.ARMOR, "Decreases damage from enemy axes by", "x1.85 per level");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
        if (((Player) attacker).getItemInHand() == null) return;
        if (!EnchantType.AXE.getItems().contains(((Player) attacker).getItemInHand().getType())) return;
        super.getDamageHandler().reduceDamage(damageNegation * enchantInfo.getLevel(), event, this.getName());
    }
}
