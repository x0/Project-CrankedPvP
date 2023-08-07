package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.events.SlownessEnchantProcEvent;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SlownessEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Frozen extends ArmorIncomingPVPDamageEventEnchant implements SlownessEnchant {

    @ConfigValue
    private double procChance = 0.003;
    @ConfigValue
    private int slownessLength = 5;

    public Frozen() {
        super("Frozen", EnchantTier.ELITE, false, 3, GearType.ARMOR, "Can cause slowness to the attacker", "when attacked.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (Math.random() < procChance * enchantInfo.getLevel()) {

            SlownessEnchantProcEvent slownessEnchantProcEvent = new SlownessEnchantProcEvent(attacker, victim, this, enchantInfo.getLevel());
            Bukkit.getPluginManager().callEvent(slownessEnchantProcEvent);

            if (event.isCancelled()) return;
            attacker.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, this.slownessLength, 0, true));
        }
    }
}
