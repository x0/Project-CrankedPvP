package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.items.IceWandItem;
import net.crankedpvp.crankedcore.items.MagicalLavaBucketItem;
import net.crankedpvp.crankedcore.items.MagicalWaterBucketItem;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("mwb")
@Alias("magicalwaterbucket")
public class MagicalWaterBucketCommand extends CommandBase {

    @Default
    @WrongUsage("&cUsage: /mwb <uses> [player]")
    @Permission("cranked.admin")
    public void onCommand(CommandSender sender, Integer uses, @Completion("#players") @Optional Player player) {
        if (player != null) {
            player.getInventory().addItem(MagicalWaterBucketItem.createMagicalWaterBucket(uses));
            return;
        }

        if (sender instanceof Player) {
            ((Player) sender).getInventory().addItem(MagicalWaterBucketItem.createMagicalWaterBucket(uses));
        }
    }
}
