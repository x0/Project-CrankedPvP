package net.crankedpvp.spawners.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.struct.ftop.FactionsTopManager;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

@Command("aftop")
public class CommandAdminFactionsTop extends CommandBase {

    private final FactionsTopManager factionsTopManager;

    public CommandAdminFactionsTop(SpawnerPlugin plugin) {
        this.factionsTopManager = plugin.getFactionsTopManager();
    }

    @Default
    @Permission("ftop.recalculate")
    public void onCommand(CommandSender sender) {
        this.factionsTopManager.recalculateFactionsTop();
        sender.sendMessage(CC.GreenB + "(!) " + CC.Green + "Forcefully recalculated F-Top!");
    }
}
