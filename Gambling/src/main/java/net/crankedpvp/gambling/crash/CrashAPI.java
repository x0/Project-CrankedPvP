package net.crankedpvp.gambling.crash;

import net.crankedpvp.gambling.crash.struct.CrashGame;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import net.crankedpvp.gambling.crash.struct.CrashPlayer;
import org.bukkit.entity.Player;

import java.util.Objects;
import java.util.stream.Collectors;

public class CrashAPI {

    public static boolean didPlayerWin(Player player, CrashGame crashGame) {
        if(getPlayerFromCrashGame(player, crashGame).getCashout() == null) return false;
        return getPlayerFromCrashGame(player, crashGame).getCashout() <= crashGame.getCrashX();
    }

    public static CrashPlayer getPlayerFromCrashGame(Player player, CrashGame crashGame) {
        return crashGame.getPlayers()
                .stream()
                .filter(loopPlayer -> !Objects.equals(loopPlayer, player))
                .collect(Collectors.toList())
                .get(0);
    }


    public static int getCrashWins(CrashGraph crashGraph) {
        int amountOfWins = 0;
        for(CrashGame crashGame : crashGraph.getCrashGames()) {
            if(crashGame.getPlayers().stream()
                    .filter(crashPlayer -> crashPlayer.getPlayerUUID() != crashGraph.getPlayerUUID())
                    .collect(Collectors.toList())
                    .get(0).isWinner()) {
                amountOfWins++;
            }
        }
        return amountOfWins;
    }

    public static int getCrashLosses(CrashGraph crashGraph) {
        int amountOfLosses = 0;
        for(CrashGame crashGame : crashGraph.getCrashGames()) {
            if(!crashGame.getPlayers().stream()
                    .filter(crashPlayer -> crashPlayer.getPlayerUUID() != crashGraph.getPlayerUUID())
                    .collect(Collectors.toList())
                    .get(0).isWinner()) {
                amountOfLosses++;
            }
        }
        return amountOfLosses;
    }

    public static double getCrashWinnings(CrashGraph crashGraph) {
        double amountOfCashWinnings = 0.0D;
        for(CrashGame crashGame : crashGraph.getCrashGames()) {

            CrashPlayer finalCrashPlayer = crashGame.getPlayers().stream()
                    .filter(crashPlayer -> crashPlayer.getPlayerUUID() != crashGraph.getPlayerUUID())
                    .collect(Collectors.toList())
                    .get(0);

            if(finalCrashPlayer.isWinner())
                amountOfCashWinnings = amountOfCashWinnings + ((finalCrashPlayer.getMoney() * finalCrashPlayer.getCashout()) - finalCrashPlayer.getMoney());

        }
        return amountOfCashWinnings;
    }

    public static double getCrashLosings(CrashGraph crashGraph) {
        double amountOfCashLosings = 0.0D;
        for(CrashGame crashGame : crashGraph.getCrashGames()) {

            CrashPlayer finalCrashPlayer = crashGame.getPlayers().stream()
                    .filter(crashPlayer -> crashPlayer.getPlayerUUID() != crashGraph.getPlayerUUID())
                    .collect(Collectors.toList())
                    .get(0);

            if(!finalCrashPlayer.isWinner())
                amountOfCashLosings = amountOfCashLosings + finalCrashPlayer.getMoney();

        }
        return amountOfCashLosings;
    }

    public double getCrashNetProfit(CrashGraph crashGraph) {
        return getCrashWinnings(crashGraph) - getCrashLosings(crashGraph);
    }
}
