package net.crankedpvp.bosses.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.bosses.inventory.BossesInventory;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("bosses")
public class BossesCommand extends CommandBase {

    @Default
    public void mainCommand(CommandSender sender) {
        if(!(sender instanceof Player)) return;
        Player player = (Player)sender;
        BossesInventory bossesInventory = new BossesInventory(player);
        bossesInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

}