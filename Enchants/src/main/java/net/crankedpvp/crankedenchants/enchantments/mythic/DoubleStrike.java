package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.cooldowns.DoubleDamageCooldown;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class DoubleStrike extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.04;
    @ConfigValue
    private int cooldown = 5;

    public DoubleStrike() {
        super("Double Strike", EnchantTier.MYTHIC, 3, GearType.SWORD, "Has a chance to attack twice in one swing.", "All your enchants can re-proc on", "this second attack, and it occurs", "instantly");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (victim instanceof Player) {
            if(Math.random() < procChance * level) {
                if (CooldownUtils.isCooldownActive(attacker, "doubleDamageCooldown")) return;
                CooldownUtils.registerCooldown(attacker, new DoubleDamageCooldown("doubleDamageCooldown", cooldown));
                Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
                    if(victim.isDead()) return;
                    super.getDamageHandler().damage(victim, event.getFinalDamage(), "Double Strike");
                    attacker.sendMessage(CC.translate("&6&l** DOUBLE STRIKE **"));
                }, 2L);
            }
        }
    }
}
