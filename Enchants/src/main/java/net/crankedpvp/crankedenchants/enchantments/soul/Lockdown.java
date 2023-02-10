package net.crankedpvp.crankedenchants.enchantments.soul;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.LockdownCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SoulEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedpets.events.PetUseEvent;
import net.crankedpvp.crankedpets.struct.PassivePet;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Lockdown extends WeaponDamageEventEnchant implements SoulEnchant, Listener {

    @ConfigValue
    private double procChance = 0.1;
    @ConfigValue
    private int cooldown = 100;
    @ConfigValue
    private String procMessageAttacker = "&c&l** LOCKDOWN &8[&7Target: {victim}&8] **";
    @ConfigValue
    private String procMessageVictim = "&c&l** LOCKDOWN **";
    @ConfigValue
    private String petsDisabledMessage = "&d&lEnchants&8 ➥ &7You are affected by the &clockdown&7 enchantment, you cannot use pets for &c{time}&7 seconds.";

    public Lockdown() {
        super("Lockdown", EnchantTier.SOUL, 4, GearType.WEAPON, "Chance to block your opponenet's active", "pets for a limited time. Active Soul", "enchantment.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (!(victim instanceof Player)) return;
        if (super.isOnCooldown(attacker)) return;

        if (Math.random() < this.procChance) {
            Player victimPlayer = ((Player) victim);

            LockdownCache lockdownCache = CacheUtils.getLockdownCache(victimPlayer);
            lockdownCache.updateLastProcTime();

            victimPlayer.sendMessage(this.procMessageVictim);
            attacker.sendMessage(this.procMessageAttacker.replace("{victim}", victimPlayer.getName()));

            super.registerCooldown(attacker, this.cooldown);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void petProcListener(PetUseEvent event) {
        if (event.getPet() instanceof PassivePet) return;

        if (!CacheUtils.hasLockdownCache(event.getPlayer())) return;

        LockdownCache lockdownCache = CacheUtils.getLockdownCache(event.getPlayer());

        if (lockdownCache.isActive()) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(this.petsDisabledMessage.replace("{time}", String.valueOf((int) (lockdownCache.getTimeLeft() / 1000))));
        }
    }

    @Override
    public int getSoulCost() {
        return 1;
    }
}
