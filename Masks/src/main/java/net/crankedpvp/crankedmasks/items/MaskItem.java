package net.crankedpvp.crankedmasks.items;

import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.struct.MaskType;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class MaskItem {
    public MaskItem() {

    }

/*    @Override
    public ItemStack getItem(Object... objects) {
        MaskType type = MaskType.valueOf((String) objects[0]);
        return type.getItem();
    }

    @Override
    public boolean acceptsInventoryClickType(ClickType type) {
        return type.isLeftClick();
    }

    @Override
    public void onInventoryInteract(Player player, ItemStack cursor, ItemStack clicked, InventoryClickEvent event) {
        if(clicked == null || clicked.getType() == Material.AIR)
            return;

        if(!clicked.getType().name().endsWith("_HELMET"))
            return;

        if(CrankedMasksAPI.itemHasMaskEquipped(clicked))
            return;
        MaskType type = CrankedMasksAPI.getMaskTypeFromItem(cursor);
        if(type == null)
            return;
        event.setCancelled(true);
        event.setCursor(null);
        event.setCurrentItem(type.apply(clicked));
        player.updateInventory();
        type.getMask().onEquip(player);
    }*/

}
