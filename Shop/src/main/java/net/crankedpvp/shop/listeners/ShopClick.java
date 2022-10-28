package net.crankedpvp.shop.listeners;

import net.crankedpvp.shop.ShopPlugin;

import net.crankedpvp.shop.commands.ShopCommand;
import net.crankedpvp.shop.handlers.ShopItem;
import net.crankedpvp.shop.nbt.NBTApi;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.text.NumberFormat;

public class ShopClick implements Listener {

    @EventHandler(ignoreCancelled = true)
    public void onClick(InventoryClickEvent e) {
        if (e.getCurrentItem() == null)
            return;

        if (e.getClickedInventory() == null)
            return;

        String shop = ShopPlugin.getShopHandler().getShopNameByInvName(e.getInventory().getName());
        if (shop == null)
            return;

        e.setCancelled(true);

        Player p = (Player) e.getWhoClicked();
        int slot = e.getSlot();

        if (slot > p.getOpenInventory().getTopInventory().getSize())
            return;

        if (!p.getOpenInventory().getTopInventory().equals(e.getClickedInventory())) return;

        if (slot == e.getInventory().getSize() - 1) {
            ShopCommand.open(p);
            return;
        }

        if (e.getCurrentItem().getType().equals(Material.AIR))
            return;

        ShopItem si = ShopPlugin.getShopHandler().getShopItem(e.getCurrentItem().getType(),
                NBTApi.containsKey(e.getCurrentItem(), "damage") ?
                        Integer.parseInt(NBTApi.getKey(e.getCurrentItem(), "damage")) :
                        0,
                shop,
                NBTApi.containsKey(e.getCurrentItem(), "spawner") ? NBTApi.getKey(e.getCurrentItem(), "spawner") : null,
                NBTApi.containsKey(e.getCurrentItem(), "command") ? NBTApi.getKey(e.getCurrentItem(), "command") : null
        );
        if (si == null)
            return;

        ClickType ct = e.getClick();
        if (ct.equals(ClickType.LEFT)) {
            if (si.getBuyPrice() <= 0)
                return;


            if (p.getInventory().firstEmpty() == -1) {
                p.sendMessage("§c§l(!)§c Your inventory is full!");
                return;
            }
            if (!take(p, si.getBuyPrice())) {
                return;
            }

            if (si.isCommand()) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), si.getCmd().replaceAll("%player%", p.getName()));
                return;
            }

            if (si.getSpawner() != null) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), ("givespawner %player% " + si.getSpawner() + " 1").replaceAll("%player%", p.getName()));
                return;
            }

            p.getInventory().addItem(new ItemStack(si.getMaterial(), 1, (byte) si.getDamage()));
        } else if (ct.equals(ClickType.SHIFT_LEFT)) {
            if (si.isCommand())
                return;


            if (p.getInventory().firstEmpty() == -1) {
                p.sendMessage("§c§l(!)§c Your inventory is full!");
                return;
            }
            if (si.getBuyPrice() <= 0)
                return;

            if (!take(p, si.getBuyPrice() * si.getMaterial().getMaxStackSize())) {
                return;
            }

            if (si.isCommand()) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), si.getCmd().replaceAll("%player%", p.getName()));
                return;
            }
            if (si.getSpawner() != null) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), ("givespawner %player% " + si.getSpawner() + " " + 64).replaceAll("%player%", p.getName()));
                return;
            }

            p.getInventory().addItem(new ItemStack(si.getMaterial(), si.getMaterial().getMaxStackSize(), (byte) si.getDamage()));
        } else if (ct.equals(ClickType.MIDDLE)) {
            if (si.getBuyPrice() <= 0)
                return;


            if (p.getInventory().firstEmpty() == -1) {
                p.sendMessage("§c§l(!)§c Your inventory is full!");
                return;
            }
            if (si.isCommand())
                return;

            int amount = Integer.parseInt(NBTApi.getKey(e.getCurrentItem(), "count"));

            if (!take(p, si.getBuyPrice() * amount)) {
                return;
            }

            if (si.isCommand()) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), si.getCmd().replaceAll("%player%", p.getName()));
                return;
            }

            if (si.getSpawner() != null) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), ("givespawner %player% " + si.getSpawner() + " " + amount).replaceAll("%player%", p.getName()));
                return;
            }

            for (int times = 0; times < amount / si.getMaterial().getMaxStackSize(); times++) {
                p.getInventory().addItem(new ItemStack(si.getMaterial(), si.getMaterial().getMaxStackSize(), (byte) si.getDamage()));
            }
        } else if (ct.equals(ClickType.RIGHT)) {
            if (si.getSellPrice() <= 0)
                return;

            if (si.isCommand())
                return;

            if (!add(p, si.getSellPrice(), new ItemStack(si.getMaterial(), 1, (byte) si.getDamage()))) {
                return;
            }
        } else if (ct.equals(ClickType.SHIFT_RIGHT)) {
            if (si.getSellPrice() <= 0)
                return;

            if (si.isCommand())
                return;

            if (!add(p, si.getSellPrice(), new ItemStack(si.getMaterial(), si.getMaterial().getMaxStackSize(), (byte) si.getDamage()))) {
                return;
            }
        }
    }

    private boolean take(Player p, double amount) {
        if (ShopPlugin.getEcon().getBalance(p) < amount) {
            p.sendMessage("§c§l(!) §cCannot afford this transaction!");
            return false;
        }

        ShopPlugin.getEcon().withdrawPlayer(p, amount);
        p.sendMessage("§c§l- $" + NumberFormat.getInstance().format(amount) + "");
        return true;
    }

    private boolean add(Player p, double amount, ItemStack item) {
        int count = 0;

        Material m = item.getType();
        short dur = item.getDurability();
        for (ItemStack i : p.getInventory().getContents()) {
            if (i == null)
                continue;

            if (!i.getEnchantments().isEmpty())
                continue;

            if (i.hasItemMeta()) {
                ItemMeta im = i.getItemMeta();
                if (im.hasDisplayName())
                    continue;
                if (im.hasLore())
                    continue;
            }

            if (i.getType().equals(m) && i.getDurability() == dur) {
                count += i.getAmount();
            }
        }

        if (count < item.getAmount()) {
            p.sendMessage("§cYou do not have enough materials to sell.");
            return false;
        }

        count = item.getAmount();

        for (int i = 0; i < p.getInventory().getSize(); i++) {
            if (count <= 0) {
                break;
            }

            ItemStack it = p.getInventory().getItem(i);
            if (it == null)
                continue;

            if (!it.getEnchantments().isEmpty())
                continue;

            if (it.hasItemMeta()) {
                ItemMeta im = it.getItemMeta();
                if (im.hasDisplayName())
                    continue;
                if (im.hasLore())
                    continue;
            }

            if (it.getType().equals(m) && it.getDurability() == dur) {
                if (count >= it.getAmount()) {
                    count -= it.getAmount();
                    p.getInventory().setItem(i, new ItemStack(Material.AIR));
                    p.updateInventory();
                } else {
                    it.setAmount(it.getAmount() - count);
                    break;
                }
            }
        }

        ShopPlugin.getEcon().depositPlayer(p, amount * item.getAmount());
        p.sendMessage("§a§l+ $" + NumberFormat.getInstance().format(amount * item.getAmount()) + "");
        return true;
    }
}
