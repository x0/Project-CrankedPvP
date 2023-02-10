package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.listeners.HeadlessAbilityManager;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Halloweenify extends WeaponDamageEventEnchant implements Reloadable {

    @ConfigValue
    public double procChance = 0.005;
    @ConfigValue
    public int cooldown = 130;

    private final HeadlessAbilityManager headlessAbilityManager = CrankedEnchants.getInstance().getHeadlessAbilityManager();

    public Halloweenify() {
        super("Halloweenify", EnchantTier.CURSED, 5, GearType.SWORD, "A chance to equip your opponent", "with a pumpkin, causing them to", "take much more damage.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if(victim instanceof Player) {
            if (super.isOnCooldown(attacker)) return;

            Player victimPlayer = (Player) victim;
            if (CrankedMasksAPI.hasMaskEquipped(victimPlayer, "carver")) return;

            if (Math.random() < this.procChance) {
                if (!PVPUtils.canPVP(attacker, victimPlayer)) return;
                this.headlessAbilityManager.activateAbility(attacker, victimPlayer);
                super.registerCooldown(attacker, this.cooldown);
            }
        }

    }

    @Override
    public void reloadValues() {

    }
}
