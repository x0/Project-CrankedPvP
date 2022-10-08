package net.crankedpvp.customexplosions.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.customexplosions.struct.CreeperTypes;
import net.crankedpvp.customexplosions.struct.TNTTypes;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("ace")
public class AdminExplosiveCommand extends CommandBase {
    @Default
    @Permission("cranked.admin")
    public void onDefault(CommandSender sender) {
        sender.sendMessage(CC.translate("&e&lCranked Custom Explosives"));
        sender.sendMessage(CC.translate("&e/ace <tnt/creeper> <type> &f- &7Gives you custom tnt or creeper eggs"));
    }

    @SubCommand("tnt")
    @Permission("cranked.admin")
    public void giveTnt(CommandSender sender, @Completion("#tnttypes") TNTTypes type) {
        ItemStack item = type.getTNTItem();
        Player player = (Player)sender;
        player.getInventory().addItem(item);
        player.sendMessage(CC.translate("&a + " + type.getItemName()));
    }

    @SubCommand("creeper")
    @Permission("cranked.admin")
    public void giveCreeper(CommandSender sender,  @Completion("#creepertypes") CreeperTypes type) {
        ItemStack item = type.getCCItem();
        Player player = (Player)sender;
        player.getInventory().addItem(item);
        player.sendMessage(CC.translate("&a + " + type.getItemName()));
    }
}
