package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class DynamicImmunity extends ArmorIncomingPVPDamageEventEnchant implements HeroicEnchantment {

    public DynamicImmunity() {
        super("Dynamic Immunity", EnchantTier.HEROIC, false, 3, GearType.ARMOR, "Wearer gains immunity to explosions", "including Creeeper Pet and a achance to", "regain health, Requires Explosive", "Immunity III on item to apply.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {

    }

    @Override
    public String getBaseEnchantment() {
        return "explosiveimmunity";
    }
}
