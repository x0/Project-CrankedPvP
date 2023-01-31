package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class DemonicAura extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.006;

    public DemonicAura() {
        super("Demonic Aura", EnchantTier.RARE, false, 5, GearType.ARMOR, "Chance of giving your attacker the", "wither effect.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            PotionEffectUtils.addPotionEffect((Player) attacker, PotionEffectType.WITHER, 1, this.getID() + "wither", 3);
        }
    }
}
