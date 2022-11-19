package net.crankedpvp.crankedenchants.enchantments.heroic;

import com.massivecraft.factions.util.CC;
import net.crankedpvp.crankedenchants.cooldowns.DoubleDamageCooldown;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class PlanetaryDeathbringer  extends ArmorOutgoingPVPDamageEventEnchant implements HeroicEnchantment {

    @ConfigValue
    private double procChance = 0.03;
    @ConfigValue
    private double damageBuff = 30;
    @ConfigValue
    private int cooldown = 4;

    private Enchantment baseEnchantment;

    public PlanetaryDeathbringer() {
        super("Planetary Deathbringer", EnchantTier.HEROIC, false, 3, GearType.ARMOR, "Has a chance to deal 2.5 damage", "to your target.");
        this.baseEnchantment = EnchantRegister.getInstance().getEnchantmentFromID(this.getBaseEnchantment());
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (Math.random() < procChance * (this.baseEnchantment.getMax() + enchantInfo.getLevel())) {
            if (CooldownUtils.isCooldownActive(attacker, "doubleDamageCooldown")) return;
            CooldownUtils.registerCooldown(attacker, new DoubleDamageCooldown("doubleDamageCooldown", cooldown));
            super.getDamageHandler().increaseDamage(damageBuff, event, this.getName());
            attacker.sendMessage(CC.translate("&6&l** PLANETARY DEATHBRINGER **"));
        }
    }

    @Override
    public String getBaseEnchantment() {
        return "deathbringer";
    }
}