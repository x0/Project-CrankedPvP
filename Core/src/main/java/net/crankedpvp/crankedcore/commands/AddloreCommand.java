package net.crankedpvp.crankedcore.commands;

import com.massivecraft.factions.util.CC;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("addlore")
public class AddloreCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final CommandSender commandSender, final String text) {
        Player player = (Player) commandSender;
        if(player.getItemInHand() == null || player.getItemInHand().getType() == Material.AIR) return;
        ItemBuilder itemBuilder = new ItemBuilder(player.getItemInHand());
        itemBuilder.addLore(text);
        player.setItemInHand(itemBuilder.colorize().build());
        player.updateInventory();
        player.sendMessage(CC.translate("&aSuccessfully added lore line to your item"));
    }


}
