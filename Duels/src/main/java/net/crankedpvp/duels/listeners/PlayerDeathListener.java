package net.crankedpvp.duels.listeners;

import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.collect.struct.CollectType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.struct.DuelMatch;
import net.crankedpvp.duels.struct.DuelSetting;
import net.crankedpvp.duels.struct.DuelTeam;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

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
            Player winner = null;
            DuelTeam losingTeam = null;
            if(duelMatch.getTeamOne().getRemainingPlayersAmount() <= 0) {
                losers.addAll(duelMatch.getTeamOne().getDuelPlayersAsPlayers());
                winners.addAll(duelMatch.getTeamTwo().getDuelPlayersAsPlayers());
                winner = duelMatch.getTeamTwo().getDuelTeamLeader();
                losingTeam = duelMatch.getTeamOne();
            } else if(duelMatch.getTeamTwo().getRemainingPlayersAmount() <= 0) {
                winners.addAll(duelMatch.getTeamOne().getDuelPlayersAsPlayers());
                losers.addAll(duelMatch.getTeamTwo().getDuelPlayersAsPlayers());
                winner = duelMatch.getTeamOne().getDuelTeamLeader();
                losingTeam = duelMatch.getTeamTwo();
            }
            losers.forEach(losingPlayer -> losingPlayer.sendMessage(CC.translate("&cYour team has lost the duel")));
            winners.forEach(winningPlayer -> {
                this.finalise(winningPlayer);
                winningPlayer.sendMessage(CC.translate("&aYour team has won the duel"));
                if(duelMatch.getSettings().get(DuelSetting.RISK_INVENTORY)) {
                    winningPlayer.sendMessage(CC.translate("&aYour team leader has received ALL duel rewards &7(/collect)"));
                } else {
                    winningPlayer.sendMessage(CC.translate("&aYour duel items have been stored in your /collect"));
                }
                giveOwnItemsBack(winningPlayer);
            });

            assert winner != null;
            if(duelMatch.getSettings().get(DuelSetting.RISK_INVENTORY)) {
                giveItemsToWinner(winner, losingTeam);
            } else {
                losers.forEach(loser -> {
                    this.giveOwnItemsBack(loser);
                    loser.sendMessage(CC.translate("&aYour duel items have been stored in your /collect"));
                });
            }
            this.plugin.getDuelManager().getDuelMatches().remove(duelMatch);
        }

        this.finalise(player);
        player.sendMessage(CC.translate("&cYou have been eliminated from the duel"));

    }

    private void finalise(Player player) {
        player.teleport(Bukkit.getWorld("world").getSpawnLocation());
        this.clearInventory(player);
        SoundUtils.tryPlayErrorSound(player);
    }

    private void giveItemsToWinner(Player player, DuelTeam losingTeam) {
        List<ItemStack> items = DuelsAPI.getItemsFromTeam(losingTeam);
        if(items.size() == 0) return;
        CollectPlugin.getInstance().getCollectManager().getOrCreate(player.getUniqueId().toString()).add(new CollectCategory(CollectType.DUEL, items.toArray(new ItemStack[items.size() - 1]), CC.RedB + losingTeam.getDuelTeamLeader().getName() + "'s Duel Teams Items", System.currentTimeMillis()));
    }

    private void giveOwnItemsBack(Player player) {
        List<ItemStack> items = DuelsAPI.getItemsFromPlayer(DuelsAPI.getDuelPlayerByPlayer(player));
        if(items.size() == 0) return;
        CollectPlugin.getInstance().getCollectManager().getOrCreate(player.getUniqueId().toString()).add(new CollectCategory(CollectType.DUEL, items.toArray(new ItemStack[items.size() - 1]), CC.RedB + "Your duel items", System.currentTimeMillis()));
    }

    private void clearInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);
        player.getActivePotionEffects().clear();
        player.setWalkSpeed(0.2F);
    }
}
