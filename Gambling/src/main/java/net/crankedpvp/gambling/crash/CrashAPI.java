package net.crankedpvp.gambling.crash;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.inventory.CrashInventory;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import net.crankedpvp.gambling.crash.struct.CrashGame;
import net.crankedpvp.gambling.crash.struct.CrashPlayer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

public class CrashAPI {

    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    public static List<Player> getFixedCrashOpenInventoryList() {
        CrashManager crashManager = GamblingPlugin.getInstance().getCrashManager();
        List<Player> players = new ArrayList<>();
        crashManager.getPlayersWithCrashInventoryGUIOpen().forEach(player -> {
            if(playerHasCrashGUIOpen(player)) players.add(player);
        });
        List<Player> finals = players.stream().distinct().collect(Collectors.toList());
        crashManager.setPlayersWithCrashInventoryGUIOpen(finals);
        return finals;
    }

    public static boolean playerHasCrashGUIOpen(Player player) {
        CrashManager crashManager = GamblingPlugin.getInstance().getCrashManager();
        if(crashManager.getPlayersWithCrashInventoryGUIOpen().contains(player)) {
            if(!player.getOpenInventory().getTopInventory().getTitle().contains("Crash")) {
                crashManager.getPlayersWithCrashInventoryGUIOpen().remove(player);
                return false;
            }
            return true;
        }
        return false;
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


    public static void tryBet(Player player, double bet) {

        if(bet < 100) {
            player.sendMessage(CC.translate("&cYou cannot bet less than $100"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        GamblingPlugin plugin = GamblingPlugin.getInstance();
        if(plugin.getCrashManager().hasBetted(player) || plugin.getCrashManager().getWaitingToJoinCrash().containsKey(player)) {
            player.sendMessage(CC.translate("&cYou have already betted for that round"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(plugin.getCrashManager().isActive()) {
            plugin.getCrashManager().getWaitingToJoinCrash().put(player, bet);
            player.sendMessage(CC.translate("&aYou will be entered into next game if you have enough money"));
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            return;
        }

        if(!EconomyUtils.hasBalance(player, bet)) {
            player.sendMessage(CC.translate("&cYou do not have sufficient funds for that"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        EconomyUtils.withdrawBalance(player, bet);
        CrashManager crashManager = plugin.getCrashManager();
        crashManager.getBets().put(player, bet);
        crashManager.getLastBets().put(player, bet);
        player.sendMessage(CC.translate("&aYou have joined the crash game with $" + moneyFormat.format(bet)));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);

        CrashInventory crashInventory = new CrashInventory(player);
        crashInventory.getUI().open(player);

        List<Player> playersWithCrashGUIOpen = new ArrayList<>();
        crashManager.getBets().keySet().forEach(bettedPlayer -> {
            if(CrashAPI.playerHasCrashGUIOpen(bettedPlayer)) playersWithCrashGUIOpen.add(bettedPlayer);
        });

        playersWithCrashGUIOpen.remove(player);

        plugin.getServer().getScheduler().runTaskLater(plugin, () -> playersWithCrashGUIOpen.forEach(loopPlayer -> {
            if(CrashAPI.playerHasCrashGUIOpen(loopPlayer)) updateInventoryWithNewPlayer(loopPlayer, player, bet);
        }), 1L);

        plugin.setOverallCrashLosings(Math.round(plugin.getOverallCrashLosings() + bet));



    }

    private static void updateInventoryWithNewPlayer(Player updateFor, Player toUpdateWith, double bet) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.SKULL_ITEM, 1, (short) 3,
                "&fPlayer: &a" + toUpdateWith.getName(),
                "&fBet: &a$" + moneyFormat.format(bet)).setSkullOwner(toUpdateWith.getName());
        updateFor.getOpenInventory().getTopInventory().addItem(itemBuilder.colorize().build());

    }
}
