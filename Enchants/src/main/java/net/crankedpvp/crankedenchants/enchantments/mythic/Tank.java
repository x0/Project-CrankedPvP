package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Tank extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double damageNegation = 1.85;

    public Tank() {
        super("Tank", EnchantTier.MYTHIC, true, 4, GearType.ARMOR, "Decreases damage from enemy axes by", "x1.85 per level");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
        if (((Player) attacker).getItemInHand() == null) return;
        if (!ItemUtils.isAxe(((Player) attacker).getItemInHand())) return;
        if (((Player) attacker).getItemInHand().getType().name().endsWith("_HOE")) return;
        super.getDamageHandler().reduceDamage(this.damageNegation * enchantInfo.getLevel(), event, this.getName());
    }
}
