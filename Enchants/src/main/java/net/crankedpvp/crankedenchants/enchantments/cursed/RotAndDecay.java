package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class RotAndDecay extends ArmorIncomingPVPDamageEventEnchant {

    public RotAndDecay() {
        super("Rot And Decay", EnchantTier.CURSED, false, 10, GearType.LEGGINGS, "Decay the world around you,", "increasingly damage the health and", "durability of enemies standing on the", "decay blocks, dealing massive damage", "on impact.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {

    }
}
