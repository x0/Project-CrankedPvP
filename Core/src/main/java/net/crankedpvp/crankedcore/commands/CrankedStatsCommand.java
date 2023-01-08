package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;

@Command("cstats")
public class CrankedStatsCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void test(final Player player) {
        for(Statistic value : Statistic.values()) {
            player.sendMessage(value.name() + ": " + player.getStatistic(value));
        }
    }
}
