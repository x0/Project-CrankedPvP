package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.items.MagicalLavaBucketItem;
import net.crankedpvp.crankedcore.items.MagicalWaterBucketItem;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("mlb")
@Alias("magicallavabucket")
public class MagicalLavaBucketCommand extends CommandBase {

    @Default
    @WrongUsage("&cUsage: /mlb <uses> [player]")
    @Permission("cranked.admin")
    public void onCommand(CommandSender sender, Integer uses, @Completion("#players") @Optional Player player) {
        if (player != null) {
            player.getInventory().addItem(MagicalLavaBucketItem.createMagicalLavaBucket(uses));
            return;
        }

        if (sender instanceof Player) {
            ((Player) sender).getInventory().addItem(MagicalLavaBucketItem.createMagicalLavaBucket(uses));
        }
    }
}
