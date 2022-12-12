package net.crankedpvp.holywhitescrolls.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollsPlugin;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("holyws")
@Alias({"chws", "crankedholywhitescroll", "holywhitescroll"})
public class HolyWhitescrollCommand extends CommandBase {

    private HolyWhitescrollsPlugin plugin;
    public HolyWhitescrollCommand(HolyWhitescrollsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final CommandSender sender) {

    }

    @SubCommand("give")
    @Permission("cranked.admin")
    public void giveCommand(final CommandSender sender, @Completion("#players") final Player receiver, @Optional Integer amount) {
        if(amount == null) amount = 1;
        ItemStack itemStack = this.plugin.getCustomItemBuilder().buildHolyWhitescroll(amount);
        receiver.getInventory().addItem(itemStack);
    }

    @SubCommand("water")
    @Alias("holywater")
    @WrongUsage("/holyws water <player> <amount> <max>")
    public void holyWaterCommand(final CommandSender sender, @Completion("#players") final Player receiver, Integer amount, Integer max) {
        if(amount == null) amount = 1;
        ItemStack itemStack = this.plugin.getCustomItemBuilder().buildHolyWater(amount, max);
        receiver.getInventory().addItem(itemStack);
    }
}
