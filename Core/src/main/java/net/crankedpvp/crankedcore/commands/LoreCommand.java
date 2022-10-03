package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("lore")
public class LoreCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final CommandSender commandSender) {
        commandSender.sendMessage(CC.Red + "/lore add (text)");
        commandSender.sendMessage(CC.Red + "/lore delete <line>");
    }

    @Permission("cranked.admin")
    @SubCommand("add")
    public void addLine(CommandSender commandSender, String[] text) {
        Player player = (Player) commandSender;
        if(player.getItemInHand() == null || player.getItemInHand().getType() == Material.AIR) {
            player.sendMessage(CC.Red + "Please hold an item");
            return;
        }
        ItemBuilder itemBuilder = new ItemBuilder(player.getItemInHand());
        StringBuilder stringBuilder = new StringBuilder();
        for (String line : text) {
            stringBuilder.append(line).append(" ");
        }
        stringBuilder.setLength(stringBuilder.length() - 1);
        itemBuilder.addLore(stringBuilder.toString());
        player.setItemInHand(itemBuilder.colorize().build());
        player.updateInventory();
        player.sendMessage(CC.translate("&aSuccessfully &nadded&a lore line to your item"));
    }

    @Permission("cranked.admin")
    @SubCommand("delete")
    public void deleteLore(CommandSender commandSender, @Optional Integer line) {
        Player player = (Player) commandSender;
        if(player.getItemInHand() == null || player.getItemInHand().getType() == Material.AIR) {
            player.sendMessage(CC.Red + "Please hold an item");
            return;
        }
        if (line == null) {
            line = ((Player) commandSender).getItemInHand().getItemMeta().getLore().size()-1;
        } else {
            line--;
        }
        ItemBuilder itemBuilder = new ItemBuilder(player.getItemInHand());
        itemBuilder.removeLoreLine(line);
        player.setItemInHand(itemBuilder.colorize().build());
        player.updateInventory();
        player.sendMessage(CC.translate("&aSuccessfully &nremoved&a lore line to your item"));
    }


}
