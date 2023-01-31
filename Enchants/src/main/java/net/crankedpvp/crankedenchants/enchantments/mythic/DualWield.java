package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class DualWield extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.04;

    public DualWield() {
        super("Dual Wield", EnchantTier.MYTHIC, 3, GearType.AXE, "Has a chance to proc two damage events.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (Math.random() < this.procChance * enchantLevel) {
            Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
                if (victim == null || victim.isDead()) return;
                super.getDamageHandler().damage(victim, event.getFinalDamage(), this.getName());
            }, 2L);
        }
    }
}
