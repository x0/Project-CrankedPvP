package net.crankedpvp.shards.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.language.Language;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("ashards")
@Alias("ashard")
public class ShardsAdminCommand extends CommandBase {

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void onReload(CommandSender sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        ShardsPlugin.getInstance().getLanguageHandler().load();
        ShardsPlugin.getInstance().getShardsShopManager().reload(ShardsPlugin.getInstance());
        ShardsPlugin.getInstance().getConfigManager().reloadFiles();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }

    @SubCommand("additem")
    @Permission("cranked.admin")
    public void onAddItem(CommandSender sender, Double price) {
        Player player = ((Player)sender);
        ItemStack item = player.getItemInHand().clone();
        if (item == null || player.getItemInHand().getType() == Material.AIR) {
            Language.EMPTY_HAND.send(player);
            return;
        }
        ShardsPlugin.getInstance().getShardsShopManager().getShopItems().put(item, price);
        ShardsPlugin.getInstance().getShardsShopManager().addItemStack(item, price);

        Language.ADDED_ITEM_SHOP.send(player);

    }

    @SubCommand("give")
    @Permission("cranked.admin")
    @WrongUsage("&c/ashards give <player> <amount>")
    public void onGiveShards(CommandSender sender, Player toPlayer, Long amount) {
        ShardsPlugin.getInstance().getShardsManager().getShardsUser(toPlayer.getUniqueId()).addShards(amount);
        toPlayer.sendMessage(CC.translate(Language.SHARDS_ADDED.getMessage().replace("%amount%", NumberUtils.formatMoney(amount))));
        sender.sendMessage(Language.SHARDS_GIVING.getMessage().replace("%amount%", NumberUtils.formatMoney(amount)).replace("%player%", toPlayer.getName()));
    }

    @SubCommand("set")
    @Permission("cranked.admin")
    @WrongUsage("&c/ashards set <player> <amount>")
    public void onSetShards(CommandSender sender, Player toPlayer, Long amount) {
        ShardsPlugin.getInstance().getShardsManager().getShardsUser(toPlayer.getUniqueId()).setBalance(amount);
        toPlayer.sendMessage(CC.translate(Language.SHARDS_SET.getMessage().replace("%amount%", NumberUtils.formatMoney(amount))));
        sender.sendMessage(Language.SHARDS_SETTING.getMessage().replace("%amount%", NumberUtils.formatMoney(amount)).replace("%player%", toPlayer.getName()));
    }

    @SubCommand("remove")
    @Permission("cranked.admin")
    @WrongUsage("&c/ashards remove <player> <amount>")
    public void onRemoveShards(CommandSender sender, Player toPlayer, Long amount) {
        ShardsPlugin.getInstance().getShardsManager().getShardsUser(toPlayer.getUniqueId()).removeShards(amount);
        toPlayer.sendMessage(CC.translate(Language.SHARDS_REMOVED.getMessage().replace("%amount%", NumberUtils.formatMoney(amount))));
        sender.sendMessage(Language.SHARDS_REMOVING.getMessage().replace("%amount%", NumberUtils.formatMoney(amount)).replace("%player%", toPlayer.getName()));
    }


    @SubCommand("reset")
    @Permission("cranked.admin")
    @WrongUsage("&c/ashards reset <player>")
    public void onResetShards(CommandSender sender, Player toPlayer) {
        ShardsPlugin.getInstance().getShardsManager().getShardsUser(toPlayer.getUniqueId()).resetShards();
        toPlayer.sendMessage(CC.translate(Language.SHARDS_RESET.getMessage()));
        sender.sendMessage(Language.SHARDS_RESETTING.getMessage().replace("%player%", toPlayer.getName()));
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
        if (!ShardsPlugin.getInstance().getShardsShopManager().getShopItems().containsKey(item)) {
            Language.NOT_IN_SHOP.send(player);
            return;
        }
        ShardsPlugin.getInstance().getShardsShopManager().getShopItems().remove(item);
        ShardsPlugin.getInstance().getShardsShopManager().deleteItemStack(item);

        Language.REMOVED_ITEM_SHOP.send(player);

    }

}
