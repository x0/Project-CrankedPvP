package net.crankedpvp.shop.commands;

import net.crankedpvp.shop.ShopPlugin;
import net.crankedpvp.shop.nbt.NBTApi;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class ShopCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if(args.length > 0 && sender.hasPermission("shop.reload")) {
            ShopPlugin.loadStuff();
            ShopPlugin.getInstance().reloadConfig();
            sender.sendMessage("§aShop has been reloaded!");
            return true;
        }
        open((Player)sender);
        return true;
    }

    public static void open(Player p) {
        Inventory inv = Bukkit.createInventory(null, ShopPlugin.getInstance().getConfig().getInt("shopMenuSize"),
                ShopPlugin.color(ShopPlugin.getInstance().getConfig().getString("shopMenuName")));
        for(String item : ShopPlugin.getInstance().getConfig().getConfigurationSection("shopMenuItems").getKeys(false)) {
            String path = "shopMenuItems."+item;

            ItemStack i = new ItemStack(Material.matchMaterial(ShopPlugin.getInstance().getConfig().getString(path+".item.material")));
            i.setDurability((short) ShopPlugin.getInstance().getConfig().getInt(path+".item.damage"));
            ItemMeta im = i.getItemMeta();

            String name = ShopPlugin.getInstance().getConfig().getString(path+".item.name");
            im.setDisplayName(ShopPlugin.color(name));

            List<String> list = new ArrayList<>();
            for(String line : ShopPlugin.getInstance().getConfig().getStringList(path+".item.lore")) {
                list.add(ShopPlugin.color(line));
            }

            im.setLore(list);
            i.setItemMeta(im);

            i = NBTApi.setKey(i, "menu", ShopPlugin.getInstance().getConfig().getString(path+".shop"));
            inv.setItem(ShopPlugin.getInstance().getConfig().getInt(path+".slot"), i);
        }

        p.openInventory(inv);
    }
}
