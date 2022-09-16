
package net.crankedpvp.itemflip.inventory;


import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.itemflip.data.ItemFlipData;
import net.crankedpvp.itemflip.enums.Color;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class ItemFlipActiveInventory {
    public static Inventory getInventory(ItemFlipData data) {
        Inventory inventory = Bukkit.createInventory(null, 9, CC.Gray + "Active Item Flip");
        inventory.setItem(0, getHead(data.getData().get(0).getColor(), data.getData().get(0).getPlayer()));
        inventory.setItem(8, getHead(data.getData().get(1).getColor(), data.getData().get(1).getPlayer()));
        inventory.setItem(1, getPane(data.getData().get(0).getColor(), data.getData().get(0).getPlayer()));
        inventory.setItem(7, getPane(data.getData().get(1).getColor(), data.getData().get(1).getPlayer()));
        if (data.getActiveColor() != null) {
            inventory.setItem(4, getActiveFlipPane(data.getActiveColor()));
        }

        return inventory;
    }

    private static ItemStack getHead(Color color, Player taker) {
        ItemStack item = (new ItemBuilder(Material.SKULL_ITEM)).setDurability((short)3).setName(CC.WhiteB + taker.getName()).setLore(CC.Green + "Balance: $" + NumberUtils.formatMoney(EconomyUtils.getBalance(taker))).build();
        SkullMeta meta = (SkullMeta)item.getItemMeta();
        String name = taker.getName();
        meta.setOwner(name);
        item.setItemMeta(meta);
        return item;
    }

    private static ItemStack getPane(Color color, Player taker) {
        return (new ItemBuilder(Material.STAINED_GLASS_PANE)).setDurability(color.getId()).setName(color.getPrefix() + CC.Bold + color.getName()).setDurability(color.getId()).setLore(CC.Gray + taker.getName() + "'s Color").build();
    }

    private static ItemStack getActiveFlipPane(Color color) {
        return (new ItemBuilder(Material.STAINED_GLASS)).setDurability(color.getId()).setName(color.getPrefix() + CC.Bold + color.getName()).setDurability(color.getId()).build();
    }
}
