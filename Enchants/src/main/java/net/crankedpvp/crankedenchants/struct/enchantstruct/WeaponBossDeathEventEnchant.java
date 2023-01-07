package net.crankedpvp.crankedenchants.struct.enchantstruct;

import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityDeathEvent;
import net.crankedpvp.crankedenchants.struct.cache.WeaponEnchantCache;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.ItemStack;

import static net.crankedpvp.crankedenchants.CrankedEnchantsAPI.getWeaponEnchantCache;

public abstract class WeaponBossDeathEventEnchant extends Enchantment {

    public WeaponBossDeathEventEnchant(String name, EnchantTier tier, int max, GearType type, String... description) {
        super(name, tier, false, max, type, description);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDeath(BossDeathEvent event) {
        LivingEntity victim = event.getEntity();
        if (victim.getKiller() == null) return;
        Player killer = victim.getKiller();
        if (killer.getItemInHand() == null) return;
        ItemStack itemStack = killer.getItemInHand();

        if (!this.getType().getItems().contains(itemStack.getType())) return;

        int level;

        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(killer);

        if (enchantmentCache.hasEnchants()) {

            if (enchantmentCache.getSwordSlot() != killer.getInventory().getHeldItemSlot()) {
                CrankedEnchantsAPI.cacheWeaponEnchants(killer, new EnchantedItemBuilder(itemStack));
            }

            if (enchantmentCache.shouldRefreshCash()) {
                CrankedEnchantsAPI.cacheWeaponEnchants(killer, new EnchantedItemBuilder(itemStack));
            }

            if (!enchantmentCache.hasEnchantment(this)) {
                return;
            }

            level = enchantmentCache.getEnchantLevel(this);
        } else {
            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

            if (!enchantedItemBuilder.hasEnchantment(this)) return;
            level = enchantedItemBuilder.getEnchantmentLevel(this);

            CrankedEnchantsAPI.cacheWeaponEnchants(killer, enchantedItemBuilder);
        }

        EnchantProcEvent procEvent = new EnchantProcOnEntityDeathEvent(killer, victim, this, level);
        Bukkit.getPluginManager().callEvent(procEvent);

        if (procEvent.isCancelled()) return;
        this.runEntityDeathEvent(event, killer, event.getBoss(), victim, level);
    }

    public abstract void runEntityDeathEvent(BossDeathEvent event, Player killer, Boss boss, LivingEntity victim, int level);
}