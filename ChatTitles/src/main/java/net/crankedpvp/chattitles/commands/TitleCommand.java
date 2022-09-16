package net.crankedpvp.chattitles.commands;

import de.tr7zw.nbtapi.NBTItem;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.chattitles.ChatTitlesAPI;
import net.crankedpvp.chattitles.ChatTitlesPlugin;
import net.crankedpvp.chattitles.data.Title;
import net.crankedpvp.chattitles.inventory.TitleInventory;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("title")
@Alias({"tag", "tags", "titles"})
public class TitleCommand extends CommandBase {

    private final ChatTitlesPlugin plugin;
    public TitleCommand(ChatTitlesPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender) {
        Player player = ((Player) commandSender);
        TitleInventory titleInventory = new TitleInventory(player);
        titleInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("create")
    @Permission("chattitles.*")
    @WrongUsage("&eUsage: &f/title create <id> <hidden> <fancy string>")
    public void createCommand(CommandSender commandSender, String title, Boolean hidden, String[] fancyName) {
        Player player = ((Player) commandSender);
        if(plugin.getTitleRegister().isTitle(title)) {
            player.sendMessage(CC.translate("&cThis is already a registered title"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(hidden == null || !hidden) {
            plugin.getTitleRegister().register(new Title(title, String.join(" ", fancyName)));
            player.getInventory().addItem(ChatTitlesAPI.buildVoucher(title));
            player.sendMessage(CC.translate("&cSuccessfully registered title named " + title));
        } else {
            plugin.getTitleRegister().registerHidden(new Title(title, String.join(" ", fancyName)));
            player.getInventory().addItem(ChatTitlesAPI.buildVoucher(title+"-hidden"));
            player.sendMessage(CC.translate("&cSuccessfully registered a hidden title named " + title+"-hidden"));
        }
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    @SubCommand("edit")
    @Permission("chattitles.*")
    @WrongUsage("&eUsage: &f/title edit <id> <fancy string>")
    public void editCommand(CommandSender commandSender, String title, String[] fancyName) {
        Player player = ((Player) commandSender);
        if(!plugin.getTitleRegister().isTitle(title)) {
            player.sendMessage(CC.translate("&cThis is not a valid title"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        plugin.getTitleRegister().register(new Title(title, String.join(" ", fancyName)));
        player.sendMessage(CC.translate("&cSuccessfully edited title named " + title));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    @SubCommand("voucher")
    @Permission("chattitles.*")
    @WrongUsage("&eUsage: &f/title voucher <player> <id>")
    public void createCommand(CommandSender commandSender, Player player, String title) {
        Player sender = ((Player) commandSender);
        if(!plugin.getTitleRegister().isTitle(title)) {
            sender.sendMessage(CC.translate("&cThis is not a registered title"));
            sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        sender.sendMessage(CC.translate("&cSuccessfully given a title voucher of " + title));
        sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        player.getInventory().addItem(ChatTitlesAPI.buildVoucher(title));
    }

    @SubCommand("search")
    public void searchCommand(CommandSender commandSender, String toSearch) {
        Player player = ((Player) commandSender);
        TitleInventory titleInventory = new TitleInventory(player, false, toSearch);
        titleInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("help")
    public void helpCommand(CommandSender commandSender) {
        Player sender = ((Player) commandSender);
        if(sender.hasPermission("chattitles.*")) {
            sender.sendMessage(CC.translate("&bChat Titles &7(Tags)"));
            sender.sendMessage(CC.translate(" &f/tag create <name> <hidden> <fancy string>"));
            sender.sendMessage(CC.translate(" &f/tag edit <name> <fancy string>"));
            sender.sendMessage(CC.translate(" &f/tag delete <name> <hidden>"));
            sender.sendMessage(CC.translate(" &f/tag voucher <player> <id>"));
            sender.sendMessage("");
        }
    }


}
