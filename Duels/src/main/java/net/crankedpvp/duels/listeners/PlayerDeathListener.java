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

import java.util.ArrayList;
import java.util.List;

public class PlayerDeathListener implements Listener {

    private final DuelsPlugin plugin;
    public PlayerDeathListener(DuelsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void deathEvent(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        final Player player = event.getEntity();
        if(!DuelsAPI.isPlayerInDuel(player)) return;
        final DuelMatch duelMatch = DuelsAPI.getDuelMatchByPlayer(player);
        DuelsAPI.setPlayerDeadInDuel(player);
        event.getDrops().clear();

        List<Player> winners = new ArrayList<>();
        List<Player> losers = new ArrayList<>();

        if(duelMatch.getTeamOne().getRemainingPlayersAmount() <= 0 || duelMatch.getTeamTwo().getRemainingPlayersAmount() <= 0) {
            this.plugin.getDuelManager().getDuelMatches().remove(duelMatch);
            if(duelMatch.getTeamOne().getRemainingPlayersAmount() <= 0) {
                losers.addAll(duelMatch.getTeamOne().getDuelPlayersAsPlayers());
                winners.addAll(duelMatch.getTeamTwo().getDuelPlayersAsPlayers());
            } else if(duelMatch.getTeamTwo().getRemainingPlayersAmount() <= 0) {
                winners.addAll(duelMatch.getTeamOne().getDuelPlayersAsPlayers());
                losers.addAll(duelMatch.getTeamTwo().getDuelPlayersAsPlayers());
            }
            losers.forEach(losingPlayer -> losingPlayer.sendMessage(CC.translate("&cYour team has lost the duel")));
            winners.forEach(winningPlayer -> {
                this.finalise(winningPlayer);
                winningPlayer.sendMessage(CC.translate("&aYour team has won the duel"));
            });
        }

        finalise(player);
        player.sendMessage(CC.translate("&cYou have been eliminated from the duel"));

    }

    private void finalise(Player player) {
        player.teleport(Bukkit.getWorld("world").getSpawnLocation());
        this.clearInventory(player);
        SoundUtils.tryPlayErrorSound(player);
    }

    private void clearInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);
    }
}
