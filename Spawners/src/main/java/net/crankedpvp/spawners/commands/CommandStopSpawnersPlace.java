package net.crankedpvp.spawners.commands;


import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.utils.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

@Command("stopspawners")
@Alias({"stopspawner", "stopspawnerplace", "stopspawnersplace"})
public class CommandStopSpawnersPlace extends CommandBase {

    @Permission("cranked.admin")
    @Default
    public void onCommand(CommandSender commandSender) {


        boolean allowSpawners = SpawnerPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.PRIMARY).getBoolean("spawners.can-place");


        Bukkit.broadcastMessage(CC.translate(""));
        if (!allowSpawners) {
            Bukkit.broadcastMessage(CC.translate("&a&l** SPAWNER PLACEMENT HAS BEEN ENABLED **"));
            Bukkit.broadcastMessage(CC.translate("&7&o( You can now place spawners again for FTOP value. )"));
            Bukkit.broadcastMessage(CC.translate(""));
            SpawnerPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.PRIMARY).set("spawners.can-place", true);


        } else {
            Bukkit.broadcastMessage(CC.translate("&c&l** SPAWNER PLACEMENT HAS BEEN DISABLED **"));
            Bukkit.broadcastMessage(CC.translate("&7&o( You can no longer place spawners for FTOP value anymore. )"));
            Bukkit.broadcastMessage(CC.translate(""));
            SpawnerPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.PRIMARY).set("spawners.can-place", false);
        }
        SpawnerPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.PRIMARY).saveConfig();
        SpawnerPlugin.getInstance().getConfigManager().getAbstractConfig(ConfigManager.ConfigFile.PRIMARY).reloadConfig();
    }
}
