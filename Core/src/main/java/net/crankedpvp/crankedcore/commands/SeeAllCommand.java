package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

@Command("seeall")
public class SeeAllCommand extends CommandBase {

    @Default
    @Permission("*")
    public void seeAllCommand(Player player) {
        List<Player> players = new ArrayList<>(Bukkit.getOnlinePlayers());
        for (Player player1 : players) {
            for (Player player2 : players) {
                player1.showPlayer(player2);
            }
        }
        player.sendMessage("shown all");
    }
}
