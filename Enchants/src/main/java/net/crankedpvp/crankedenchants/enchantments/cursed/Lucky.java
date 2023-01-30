package net.crankedpvp.crankedenchants.enchantments.cursed;


import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Lucky extends Enchantment {

    public Lucky() {
        super("Lucky", EnchantTier.CURSED, false, 10, GearType.ARMOR, "Gain an increased chance of defensive.", "enchantments from activating for a", "limited time.");
    }
}