package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.tasks.AngelicTask;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.scheduler.BukkitTask;

public class Angelic extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.004;
    @ConfigValue
    private int cooldown = 25;

    public Angelic() {
        super("Angelic", EnchantTier.ULTIMATE, true, 5, EnchantType.ARMOR, "Heals health over time whenever", "damaged by an enemy.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < procChance * enchantInfo.getLevel()) {
            BukkitTask task = new AngelicTask(victim).runTaskTimer(CrankedEnchants.getInstance(), 20L, 20L);
            Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), task::cancel, 100L);
            super.registerCooldown(victim, cooldown);
        }
    }
}
