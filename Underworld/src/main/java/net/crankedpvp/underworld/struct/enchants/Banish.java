package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.BossManager;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Banish extends ArmorOutgoingPVPDamageEventEnchant {

    private final BossManager bossManager;

    @ConfigValue
    private double damageIncreasePercent = 5;

    public Banish() {
        super("Banish", EnchantTier.UNDERWORLD, true, 8, GearType.ARMOR, "Deal more damage to underworld mobs");
        this.bossManager = BossPlugin.getInstance().getBossManager();
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (!this.bossManager.isBoss(victim)) return;

        super.getDamageHandler().increaseDamage(this.damageIncreasePercent * enchantInfo.getLevel(), event, this.getName());
    }
}
