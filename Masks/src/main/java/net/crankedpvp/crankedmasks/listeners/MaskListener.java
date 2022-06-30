package net.crankedpvp.crankedmasks.listeners;

import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.events.MaskedItemEquipEvent;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

public class MaskListener implements Listener {

    @EventHandler(priority = EventPriority.HIGH)
    public void onJoinWhileWearingMask(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        ItemStack helmet = player.getInventory().getHelmet();

        if (!CrankedMasksAPI.itemHasMaskEquipped(helmet)) return;

        Mask mask = CrankedMasksAPI.getMaskOnItem(helmet);

        if (mask == null) return;

        mask.onEquip(player);
    }

    @EventHandler
    public void onQuitWhileWearingMask(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        ItemStack helmet = player.getInventory().getHelmet();

        if (!CrankedMasksAPI.itemHasMaskEquipped(helmet)) return;

        Mask mask = CrankedMasksAPI.getMaskOnItem(helmet);

        if (mask == null) return;

        mask.onUnequip(player);
    }

    @EventHandler
    public void onInteractWithMaskInHand(PlayerInteractEvent event) {
        ItemStack itemStack = event.getItem();

        if (ItemUtils.isAirOrNull(itemStack)) return;
        if (itemStack.getType() != Material.SKULL_ITEM) return;
        if (!CrankedMasksAPI.isMask(itemStack)) return;

        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onRemoveMask(InventoryClickEvent event) {
        ItemStack clicked = event.getCurrentItem();

        if (event.getClick() != ClickType.RIGHT) return;
        if (!CrankedMasksAPI.itemHasMaskEquipped(clicked)) return;
        if (!ItemUtils.isAirOrNull(event.getCursor())) return;

        Mask mask = CrankedMasksAPI.getMaskOnItem(clicked);

        if (mask == null) return;

        Player player = ((Player) event.getWhoClicked());

        event.setCancelled(true);
        event.setCursor(mask.getItem());
        event.setCurrentItem(mask.remove(clicked));

        if (event.getSlotType() == InventoryType.SlotType.ARMOR && event.getRawSlot() == 5)
            mask.onUnequip(player);
    }

    @EventHandler
    public void onAttackWithMask(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;
        if (event.getDamage() <= 0) return;

        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof LivingEntity)) return;

        LivingEntity victim = (LivingEntity) event.getEntity();
        Player attacker = (Player) event.getDamager();
        ItemStack helmet = attacker.getInventory().getHelmet();

        if (!CrankedMasksAPI.itemHasMaskEquipped(helmet)) return;

        Mask mask = CrankedMasksAPI.getMaskOnItem(helmet);

        if (mask == null) return;

        mask.onAttack(attacker, victim, event);
    }

    @EventHandler
    public void onAttackedWithMask(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;
        if (event.getDamage() <= 0) return;

        if (!(event.getDamager() instanceof LivingEntity)) return;
        if (!(event.getEntity() instanceof Player)) return;

        Player victim = (Player) event.getEntity();
        LivingEntity attacker = (LivingEntity) event.getDamager();
        ItemStack helmet = victim.getInventory().getHelmet();

        if (!CrankedMasksAPI.itemHasMaskEquipped(helmet)) return;

        Mask mask = CrankedMasksAPI.getMaskOnItem(helmet);

        if (mask == null) return;

        mask.onAttacked(victim, attacker, event);
    }

    @EventHandler
    public void onMaskEquip(ArmorEquipEvent event) {
        if (ItemUtils.isHelmet(event.getOldArmorPiece())) {
            if (CrankedMasksAPI.itemHasMaskEquipped(event.getOldArmorPiece())) {
                Mask mask = CrankedMasksAPI.getMaskOnItem(event.getOldArmorPiece());
                if (mask != null)
                    mask.onUnequip(event.getPlayer());
            }
        }
        if (ItemUtils.isHelmet(event.getNewArmorPiece())) {
            if (CrankedMasksAPI.itemHasMaskEquipped(event.getNewArmorPiece())) {
                Mask mask = CrankedMasksAPI.getMaskOnItem(event.getNewArmorPiece());
                if (mask != null) {
                    MaskedItemEquipEvent maskedItemEquipEvent = new MaskedItemEquipEvent(event.getPlayer(), mask, event);
                    Bukkit.getPluginManager().callEvent(maskedItemEquipEvent);
                    if (!maskedItemEquipEvent.isCancelled())
                        mask.onEquip(event.getPlayer());
                }
            }
        }
    }

    @EventHandler
    public void onMaskApply(InventoryClickEvent event) {
        ItemStack cursor = event.getCursor();
        ItemStack clicked = event.getCurrentItem();

        if (ItemUtils.isAirOrNull(cursor)) return;
        if (!ItemUtils.isHelmet(clicked)) return;
        if (CrankedMasksAPI.itemHasMaskEquipped(clicked)) return;
        if (!CrankedMasksAPI.isMask(cursor)) return;

        Mask mask = CrankedMasksAPI.getMaskFromItem(cursor);

        if (mask == null) return;

        Player player = ((Player) event.getWhoClicked());

        event.setCancelled(true);
        event.setCursor(null);
        event.setCurrentItem(mask.apply(clicked));
        player.updateInventory();

        if (event.getSlotType() == InventoryType.SlotType.ARMOR && event.getRawSlot() == 5)
            mask.onEquip(player);
    }
}
