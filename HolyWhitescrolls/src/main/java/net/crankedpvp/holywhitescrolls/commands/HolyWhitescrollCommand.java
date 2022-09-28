package net.crankedpvp.holywhitescrolls.commands;

import de.tr7zw.nbtapi.NBTItem;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollsPlugin;
import org.bukkit.Material;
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

        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&6&lHoly White Scroll",
                "&7A legendary reward that can be",
                "&7applied to armor & weapons to",
                "&7give a 100% chance of not losing",
                "&7the blessed item upon death",
                "",
                "&7However, there are items that",
                "&7can block a holy white scroll from",
                "&7saving your item upon death").colorize().build();
        itemStack.setAmount(amount);

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("crankedCustomItem", "holyWhiteScroll");

        receiver.getInventory().addItem(nbtItem.getItem());
    }
}
