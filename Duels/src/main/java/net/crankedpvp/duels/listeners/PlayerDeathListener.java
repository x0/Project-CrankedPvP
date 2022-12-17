package net.crankedpvp.duels.listeners;

import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.collect.struct.CollectType;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.struct.*;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PlayerDeathListener implements Listener {

    private final DecimalFormat decimalFormat = new DecimalFormat("##.00");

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
            DuelTeam winningTeam = null;
            DuelTeam losingTeam = null;
            if(duelMatch.getTeamOne().getRemainingPlayersAmount() <= 0) {
                losers.addAll(duelMatch.getTeamOne().getDuelPlayersAsPlayers());
                winners.addAll(duelMatch.getTeamTwo().getDuelPlayersAsPlayers());
                winningTeam = duelMatch.getTeamTwo();
                losingTeam = duelMatch.getTeamOne();
            } else if(duelMatch.getTeamTwo().getRemainingPlayersAmount() <= 0) {
                winners.addAll(duelMatch.getTeamOne().getDuelPlayersAsPlayers());
                losers.addAll(duelMatch.getTeamTwo().getDuelPlayersAsPlayers());
                winningTeam = duelMatch.getTeamOne();
                losingTeam = duelMatch.getTeamTwo();
            }
            assert winningTeam != null;
            sendDuelEndMessage(winningTeam, losingTeam);
            winners.forEach(winningPlayer -> {
                this.finalise(winningPlayer);
                if(duelMatch.getSettings().get(DuelSetting.RISK_INVENTORY)) {
                    winningPlayer.sendMessage(CC.translate(DuelManager.prefix + "&aYour team leader has received ALL duel rewards &7(/collect)"));
                } else {
                    winningPlayer.sendMessage(CC.translate(DuelManager.prefix + "&aYour duel items have been stored in your /collect"));
                }
                giveOwnItemsBack(winningPlayer);
            });

            if(duelMatch.getSettings().get(DuelSetting.RISK_INVENTORY)) {
                giveItemsToWinner(winningTeam.getDuelTeamLeader(), losingTeam);
            } else {
                losers.forEach(loser -> {
                    this.giveOwnItemsBack(loser);
                    loser.sendMessage(CC.translate(DuelManager.prefix + "&aYour duel items have been stored in your /collect"));
                });
            }
            this.plugin.getDuelManager().getDuelMatches().remove(duelMatch);
        }

        this.finalise(player);
        player.sendMessage(CC.translate(DuelManager.prefix + "&cYou have been eliminated from the duel"));

    }

    private void sendDuelEndMessage(DuelTeam winners, DuelTeam losers) {
        List<Player> players = new ArrayList<>();
        players.addAll(winners.getDuelPlayersAsPlayers());
        players.addAll(losers.getDuelPlayersAsPlayers());

        Bukkit.broadcastMessage(CC.translate(DuelManager.prefix + "&4" + winners.getDuelTeamLeader().getName() + "'s &cTeam has beaten &4" + losers.getDuelTeamLeader().getName() + "'s &cteam in a duel"));

        players.forEach(player -> {
            double overAllDmgWinners = 0;
            double overAllDmgLosers = 0;
            int overAllHitsWinners = 0;
            int overAllHitsLosers = 0;
            player.sendMessage(CC.translate("&4&lWinning Team &8➥ &c" + winners.getDuelPlayersAsPlayers().stream().map(HumanEntity::getName).collect(Collectors.joining(", "))));
            for(DuelPlayer duelPlayer : winners.getDuelPlayersAsDuelPlayers()) {
                overAllDmgWinners += duelPlayer.getDamageSent();
                overAllHitsWinners += duelPlayer.getHitsSent();
            }
            player.sendMessage(CC.translate("&cOutgoing Hits: &f" + this.decimalFormat.format(overAllHitsWinners)));
            player.sendMessage(CC.translate("&cOutgoing Damage: &f" + this.decimalFormat.format(overAllDmgWinners)));
            player.sendMessage("");
            player.sendMessage(CC.translate("&4&lLosing Team &8➥ &c" + losers.getDuelPlayersAsPlayers().stream().map(HumanEntity::getName).collect(Collectors.joining(", "))));
            for(DuelPlayer duelPlayer : losers.getDuelPlayersAsDuelPlayers()) {
                overAllDmgLosers += duelPlayer.getDamageSent();
                overAllHitsLosers += duelPlayer.getHitsSent();
            }
            player.sendMessage(CC.translate("&cOutgoing Hits: &f" + this.decimalFormat.format(overAllHitsLosers)));
            player.sendMessage(CC.translate("&cOutgoing Damage: &f" + this.decimalFormat.format(overAllDmgLosers)));
            /*
            for(DuelPlayer duelPlayer : winners.getDuelPlayersAsDuelPlayers()) {
                overAllDmgWinners += duelPlayer.getDamageSent();
                overAllHitsWinners += duelPlayer.getHitsSent();
                player.sendMessage(CC.translate("&4&l* &4" + Bukkit.getPlayer(duelPlayer.getPlayerUUID()).getName()));
                player.sendMessage(CC.translate("&cOutgoing Hits: &f" + this.decimalFormat.format(duelPlayer.getHitsSent())));
                player.sendMessage(CC.translate("&cOutgoing Damage: &f" + this.decimalFormat.format(duelPlayer.getDamageSent())));
                player.sendMessage(CC.translate("&cAverage Damage / Hit: &f" + this.decimalFormat.format(duelPlayer.getAverageDamage())));
            }
            if(winners.getAmountOfPlayers() > 1) player.sendMessage(CC.translate("&7Team Overall Damage: " + this.decimalFormat.format(overAllDmgWinners)));
            if(winners.getAmountOfPlayers() > 1) player.sendMessage(CC.translate("&7Team Overall Hits: " + this.decimalFormat.format(overAllHitsWinners)));
            player.sendMessage("");
            player.sendMessage(CC.translate("&4&lLosing Team"));
            for(DuelPlayer duelPlayer : losers.getDuelPlayersAsDuelPlayers()) {
                overAllDmgLosers += duelPlayer.getDamageSent();
                overAllHitsLosers += duelPlayer.getHitsSent();
                player.sendMessage(CC.translate("&4&l* &4" + Bukkit.getPlayer(duelPlayer.getPlayerUUID()).getName()));
                player.sendMessage(CC.translate("&cOutgoing Hits: &f" + this.decimalFormat.format(duelPlayer.getHitsSent())));
                player.sendMessage(CC.translate("&cOutgoing Damage: &f" + this.decimalFormat.format(duelPlayer.getDamageSent())));
                player.sendMessage(CC.translate("&cAverage Damage / Hit: &f" + this.decimalFormat.format(duelPlayer.getAverageDamage())));
            }
            if(losers.getAmountOfPlayers() > 1) player.sendMessage(CC.translate("&7Team Overall Damage: " + this.decimalFormat.format(overAllDmgLosers)));
            if(losers.getAmountOfPlayers() > 1) player.sendMessage(CC.translate("&7Team Overall Hits: " + this.decimalFormat.format(overAllHitsLosers)));

             */
        });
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
        List<ItemStack> items = DuelsAPI.getItemsFromPlayer(Objects.requireNonNull(DuelsAPI.getDuelPlayerByPlayer(player)));
        if(items.size() == 0) return;
        CollectPlugin.getInstance().getCollectManager().getOrCreate(player.getUniqueId().toString()).add(new CollectCategory(CollectType.DUEL, items.toArray(new ItemStack[items.size() - 1]), CC.RedB + "Your duel items", System.currentTimeMillis()));
    }

    private void clearInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);
        CrankedEnchantsAPI.clearEnchantsFromCache(player);
        PotionEffectUtils.clearPlayerEffects(player);
        CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(player.getUniqueId()).getPotionCacheMap().clear();
        player.getActivePotionEffects().clear();
        player.setWalkSpeed(0.2F);
    }
}
