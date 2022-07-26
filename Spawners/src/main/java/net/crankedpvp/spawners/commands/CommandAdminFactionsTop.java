package net.crankedpvp.spawners.commands;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.struct.ftop.FactionsTopManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class CommandAdminFactionsTop implements CommandExecutor {

    private final FactionsTopManager factionsTopManager;

    public CommandAdminFactionsTop(SpawnerPlugin plugin) {
        this.factionsTopManager = plugin.getFactionsTopManager();
    }

    public boolean onCommand(CommandSender sender, Command arg1, String arg2, String[] args) {
        if (!sender.hasPermission("ftop.recalculate"))
            return false;
        this.factionsTopManager.recalculateFactionsTop();
        sender.sendMessage(CC.GreenB + "(!) " + CC.Green + "Forcefully recalculated F-Top!");
        return false;
    }
}
