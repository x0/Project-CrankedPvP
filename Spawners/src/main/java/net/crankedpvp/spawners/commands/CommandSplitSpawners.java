package net.crankedpvp.spawners.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.spawners.items.ItemSpawner;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;


@Command("splitspawner")
@Alias("splitspawners")
public class CommandSplitSpawners extends CommandBase {

    @Default
    @WrongUsage("&cUsage: /splitspawners [count]")
    public void onCommand(CommandSender sender, Integer amount) {
        Player player = (Player) sender;
        ItemStack item = player.getItemInHand();
        if(amount <= 0) {
            player.sendMessage(CC.RedB + "(!) " + CC.Red + "You cannot split 0 or less spawners");
            return;
        }
        int count = ItemSpawner.getSpawnerAmount(item);
        EntityType type = ItemSpawner.getEntityTypeFromItem(item);
        if(type == null || count <= -1) {
            player.sendMessage(CC.RedB + "(!) " + CC.Red + "That is not a valid spawner!");
            return;
        }

        if(amount >= count) {
            player.sendMessage(CC.RedB + "(!) " + CC.Red + "You have to choose a count lower than the spawner count.");
            return;
        }
        player.getInventory().addItem(ItemSpawner.getItem(type, amount));
        player.setItemInHand(ItemSpawner.getItem(type, count - amount));
        player.playSound(player.getLocation(), Sound.ANVIL_USE, 0.75F, 2F);
    }

}
