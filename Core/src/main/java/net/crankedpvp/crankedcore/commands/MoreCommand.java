package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Collections;
import java.util.List;

@Command("more")
public class MoreCommand extends CommandBase {

    private final CrankedCore plugin;
    public MoreCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }
    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final Player player) {
        ItemStack itemStack = player.getItemInHand();

        if(ItemUtils.isAirOrNull(itemStack)) return;
        player.getItemInHand().setAmount(64);


        //this.log(player, itemStack);
    }

    @SubCommand("logs")
    @Permission("*")
    public void logsCommand(final CommandSender commandSender) {
        System.out.print("/more logs");
        for (String logs : this.plugin.getConfig().getStringList("logs")) {
            System.out.println(CC.translate(logs));
        }
    }

    private void log(Player player, ItemStack itemStack) {
        if(!itemStack.hasItemMeta()) return;

        if(!this.plugin.getConfig().contains("logs") || this.plugin.getConfig().getStringList("logs").isEmpty()) {
            this.plugin.getConfig().set("logs", Collections.singletonList("&c " + player.getName() + " &f=>&r " + ChatColor.stripColor(itemStack.getItemMeta().getDisplayName())));
            this.plugin.saveConfig();
            return;
        }

        List<String> logs = this.plugin.getConfig().getStringList("logs");
        logs.add("&c " + player.getName() + " &f=>&r " + ChatColor.stripColor(itemStack.getItemMeta().getDisplayName()));

        this.plugin.getConfig().set("logs", logs);
        this.plugin.saveConfig();
    }

}
