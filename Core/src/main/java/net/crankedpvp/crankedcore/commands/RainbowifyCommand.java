package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("rainbowify")
@Alias("gayify")
public class RainbowifyCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final Player player, String[] strings) {

        if(ItemUtils.isAirOrNull(player.getItemInHand())) return;
        String finalString = String.join("_", strings);
        finalString = finalString.replace("_", " ");
        ItemBuilder itemBuilder = new ItemBuilder(player.getItemInHand());
        itemBuilder.setName(StringUtils.rainbowify(finalString));
        player.setItemInHand(itemBuilder.colorizeName().build());
    }

    @SubCommand("print")
    @Permission("cranked.admin")
    public void printCommand(final CommandSender commandSender, String[] strings) {
        String finalString = String.join("_", strings);
        finalString = finalString.replace("print", "").replace("_", " ");
        System.out.println(ChatColor.stripColor(StringUtils.rainbowify(finalString)));
    }
}
