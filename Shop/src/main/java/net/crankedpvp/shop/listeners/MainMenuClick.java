package net.crankedpvp.shop.listeners;

import net.crankedpvp.shop.ShopPlugin;

import net.crankedpvp.shop.handlers.ShopItem;
import net.crankedpvp.shop.nbt.NBTApi;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MainMenuClick implements Listener {

    @EventHandler(ignoreCancelled = true)
    public void onClick(InventoryClickEvent e) {
        if(e.getCurrentItem() == null)
            return;

        if(e.getClickedInventory() == null)
            return;

        if(!e.getInventory().getName().equalsIgnoreCase(ShopPlugin.color(ShopPlugin.getInstance().getConfig().getString("shopMenuName"))))
            return;

        e.setCancelled(true);
        int slot = e.getSlot();

        Player p = (Player) e.getWhoClicked();

        if(p.getOpenInventory().getTopInventory().getSize()-1 < slot)
            return;

        if (!p.getOpenInventory().getTopInventory().equals(e.getClickedInventory())) return;

        String shop = ShopPlugin.getShopHandler().getItemName(e.getCurrentItem());

        if(shop == null)
            return;

        List<ShopItem> items = ShopPlugin.getShopHandler().getItems(shop);
        String invName = ShopPlugin.getShopHandler().getInvNameByShop(shop);
        if(invName == null)
            return;

        int size = getSize(items.size());
        if(size < 54) {
            size+=9;
        }
        Inventory inv = Bukkit.createInventory(null, size, invName);
        for(ShopItem si : items) {
            ItemStack item = new ItemStack(si.getMaterial(), si.getQuantity(), (byte) si.getDamage()).clone();
            item.setDurability((short)si.getDamage());
            ItemMeta im = item.getItemMeta();

            im.addItemFlags(ItemFlag.HIDE_POTION_EFFECTS);

            List<String> lore = new ArrayList<>(si.getLore());
            lore.add(" ");

            if(si.getBuyPrice() > 0) {
                lore.add("§aBuy Price");
                lore.add("§a $"+NumberFormat.getInstance().format(si.getBuyPrice())+"/ea");
                lore.add(" ");
            }
            if(si.getSellPrice() > 0) {
                lore.add("§cSell Price");
                lore.add("§c $"+NumberFormat.getInstance().format(si.getSellPrice())+"/ea");
                lore.add(" ");
            }

            lore.add("§7§m                                    ");

            int count = 0;

            if(si.isCommand()) {
                if(si.getBuyPrice() > 0) {
                    lore.add("§aLeft-Click §7to buy §ax" + si.getQuantity());
                }
            } else {
                if(si.getBuyPrice() > 0) {
                    count = Arrays.asList(p.getOpenInventory().getBottomInventory().getContents())
                            .stream().filter(l-> l == null).collect(Collectors.toList()).size()*si.getMaterial().getMaxStackSize();

                    lore.add("§aLeft-Click §7to buy §ax1");
                    if(count > 0) {
                        lore.add("§aShift Left-Click §7to buy §ax"+si.getMaterial().getMaxStackSize());
                        lore.add("§aMiddle §7to buy inventory §ax" + count);
                        lore.add(" ");
                    }
                }

                if(si.getSellPrice() > 0) {
                    lore.add("§aRight-Click§7 to sell §ax1");
                    lore.add("§aShift Right-Click§7 to sell §ax"+si.getMaterial().getMaxStackSize());
                }
            }

            if(si.getName() != null) {
                im.setDisplayName(si.getName());
            }

            im.setLore(lore);
            item.setItemMeta(im);

            item = NBTApi.setKey(item, "buy", "" + (si.getBuyPrice() > 0));
            item = NBTApi.setKey(item, "sell", "" + (si.getSellPrice() > 0));
            item = NBTApi.setKey(item, "count", "" + count);
            item = NBTApi.setKey(item, "damage", "" + si.getDamage());

            if(si.getSpawner() != null)
                item = NBTApi.setKey(item, "spawner", "" + si.getSpawner());
            if(si.isCommand()) {
                item = NBTApi.setKey(item, "command", si.getCmd());
            }

            inv.addItem(item);
        }

        ItemStack back = new ItemStack(Material.matchMaterial(ShopPlugin.getInstance().getConfig().getString("buttons.goBack.item.material")));
        ItemMeta backMeta = back.getItemMeta();

        backMeta.setDisplayName(ShopPlugin.color(ShopPlugin.getInstance().getConfig().getString("buttons.goBack.item.name")));

        List<String> lore = new ArrayList<>();
        for(String line : ShopPlugin.getInstance().getConfig().getStringList("buttons.goBack.item.lore")) {
            lore.add(ShopPlugin.color(line));
        }

        backMeta.setLore(lore);
        back.setItemMeta(backMeta);

        inv.setItem(inv.getSize()-1, back);

        p.openInventory(inv);
    }

    public static int getSlot(int size) {
        size-=5;

        return size;
    }

    private int getSize(int count) {
        double number = count/9.0;
        if(number > (int)number) {
            number++;
        }

        int f = (int)number*9;
        if(f > 54) {
            return 54;
        }

        return f;
    }
}
