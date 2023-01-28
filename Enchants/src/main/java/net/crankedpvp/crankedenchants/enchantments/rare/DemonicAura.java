package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class DemonicAura extends ArmorIncomingPVPDamageEventEnchant {

    public DemonicAura() {
        super("Demonic Aura", EnchantTier.RARE, false, 5, GearType.ARMOR, "Chance of giving your attacker the", "wither effect.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {

    }
}
