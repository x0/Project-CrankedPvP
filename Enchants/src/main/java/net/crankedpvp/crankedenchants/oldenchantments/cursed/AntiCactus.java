package net.crankedpvp.crankedenchants.oldenchantments.cursed;

import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class AntiCactus extends ArmorIncomingPVPDamageEventEnchant {


    public AntiCactus() {
        super("Anti Cactus", EnchantTier.CURSED, false, 1, GearType.LEGGINGS, "Immune to enemy cactus enchant effect");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {

    }
}