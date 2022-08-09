package net.crankedpvp.shop.commands;

import net.crankedpvp.shop.ShopPlugin;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.text.NumberFormat;

public class SellCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if(!sender.hasPermission("shopguiplus.sell.hand")) {
            sender.sendMessage("§c§l(!)§c You haven't unlocked this feature!");
            return true;
        }


        if(args.length == 0) {
            sender.sendMessage("§c§l(!)§c /sell hand - Sell held item");
            sender.sendMessage("§c§l(!)§c /sell all - Sell all items in inventory");
            return true;
        }

        Player p = (Player) sender;

        if(args[0].equalsIgnoreCase("hand") && sender.hasPermission("shopguiplus.sell.hand")) {
            ItemStack item = p.getItemInHand();
            double price = ShopPlugin.getShopHandler().getSellPrice(item);
            if(price <= 0) {
                p.sendMessage("§c§l(!) §cCannot sell this item!");
                return true;
            }

            p.sendMessage("§a§l(!)§f You sold §a"+item.getAmount()+"x items§f for §a$"+ NumberFormat.getInstance().format(price*item.getAmount()));
            p.setItemInHand(new ItemStack(Material.AIR));

            ShopPlugin.getEcon().depositPlayer(p, price*item.getAmount());
            return true;
        } else if(args[0].equalsIgnoreCase("all") && sender.hasPermission("shopguiplus.sell.all")) {
            int sell = 0;
            int amount = 0;
            for(int i = 0; i < p.getInventory().getSize(); i++) {
                ItemStack item = p.getInventory().getItem(i);
                if(item == null)
                    continue;
                double price = ShopPlugin.getShopHandler().getSellPrice(item);
                if(price == 0) {
                    continue;
                }

                sell += price * item.getAmount();
                amount +=  item.getAmount();
                p.getInventory().setItem(i, new ItemStack(Material.AIR));
            }

            p.sendMessage("§a§l(!)§f You sold §a"+amount+"x items§f for §a$"+ NumberFormat.getInstance().format(sell));
            ShopPlugin.getEcon().depositPlayer(p, sell);
        }
        return true;
    }
}
