package net.crankedpvp.gambling.crash;

import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import net.crankedpvp.gambling.crash.struct.CrashGame;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import net.crankedpvp.gambling.crash.struct.CrashPlayer;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.Objects;
import java.util.UUID;

public class CrashAPI {

    public static boolean playerHasCrashGUIOpen(Player player) {
        CrashManager crashManager = GamblingPlugin.getInstance().getCrashManager();
        return crashManager.getPlayersWithCrashInventoryGUIOpen().contains(player) && player.getOpenInventory().getTopInventory().getTitle().contains("Crash");
    }

    public static boolean didPlayerWin(Player player, CrashGame crashGame) {
        if(Objects.requireNonNull(getPlayerFromCrashGame(player, crashGame)).getCashout() == null) return false;
        return Objects.requireNonNull(getPlayerFromCrashGame(player, crashGame)).getCashout() <= crashGame.getCrashX();
    }

    public static boolean didPlayerWin(OfflinePlayer player, CrashGame crashGame) {
        if(Objects.requireNonNull(getPlayerFromCrashGame(player, crashGame)).getCashout() == null) return false;
        return Objects.requireNonNull(getPlayerFromCrashGame(player, crashGame)).getCashout() <= crashGame.getCrashX();
    }

    public static boolean didPlayerWin(UUID player, CrashGame crashGame) {
        if(Objects.requireNonNull(getPlayerFromCrashGame(player, crashGame)).getCashout() == null) return false;
        return Objects.requireNonNull(getPlayerFromCrashGame(player, crashGame)).getCashout() <= crashGame.getCrashX();
    }

    public static boolean isPlayerInCrashGame(Player player, CrashGame crashGame) {
        return isPlayerInCrashGame(player.getUniqueId(), crashGame);
    }

    public static boolean isPlayerInCrashGame(OfflinePlayer offlinePlayer, CrashGame crashGame) {
        return isPlayerInCrashGame(offlinePlayer.getUniqueId(), crashGame);
    }

    public static CrashPlayer getPlayerFromCrashGame(Player player, CrashGame crashGame) {
        return getPlayerFromCrashGame(player.getUniqueId(), crashGame);
    }

    public static CrashPlayer getPlayerFromCrashGame(OfflinePlayer player, CrashGame crashGame) {
        return getPlayerFromCrashGame(player.getUniqueId(), crashGame);
    }

    public static boolean isPlayerInCrashGame(UUID uuid, CrashGame crashGame) {
        for(CrashPlayer player : crashGame.getPlayers()) {
            if(Objects.equals(player.getPlayerUUID().toString(), uuid.toString())) {
                return true;
            }
        }
        return false;
    }

    public static CrashPlayer getPlayerFromCrashGame(UUID uuid, CrashGame crashGame) {
        if(!isPlayerInCrashGame(uuid, crashGame)) {
            return new CrashPlayer(uuid, 0D, null, crashGame.getCrashX());
        };

        crashGame.getPlayers().forEach(crashPlayer -> Bukkit.getOfflinePlayer(crashPlayer.getPlayerUUID()).getName());
        for(CrashPlayer crashPlayer : crashGame.getPlayers()) {
            if(Objects.equals(crashPlayer.getPlayerUUID().toString(), uuid.toString())) {
                return crashPlayer;
            }
        }
        return new CrashPlayer(uuid, 0D, null, crashGame.getCrashX());
    }

    public static int getCrashWins(CrashGraph crashGraph) {
        int amountOfWins = 0;
        for(CrashGame crashGame : crashGraph.getCrashGames()) {
            if(getPlayerFromCrashGame(crashGraph.getPlayerUUID(), crashGame).isWinner()) {
                amountOfWins++;
            }
        }
        return amountOfWins;
    }

    public static int getCrashLosses(CrashGraph crashGraph) {
        int amountOfLosses = 0;
        for(CrashGame crashGame : crashGraph.getCrashGames()) {
            if(!getPlayerFromCrashGame(Bukkit.getPlayer(crashGraph.getPlayerUUID()), crashGame).isWinner()) {
                amountOfLosses++;
            }
        }
        return amountOfLosses;
    }

    public static double getCrashWinnings(CrashGraph crashGraph) {
        double amountOfCashWinnings = 0.0D;
        for(CrashGame crashGame : crashGraph.getCrashGames()) {

            CrashPlayer finalCrashPlayer = getPlayerFromCrashGame(crashGraph.getPlayerUUID(), crashGame);

            if(finalCrashPlayer.isWinner())
                amountOfCashWinnings += ((finalCrashPlayer.getMoney() * finalCrashPlayer.getCashout() - finalCrashPlayer.getMoney()));

        }

        return amountOfCashWinnings;
    }

    public static double getCrashLosings(CrashGraph crashGraph) {
        double amountOfCashLosings = 0.0D;
        for(CrashGame crashGame : crashGraph.getCrashGames()) {

            CrashPlayer finalCrashPlayer = getPlayerFromCrashGame(crashGraph.getPlayerUUID(), crashGame);

            if(!finalCrashPlayer.isWinner())
                amountOfCashLosings = amountOfCashLosings + finalCrashPlayer.getMoney();

        }
        return amountOfCashLosings;
    }

    public static double getCrashNetProfit(CrashGraph crashGraph) {
        return getCrashWinnings(crashGraph) - getCrashLosings(crashGraph);
    }
}
