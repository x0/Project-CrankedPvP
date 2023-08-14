package net.crankedpvp.crankedmasks.listeners;

import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.cooldown.MaskClickCooldown;
import net.crankedpvp.crankedmasks.events.MaskedItemEquipEvent;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.InventoryClickUtils;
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

import java.util.List;

public class MaskListener implements Listener {

    @EventHandler(priority = EventPriority.HIGH)
    public void onJoinWhileWearingMask(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        ItemStack helmet = player.getInventory().getHelmet();

        if (!CrankedMasksAPI.itemHasMaskEquipped(helmet)) return;

        List<Mask> masks = CrankedMasksAPI.getMasksOnItem(helmet);

        if (masks == null) return;

        for(Mask mask : masks) {
            mask.onEquip(player);
        }
    }

    @EventHandler
    public void onQuitWhileWearingMask(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        ItemStack helmet = player.getInventory().getHelmet();

        if (!CrankedMasksAPI.itemHasMaskEquipped(helmet)) return;

        List<Mask> masks = CrankedMasksAPI.getMasksOnItem(helmet);

        if (masks == null) return;

        for(Mask mask : masks) mask.onUnequip(player);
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
        if (!ItemUtils.isHelmet(event.getCurrentItem())) return;
        ItemStack clicked = event.getCurrentItem();
        //if(event.isCancelled()) return;
        if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (event.getClick() != ClickType.RIGHT) return;
        if (!ItemUtils.isAirOrNull(event.getCursor())) return;
        if (CooldownUtils.isCooldownActive((Player) event.getWhoClicked(),"maskClickCooldown")) return;
        CooldownUtils.registerCooldown((Player) event.getWhoClicked(), new MaskClickCooldown("maskClickCooldown", 1));
        if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;
        List<Mask> masks = CrankedMasksAPI.getMasksOnItem(clicked);

        if (masks == null || masks.isEmpty()) return;

        Player player = ((Player) event.getWhoClicked());

        event.setCancelled(true);
        boolean isFounder = CrankedMasksAPI.hasFounderMask(clicked);
        event.setCurrentItem(CrankedMasksAPI.remove(clicked));
        if(isFounder) {
            event.setCursor(CrankedMasksAPI.buildFounderMask());
        } else if(masks.size() == 1) {
            event.setCursor(masks.get(0).getItem());
        } else {
            event.setCursor(masks.get(0).buildMultiMask(masks));
        }

        if (event.getSlotType() == InventoryType.SlotType.ARMOR && event.getRawSlot() == 5)
            for(Mask mask : masks) mask.onUnequip(player);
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

        List<Mask> masks = CrankedMasksAPI.getMasksOnItem(helmet);

        if (masks == null) return;

        for(Mask mask : masks) mask.onAttack(attacker, victim, event);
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

        List<Mask> masks = CrankedMasksAPI.getMasksOnItem(helmet);

        if (masks == null) return;

        for(Mask mask : masks) {
            if (mask == null) continue;
            mask.onAttacked(victim, attacker, event);
        }
    }

    @EventHandler
    public void onMaskEquip(ArmorEquipEvent event) {
        if (ItemUtils.isHelmet(event.getOldArmorPiece())) {
            if (CrankedMasksAPI.itemHasMaskEquipped(event.getOldArmorPiece())) {
                List<Mask> masks = CrankedMasksAPI.getMasksOnItem(event.getOldArmorPiece());
                if (masks != null)
                    for(Mask mask : masks) mask.onUnequip(event.getPlayer());
            }
        }
        if (ItemUtils.isHelmet(event.getNewArmorPiece()) || ItemUtils.isSkull(event.getNewArmorPiece())) {
            if (CrankedMasksAPI.itemHasMaskEquipped(event.getNewArmorPiece())) {
                List<Mask> masks = CrankedMasksAPI.getMasksOnItem(event.getNewArmorPiece());
                if (masks != null) {
                    MaskedItemEquipEvent maskedItemEquipEvent = new MaskedItemEquipEvent(event.getPlayer(), masks, event);
                    Bukkit.getPluginManager().callEvent(maskedItemEquipEvent);
                    if (!maskedItemEquipEvent.isCancelled()) for(Mask mask : masks) mask.onEquip(event.getPlayer());
                }
            }
        }
    }

    @EventHandler
    public void onMaskApply(InventoryClickEvent event) {
        ItemStack cursor = event.getCursor();
        ItemStack clicked = event.getCurrentItem();
        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;

        if (ItemUtils.isAirOrNull(cursor)) return;
        if (!ItemUtils.isHelmet(clicked)) return;
        if (CrankedMasksAPI.itemHasMaskEquipped(clicked)) return;
        if (!CrankedMasksAPI.isMask(cursor)) return;

        List<Mask> masks = CrankedMasksAPI.getMaskFromItem(cursor);

        if (masks == null) return;

        Player player = ((Player) event.getWhoClicked());

        event.setCancelled(true);
        boolean isFounder = CrankedMasksAPI.isFounderMask(cursor);
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
        if(isFounder) {
            event.setCurrentItem(CrankedMasksAPI.applyFounderMask(clicked));
        } else if(masks.size() == 1) {
            event.setCurrentItem(masks.get(0).apply(clicked));
        } else {
            event.setCurrentItem(masks.get(0).applyMulti(clicked, masks));
        }
        player.updateInventory();

        if (event.getSlotType() == InventoryType.SlotType.ARMOR && event.getRawSlot() == 5)
            for(Mask mask : masks) mask.onEquip(player);

    }
}
