package net.crankedpvp.crankedenchants.struct.enchantstruct;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public abstract class ArmorOutgoingPVPDamageEventEnchant extends Enchantment {

    public ArmorOutgoingPVPDamageEventEnchant(String name, EnchantTier tier, boolean stackable, int max, GearType type, String... description) {
        super(name, tier, stackable, max, type, description);
    }

    @EventHandler
    public void outgoingDamage(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;
        if (event.getDamage() <= 0) return;

        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof LivingEntity)) return;

        LivingEntity victim = (LivingEntity) event.getEntity();
        Player attacker = (Player) event.getDamager();

        if (victim instanceof Player) {
            if (!PVPUtils.canPVP(attacker, victim)) return;
        }

        if (!CrankedEnchantsAPI.hasEnchantment(attacker, this)) return;

        EnchantInfo info = CrankedEnchantsAPI.getEnchantmentInfo(attacker, this);

        EnchantProcEvent procEvent = new EnchantProcOnEntityEvent(attacker, victim, this, info.getLevel());
        Bukkit.getPluginManager().callEvent(procEvent);

        if(procEvent.isCancelled()) return;

        this.runOutgoingDamageEvent(event, attacker, victim, info);
    }

    public abstract void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo);
}
