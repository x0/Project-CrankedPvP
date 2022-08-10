package net.crankedpvp.combatlog.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.combatlog.CombatlogPlugin;
import net.crankedpvp.combatlog.language.Language;
import org.bukkit.entity.Player;

@Command("cl")
public class AdminCombatCommand extends CommandBase {
    @SubCommand("reload")
    @WrongUsage("&cUsage: /cl reload")
    @Permission("cranked.admin")
    public void reloadCommand(Player sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        CombatlogPlugin.getInstance().getLanguageHandler().load();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }
}
