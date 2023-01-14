package net.crankedpvp.crankedenchants.oldenchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.oldenchantments.ultimate.Dodge;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class EtherealDodge extends ArmorIncomingPVPDamageEventEnchant implements Reloadable, HeroicEnchantment {

    @ConfigValue
    private String message = "&d&l** ETHEREAL DODGED **";


    private Dodge baseEnchantment;

    public EtherealDodge() {
        super("Ethereal Dodge", EnchantTier.HEROIC, false, 1, GearType.ARMOR, "Has a chance to dodge physical", "attacks, increased chance when sneaking.");
        Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment());
        if(enchantment instanceof Dodge) this.baseEnchantment = (Dodge) enchantment;
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (this.isOnCooldown(victim)) return;

        double chance = victim.isSneaking() ? this.baseEnchantment.procChanceWhenSneaking * (baseEnchantment.getMax() + 1) : this.baseEnchantment.procChance * (baseEnchantment.getMax() + 1);

        if (Math.random() < chance) {
            super.getDamageHandler().cancelDamage(event, this.getName());
            super.sendMessage(victim, this.message);
            victim.getWorld().playSound(victim.getLocation(), Sound.BAT_TAKEOFF, 1.0f, 0.75f);
            this.baseEnchantment.particle.setLocation(victim.getLocation()).display(PVPUtils.getNearbyPlayersExceptPlayer(victim, 30));
            super.registerCooldown(victim, this.baseEnchantment.cooldown);
        }
    }

    @Override
    public String getBaseEnchantment() {
        return "dodge";
    }

    @Override
    public void reloadValues() {

    }
}
