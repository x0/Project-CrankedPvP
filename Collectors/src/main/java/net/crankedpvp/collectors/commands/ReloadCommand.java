package net.crankedpvp.collectors.commands;

import net.crankedpvp.collectors.CollectorsPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ReloadCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!sender.hasPermission("*")) return true;
        CollectorsPlugin.INSTANCE.getConfigManager().reloadFiles();
        CollectorsPlugin.INSTANCE.getSpawnerUtil().reloadTntIncomeValue();
        CollectorsPlugin.INSTANCE.getSpawnerUtil().reloadMobIncomeMap();
        sender.sendMessage(CC.Green + "Reloaded config");

        return true;
    }
}
