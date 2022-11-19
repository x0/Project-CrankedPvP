package net.crankedpvp.crankedenchants.listeners;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEquipEvent;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorEquipEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

public class EnchantmentListener implements Listener {

    @EventHandler(priority = EventPriority.LOW)
    public void onPlayerJoin(PlayerJoinEvent event) {
        CrankedEnchantsAPI.reprocEnchants(event.getPlayer());
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        CrankedEnchantsAPI.clearEnchantsFromCache(event.getPlayer());
    }

    @EventHandler
    public void onPlayerLeave(PlayerKickEvent event) {
        CrankedEnchantsAPI.clearEnchantsFromCache(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.LOW)
    public void armorEquipEvent(ArmorEquipEvent event) {
        ItemStack itemStack = event.getNewArmorPiece();

        if (!ItemUtils.isEnchantable(itemStack)) return;

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

        enchantedItemBuilder.getEnchantments().forEach(((enchantment, level) -> {
            if (enchantment instanceof ArmorEquipEventEnchant) {
                EnchantProcEvent procEvent = new EnchantProcOnEquipEvent(event.getPlayer(), enchantment, level);
                Bukkit.getPluginManager().callEvent(procEvent);
                if(procEvent.isCancelled()) return;
                ((ArmorEquipEventEnchant) enchantment).runArmorEquipEvent(event.getPlayer(), level);
            }
            CrankedEnchantsAPI.addEnchantmentToPlayer(event.getPlayer(), enchantment, level);
        }));

        for (Enchantment enchantment : CrankedEnchantsAPI.getEnchantments(event.getPlayer())) {
            if (enchantment.getTier() == EnchantTier.HEROIC && !enchantment.isStackable()) {
                Enchantment baseEnchantment = EnchantRegister.getInstance().getEnchantmentFromID(((HeroicEnchantment) enchantment).getBaseEnchantment());
                CrankedEnchantsAPI.removeEnchantmentFromPlayer(event.getPlayer(), baseEnchantment);
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void armorUnEquipEvent(ArmorEquipEvent event) {
        ItemStack itemStack = event.getOldArmorPiece();

        if (!ItemUtils.isEnchantable(itemStack)) return;

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

        enchantedItemBuilder.getEnchantments().forEach(((enchantment, level) -> {
            if(enchantment instanceof ArmorEquipEventEnchant)
                ((ArmorEquipEventEnchant)enchantment).runArmorUnEquipEvent(event.getPlayer(), level);
            CrankedEnchantsAPI.removeEnchantmentFromPlayer(event.getPlayer(), enchantment, level);
        }));
    }
}
