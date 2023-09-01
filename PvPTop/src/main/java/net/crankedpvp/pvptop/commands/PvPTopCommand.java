package net.crankedpvp.pvptop.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.pvptop.PvPTopPlugin;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("pvptop")
public class PvPTopCommand extends CommandBase {

    private final PvPTopPlugin plugin;
    public PvPTopCommand(PvPTopPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        this.plugin.getPvPTopInventory().getUI().open(player);
    }

    @SubCommand("addpoints")
    public void addPointsCommand(final CommandSender commandSender, String factionTag, Integer amount) {
        this.plugin.getPvpTopManager().addOrCreate(FactionUtils.getFactionByTag(factionTag), amount);
        commandSender.sendMessage(CC.translate("added " + amount + " points to " + factionTag));
    }

    @SubCommand("force")
    public void forceUpdateCommand(final CommandSender commandSender) {
        this.plugin.getUpdateLeaderboardTask().update();
    }

}
