package net.crankedpvp.crankedenchants.struct.enchantstruct;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.cache.WeaponEnchantCache;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import static net.crankedpvp.crankedenchants.CrankedEnchantsAPI.getWeaponEnchantCache;

public abstract class WeaponIncomingDamageEventEnchant extends Enchantment {

    public WeaponIncomingDamageEventEnchant(String name, EnchantTier tier, int max, GearType type, String... description) {
        super(name, tier, false, max, type, description);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void damageEvent(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;
        if (event.getDamage() <= 0) return;
        if (!(event.getEntity() instanceof Player) || !(event.getDamager() instanceof LivingEntity)) return;

        Player victim = (Player) event.getEntity();
        LivingEntity attacker = (LivingEntity) event.getDamager();

        if (attacker instanceof Player) {
            if (!PVPUtils.canPVP(victim, attacker)) return;
        }

        ItemStack itemStack = victim.getItemInHand();

        if (itemStack == null) return;
        if (!this.getType().getItems().contains(itemStack.getType())) return;

        int level;

        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(victim);

        if (enchantmentCache.hasEnchants()) {

            if (enchantmentCache.getSwordSlot() != victim.getInventory().getHeldItemSlot()) {
                CrankedEnchantsAPI.cacheWeaponEnchants(victim, new EnchantedItemBuilder(itemStack));
            }

            if (enchantmentCache.shouldRefreshCash()) {
                CrankedEnchantsAPI.cacheWeaponEnchants(victim, new EnchantedItemBuilder(itemStack));
            }

            if (!enchantmentCache.hasEnchantment(this)) {
                return;
            }

            level = enchantmentCache.getEnchantLevel(this);
        } else {
            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

            if (!enchantedItemBuilder.hasEnchantment(this)) return;
            level = enchantedItemBuilder.getEnchantmentLevel(this);

            CrankedEnchantsAPI.cacheWeaponEnchants(victim, enchantedItemBuilder);
        }

        EnchantProcEvent procEvent = new EnchantProcOnEntityEvent(attacker, victim, this, level);
        Bukkit.getPluginManager().callEvent(procEvent);

        if(procEvent.isCancelled()) return;

        if (this.getTier() == EnchantTier.SOUL && !CrankedEnchants.getInstance().getSoulManager().isInSoulMode(victim)) return;

        this.runEntityDamageByEntityEvent(event, victim, attacker, level);
    }

    public abstract void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, int level);
}
