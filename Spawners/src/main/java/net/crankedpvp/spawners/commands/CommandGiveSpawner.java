package net.crankedpvp.spawners.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.spawners.items.ItemSpawner;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Iterator;


@Command("givespawner")
@Alias("givespawners")
public class CommandGiveSpawner extends CommandBase {

    @Permission("cranked.admin")
    @Default
    @WrongUsage("&cUsage: /givespawner [IGN] [Type] [Amount]")
    public void onCommand(CommandSender sender, @Completion("#players") Player forPlayer, @Completion("#entities") EntityType type, @Optional Integer amount) {
        if (amount == null) {
            amount = 1;
        }
        PlayerUtils.giveOrDropProtectedItem(forPlayer, ItemSpawner.getItem(type, amount), 60);
        sender.sendMessage(CC.translate("&a&l(!)&a Given " + forPlayer.getName() + " " + amount + "x " + type.getName() + " Spawners."));

    }

}
