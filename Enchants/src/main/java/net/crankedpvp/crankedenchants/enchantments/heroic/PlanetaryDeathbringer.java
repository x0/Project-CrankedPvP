package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.enchantments.legendary.Deathbringer;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.cooldowns.DoubleDamageCooldown;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class PlanetaryDeathbringer  extends ArmorOutgoingPVPDamageEventEnchant implements HeroicEnchantment {


    private Deathbringer baseEnchantment;

    public PlanetaryDeathbringer() {
        super("Planetary Deathbringer", EnchantTier.HEROIC, false, 3, GearType.ARMOR, "Has a chance to deal 2.5x damage", "to your target.");
        Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment());
        if(enchantment instanceof Deathbringer) this.baseEnchantment = (Deathbringer) enchantment;
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (Math.random() < this.baseEnchantment.procChance * (this.baseEnchantment.getMax() + enchantInfo.getLevel())) {
            if (CooldownUtils.isCooldownActive(attacker, "doubleDamageCooldown")) return;
            CooldownUtils.registerCooldown(attacker, new DoubleDamageCooldown("doubleDamageCooldown", this.baseEnchantment.cooldown));
            super.getDamageHandler().increaseDamage(this.baseEnchantment.damageBuff, event, this.getName());
            attacker.sendMessage(CC.translate("&d&l** PLANETARY DEATHBRINGER **"));
        }
    }

    @Override
    public String getBaseEnchantment() {
        return "deathbringer";
    }
}