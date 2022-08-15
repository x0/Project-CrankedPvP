package net.crankedpvp.gambling.crash;

import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import net.crankedpvp.gambling.crash.struct.CrashGame;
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


}
