package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class SpinfulTrickshot extends WeaponDamageEventEnchant implements HeroicEnchantment {

    @ConfigValue
    private double procChance = 0.03;

    public SpinfulTrickshot() {
        super("Spinful Trickshot", EnchantTier.HEROIC, 5, GearType.SWORD, "Chance to deal a delayed hit and spin", "your opponent around, Requires", "Trickshot V enchant on item to apply.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        //TODO: make the player spin

        if (Math.random() < this.procChance * enchantLevel) {
            Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
                if (victim == null || victim.isDead()) return;
                super.getDamageHandler().damage(attacker, event.getFinalDamage(), this.getName());
            }, 20L);
        }
    }

    @Override
    public String getBaseEnchantment() {
        return "trickshot";
    }
}
