package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.enchantments.legendary.Enlighted;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class DivineEnlighted extends ArmorIncomingPVPDamageEventEnchant implements HeroicEnchantment {

    private Enlighted baseEnchantment;

    public DivineEnlighted() {
        super("Divine Enlighted", EnchantTier.HEROIC, true, 3, GearType.ARMOR, "Has a chance to heal you", "while taking damage");
        Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment());
        if(enchantment instanceof Enlighted) this.baseEnchantment = (Enlighted) enchantment;

    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.baseEnchantment.procChance * (baseEnchantment.getMax() + enchantInfo.getLevel())) {
            super.getDamageHandler().healEntity(victim, enchantInfo.getAmount() * (1 + ((double) enchantInfo.getLevel() /10)), this.getName());
            super.registerCooldown(victim, this.baseEnchantment.cooldown);
        }
    }

    @Override
    public String getBaseEnchantment() {
        return "enlighted";
    }
}