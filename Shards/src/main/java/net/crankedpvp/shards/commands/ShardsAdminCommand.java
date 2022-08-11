package net.crankedpvp.shards.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.language.Language;
import org.bukkit.command.CommandSender;

@Command("ashards")
@Alias("ashard")
public class ShardsAdminCommand extends CommandBase {

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void onReload(CommandSender sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        ShardsPlugin.getInstance().getLanguageHandler().load();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }
}
