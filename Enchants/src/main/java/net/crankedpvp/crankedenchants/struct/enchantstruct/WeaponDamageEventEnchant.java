package net.crankedpvp.crankedenchants.struct.enchantstruct;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Map;
import java.util.UUID;

public abstract class WeaponDamageEventEnchant extends Enchantment {


    public WeaponDamageEventEnchant(String name, EnchantTier tier, int max, GearType type, String... description) {
        super(name, tier, false, max, type, description);
    }

    @EventHandler
    public void damageEvent(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;
        if (event.getDamage() <= 0) return;
        if (!(event.getEntity() instanceof LivingEntity) || !(event.getDamager() instanceof Player)) return;

        Player attacker = (Player) event.getDamager();
        ItemStack itemStack = attacker.getItemInHand();

        if (!ItemUtils.isWeapon(itemStack)) return;

        LivingEntity victim = (LivingEntity) event.getEntity();

        if (!(victim instanceof Player)) {
            //check in cache
        }

        if (!PVPUtils.canPVP(attacker, victim)) return;

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

        if (!enchantedItemBuilder.hasEnchantment(this)) return;

        EnchantProcEvent procEvent = new EnchantProcOnEntityEvent(attacker, victim, this, enchantedItemBuilder.getEnchantmentLevel(this));
        Bukkit.getPluginManager().callEvent(procEvent);

        if (procEvent.isCancelled()) return;

        if (this.getTier() == EnchantTier.SOUL && !CrankedEnchants.getInstance().getSoulManager().isInSoulMode(attacker)) return;

        this.runEntityDamageByEntityEvent(event, victim, attacker, enchantedItemBuilder);
    }

    public abstract void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder);
}
