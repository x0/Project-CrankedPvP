package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Execute extends WeaponDamageEventEnchant {

    @ConfigValue
    public int increasedDamage = 25;

    @ConfigValue
    public int increasedDamageWhileSneaking = 15;

    public Execute() {
        super("Execute", EnchantTier.LEGENDARY, 5, GearType.WEAPON, "Chance to deal 2x damage while behind", "your opponent, 4x chance while sneaking", "behind your opponent");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (!(victim instanceof Player)) return;

        if(PlayerUtils.isPlayerBehind(attacker, victim)) {
            super.getDamageHandler().increaseDamage(this.increasedDamage, event, this.getName());

            if (attacker.isSneaking()) {
                super.getDamageHandler().increaseDamage(this.increasedDamageWhileSneaking, event, this.getName() + " Sneaking");
            }
        }
    }
}
