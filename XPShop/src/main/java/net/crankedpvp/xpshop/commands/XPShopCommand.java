package net.crankedpvp.xpshop.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.xpshop.XPShopPlugin;
import net.crankedpvp.xpshop.inventory.XPShopInventory;
import net.crankedpvp.xpshop.language.Language;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("xpshop")
public class XPShopCommand extends CommandBase {

    @Default
    public void onDefault(CommandSender sender) {
        XPShopInventory xpShopInventory = new XPShopInventory((Player) sender);
        xpShopInventory.getShardsGUI().open((HumanEntity) sender);
    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void onReload(CommandSender sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        XPShopPlugin.getInstance().getLanguageHandler().load();
        XPShopPlugin.getInstance().getXpShopManager().reload(XPShopPlugin.getInstance());
        XPShopPlugin.getInstance().getConfigManager().reloadFiles();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }

    @SubCommand("additem")
    @Permission("cranked.admin")
    public void onAddItem(CommandSender sender, Integer price) {
        Player player = ((Player)sender);
        ItemStack item = player.getItemInHand().clone();
        if (item == null || player.getItemInHand().getType() == Material.AIR) {
            Language.EMPTY_HAND.send(player);
            return;
        }
        XPShopPlugin.getInstance().getXpShopManager().getShopItems().put(item, price);
        XPShopPlugin.getInstance().getXpShopManager().addItemStack(item, price);

        Language.ADDED_ITEM_SHOP.send(player);

    }

    @SubCommand("removeitem")
    @Permission("cranked.admin")
    public void onRemoveItem(CommandSender sender) {
        Player player = ((Player)sender);
        ItemStack item = player.getItemInHand().clone();
        if (item == null || item.getType() == Material.AIR) {
            Language.EMPTY_HAND.send(player);
            return;
        }
        if (!XPShopPlugin.getInstance().getXpShopManager().getShopItems().containsKey(item)) {
            Language.NOT_IN_SHOP.send(player);
            return;
        }
        XPShopPlugin.getInstance().getXpShopManager().getShopItems().remove(item);
        XPShopPlugin.getInstance().getXpShopManager().deleteItemStack(item);

        Language.REMOVED_ITEM_SHOP.send(player);

    }
}
