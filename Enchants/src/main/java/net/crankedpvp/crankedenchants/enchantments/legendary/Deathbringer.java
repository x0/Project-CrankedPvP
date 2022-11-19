package net.crankedpvp.crankedenchants.enchantments.legendary;

import com.massivecraft.factions.util.CC;
import net.crankedpvp.crankedenchants.cooldowns.DoubleDamageCooldown;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Deathbringer extends ArmorOutgoingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.03;
    @ConfigValue
    private double damageBuff = 25;
    @ConfigValue
    private int cooldown = 5;

    public Deathbringer() {
        super("Deathbringer", EnchantTier.LEGENDARY, false, 3, GearType.ARMOR, "Has a chance to deal double damage", "to your target.");
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (Math.random() < procChance * enchantInfo.getLevel()) {
            if (CooldownUtils.isCooldownActive(attacker, "doubleDamageCooldown")) return;
            CooldownUtils.registerCooldown(attacker, new DoubleDamageCooldown("doubleDamageCooldown", cooldown));
            super.getDamageHandler().increaseDamage(damageBuff, event, this.getName());
            attacker.sendMessage(CC.translate("&6&l** DEATHBRINGER **"));
        }
    }
}
