package net.crankedpvp.crankedmasks.listeners;

import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.events.MaskedItemEquipEvent;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class MaskListener implements Listener {

    @EventHandler
    public void onRemoveMask(InventoryClickEvent event) {
        ItemStack clicked = event.getCurrentItem();

        if (event.getClick() != ClickType.RIGHT) return;

        if(!CrankedMasksAPI.itemHasMaskEquipped(clicked)) return;

        event.setCancelled(true);

        if(!ItemUtils.isAirOrNull(event.getCursor())) return;

        Mask mask = CrankedMasksAPI.getMaskOnItem(clicked);

        if(mask == null) return;

        event.setCursor(mask.getItem());
        event.setCurrentItem(mask.remove(clicked));

    }

    @EventHandler
    public void onMaskEquip(ArmorEquipEvent event) {
        if(ItemUtils.isHelmet(event.getOldArmorPiece())) {
            if(CrankedMasksAPI.itemHasMaskEquipped(event.getOldArmorPiece())) {
                Mask mask = CrankedMasksAPI.getMaskOnItem(event.getOldArmorPiece());
                if(mask != null)
                    mask.onUnequip(event.getPlayer());
            }
        }
        if(ItemUtils.isHelmet(event.getNewArmorPiece())) {
            if(CrankedMasksAPI.itemHasMaskEquipped(event.getNewArmorPiece())) {
                Mask mask = CrankedMasksAPI.getMaskOnItem(event.getNewArmorPiece());
                if(mask != null) {
                    MaskedItemEquipEvent maskedItemEquipEvent = new MaskedItemEquipEvent(event.getPlayer(), mask, event);
                    Bukkit.getPluginManager().callEvent(maskedItemEquipEvent);
                    if(!maskedItemEquipEvent.isCancelled())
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
        mask.onEquip(player);
    }
}
