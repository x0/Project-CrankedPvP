package net.crankedpvp.crankedenchants.oldenchantments.legendary;


import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class BossSlayer extends WeaponDamageEventEnchant {

    private double percent = 20;

    public BossSlayer() {
        super("Boss Slayer", EnchantTier.LEGENDARY, 5, GearType.WEAPON, "Deal significantly more damage to bosses");
    }


    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if(victim instanceof Player) return;
        super.getDamageHandler().increaseDamage(percent * level, event, "Boss Slayer");
    }


}
