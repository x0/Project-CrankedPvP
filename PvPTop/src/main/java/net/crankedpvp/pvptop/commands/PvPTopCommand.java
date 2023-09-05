package net.crankedpvp.pvptop.commands;

import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Completion;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.pvptop.PvPTopPlugin;
import net.crankedpvp.pvptop.data.FactionData;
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
        player.updateInventory();
    }

    @SubCommand("force")
    public void forceUpdateCommand(final CommandSender commandSender) {
        this.plugin.getUpdateLeaderboardTask().update();
    }

    @SubCommand("add")
    public void addPointsCommand(final CommandSender commandSender, @Completion("#factions") String factionTag, @Completion("#enum") final FactionData.Points points) {
        Faction faction = Factions.getInstance().getByTag(factionTag);
        if(faction == null) {
            commandSender.sendMessage(CC.translate("&cThat is not a faction g"));
            return;
        }
        this.plugin.getPvpTopManager().getOrCreate(faction).addPoint(points);
        commandSender.sendMessage(CC.translate("&aSuccessfully added " + points.getPoints() + " points to " + factionTag));
    }
}
