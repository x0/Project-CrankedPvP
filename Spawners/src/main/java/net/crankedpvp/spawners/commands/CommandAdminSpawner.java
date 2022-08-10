package net.crankedpvp.spawners.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.spawners.SpawnerPlugin;
import org.bukkit.command.CommandSender;

@Command("aspawner")
@Alias("as")
public class CommandAdminSpawner extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void onReload(CommandSender sender) {
        SpawnerPlugin.getInstance().getConfigManager().reloadFiles();

        sender.sendMessage(CC.translate("&aReload Config files..."));
    }
}
