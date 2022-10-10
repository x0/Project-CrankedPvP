package net.crankedpvp.duels.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.struct.DuelMatch;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeathListener implements Listener {

    private final DuelsPlugin plugin;
    public PlayerDeathListener(DuelsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void deathEvent(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        Player player = event.getEntity();

        if(!DuelsAPI.isPlayerInDuel(player)) return;

        DuelMatch duelMatch = DuelsAPI.getDuelMatchByPlayer(player);
        DuelsAPI.setPlayerDeadInDuel(player);

        if(duelMatch.getTeamOne().getRemainingPlayersAmount() <= 0) {

            duelMatch.getTeamOne().getDuelPlayersAsPlayers().forEach(loopPlayer -> {
                loopPlayer.teleport(Bukkit.getWorld("world").getSpawnLocation());
                loopPlayer.getInventory().clear();
                SoundUtils.tryPlayErrorSound(loopPlayer);
                loopPlayer.sendMessage(CC.translate("&cYour entire team has been eliminated"));
            });

            duelMatch.getTeamTwo().getDuelPlayersAsPlayers().forEach(loopPlayer -> {
                loopPlayer.teleport(Bukkit.getWorld("world").getSpawnLocation());
                loopPlayer.getInventory().clear();
                SoundUtils.tryPlayErrorSound(loopPlayer);
                loopPlayer.sendMessage(CC.translate("&aYour team has won the duel"));
            });

        } else if(duelMatch.getTeamTwo().getRemainingPlayersAmount() <= 0) {

            duelMatch.getTeamTwo().getDuelPlayersAsPlayers().forEach(loopPlayer -> {
                loopPlayer.teleport(Bukkit.getWorld("world").getSpawnLocation());
                loopPlayer.getInventory().clear();
                SoundUtils.tryPlayErrorSound(loopPlayer);
                loopPlayer.sendMessage(CC.translate("&cYour entire team has been eliminated"));
            });

            duelMatch.getTeamOne().getDuelPlayersAsPlayers().forEach(loopPlayer -> {
                loopPlayer.teleport(Bukkit.getWorld("world").getSpawnLocation());
                loopPlayer.getInventory().clear();
                SoundUtils.tryPlayErrorSound(loopPlayer);
                loopPlayer.sendMessage(CC.translate("&aYour team has won the duel"));
            });

        } else {
            player.teleport(Bukkit.getWorld("world").getSpawnLocation());
            player.getInventory().clear();
            SoundUtils.tryPlayErrorSound(player);
            player.sendMessage(CC.translate("&cYou have been eliminated from the duel"));
        }
    }
}
