package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.enchantments.elite.Execute;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class PermanentExecute extends WeaponDamageEventEnchant implements HeroicEnchantment {

    @ConfigValue
    private double damageBuffPerLevel = 3;

    private Execute baseEnchantment;

    public PermanentExecute() {
        super("Permanent Execute", EnchantTier.HEROIC, 3, GearType.SWORD, "Constant damage buff, regardless of", "your opponents current health");
        Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment());
        if(enchantment instanceof Execute) this.baseEnchantment = (Execute) enchantment;
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (!(victim instanceof Player)) return;
        if (Math.random() < this.baseEnchantment.procChance * (7+(level*2))) {
            Player victimPlayer = (Player) victim;
            super.getDamageHandler().increaseDamage(this.baseEnchantment.damageBuff + (this.damageBuffPerLevel * level), event, this.getName());
            victimPlayer.getWorld().playEffect(victimPlayer.getEyeLocation(), Effect.STEP_SOUND, Material.REDSTONE_WIRE);
            this.baseEnchantment.particle.setLocation(victimPlayer.getLocation()).display(PVPUtils.getNearbyPlayersExceptPlayer(victimPlayer, 20));
        }
    }



    @Override
    public String getBaseEnchantment() {
        return "execute";
    }




}
