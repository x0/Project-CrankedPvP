package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Halloweenify extends WeaponDamageEventEnchant implements Reloadable {

    public Halloweenify() {
        super("Halloweenify", EnchantTier.CURSED, 5, GearType.SWORD, "A chance to equip your opponent", "with a pumpkin, causing them to", "take much more damage.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victimEntity, Player attacker, int enchantLevel) {
        if(victimEntity instanceof Player) {
            Player victim = (Player) victimEntity;
            if(CrankedMasksAPI.hasMaskEquipped(victim, "carver")) return;

        }

    }

    @Override
    public void reloadValues() {

    }
}
