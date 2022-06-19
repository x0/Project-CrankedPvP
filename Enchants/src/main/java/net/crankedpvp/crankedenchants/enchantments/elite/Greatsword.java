package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Greatsword extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.4;
    @ConfigValue
    private double damageBuff = 20;

    public Greatsword() {
        super("Greatsword", EnchantTier.ELITE, 5, EnchantType.SWORD, "Multiplies damage against players who are wielding a BOW", "at the time they are hit. ");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (!(victim instanceof Player)) return;
        Player playerVictim = ((Player) victim);
        if (playerVictim.getItemInHand() == null) return;
        if (playerVictim.getItemInHand().getType() != Material.BOW) return;

        if (Math.random() < procChance) {
            super.getDamageHandler().increaseDamage(damageBuff, event, this.getName());
        }
    }
}
