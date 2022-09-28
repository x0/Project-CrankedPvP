package net.crankedpvp.crankedmasks.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedmasks.inventory.MasksInventory;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("mask")
@Alias({"masks", "maskss"})
public class MasksCommand extends CommandBase {

    @Default
    public void mainCommand(CommandSender sender) {
        if(!(sender instanceof Player)) return;
        Player player = (Player)sender;
        MasksInventory masksInventory = new MasksInventory(player);
        masksInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

}
