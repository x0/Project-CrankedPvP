package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import org.bukkit.entity.Player;

@Command("cc")
public class AdminCoreCommand extends CommandBase {
    @SubCommand("reload")
    @WrongUsage("&cUsage: /cc reload")
    @Permission("cranked.admin")
    public void reloadCommand(Player sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        CrankedCore.getInstance().getLanguageHandler().load();
        CrankedCore.getInstance().getAutoBroadcastTask().reload();
        CrankedCore.getInstance().getCommandBlockerManager().reloadConfig(CrankedCore.getInstance());


        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }
}
