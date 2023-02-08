package net.crankedpvp.crankedenchants.struct.enchantstruct;

import net.crankedpvp.crankedenchants.CrankedEnchants;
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
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public abstract class ArmorIncomingPVPDamageEventEnchant extends Enchantment {

    public ArmorIncomingPVPDamageEventEnchant(String name, EnchantTier tier, boolean stackable, int max, GearType type, String... description) {
        super(name, tier, stackable, max, type, description);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void incomingDamage(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;
        if (event.getDamage() == 0) return;

        if (!(event.getEntity() instanceof Player)) return;
        if (!(event.getDamager() instanceof LivingEntity)) return;

        Player victim = (Player) event.getEntity();
        LivingEntity attacker = (LivingEntity) event.getDamager();

        if (attacker instanceof Player) {
            if (!PVPUtils.canPVP(victim, attacker)) return;
        }

        if (!CrankedEnchantsAPI.hasEnchantment(victim, this)) return;

        EnchantInfo info = CrankedEnchantsAPI.getEnchantmentInfo(victim, this);

        EnchantProcEvent procEvent = new EnchantProcOnEntityEvent(attacker, victim, this, info.getLevel());
        Bukkit.getPluginManager().callEvent(procEvent);

        if(procEvent.isCancelled()) return;

        if (this.getTier() == EnchantTier.SOUL && !CrankedEnchants.getInstance().getSoulManager().isInSoulMode(victim)) return;

        this.runIncomingDamageEvent(event, victim, attacker, info);
    }

    public abstract void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo);
}
