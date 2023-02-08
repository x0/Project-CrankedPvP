package net.crankedpvp.holywhitescrolls.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.holywhitescrolls.struct.CustomItemBuilder;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("holyws")
@Alias({"chws", "crankedholywhitescroll", "holywhitescroll"})
public class HolyWhitescrollCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final CommandSender sender) {

    }

    @SubCommand("give")
    @WrongUsage("&c/holyws give <player> <amount>")
    @Permission("cranked.admin")
    public void giveCommand(final CommandSender sender, @Completion("#players") final Player receiver, @Optional Integer amount) {
        if(amount == null) amount = 1;
        ItemStack itemStack = CustomItemBuilder.buildHolyWhiteScroll(amount);
        receiver.getInventory().addItem(itemStack);
    }

    @SubCommand("water")
    @Alias("holywater")
    @WrongUsage("&c/holyws water <player> <amount> <max>")
    @Permission("cranked.admin")
    public void holyWaterCommand(final CommandSender sender, @Completion("#players") final Player receiver, Integer amount, Integer max) {
        if(amount == null) amount = 1;
        ItemStack itemStack = CustomItemBuilder.buildHolyWater(amount, max);
        receiver.getInventory().addItem(itemStack);
    }
}
