package net.crankedpvp.crankedenchants.enchantments.legendary;


import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedmasks.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class BossSlayer extends WeaponDamageEventEnchant {

    @ConfigValue
    private double percent = 5;

    public BossSlayer() {
        super("Boss Slayer", EnchantTier.LEGENDARY, 5, EnchantType.WEAPON, "Deal significantly more damage to bosses");
    }


    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if(victim instanceof Player) return;
        CrankedUtils.getInstance().getDamageHandler().increaseDamage(percent * enchantedItemBuilder.getEnchantmentLevel(this), event, "Boss Slayer");
    }
}
