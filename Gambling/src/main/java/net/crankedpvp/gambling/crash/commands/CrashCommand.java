package net.crankedpvp.gambling.crash.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.CrashAPI;
import net.crankedpvp.gambling.crash.inventory.CrashInventory;
import net.crankedpvp.gambling.crash.inventory.StatsInventory;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Objects;

@Command("crash")
public class CrashCommand extends CommandBase {

    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###.00");

    private final GamblingPlugin plugin;
    public CrashCommand(GamblingPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player)commandSender;
        CrashInventory crashInventory = new CrashInventory(player);
        crashInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("reload")
    @Permission("crash.reload")
    public void reloadCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;
        CrashManager crashManager = plugin.getCrashManager();
        crashManager.getCashedAt().clear();
        crashManager.getPlayersWithCrashInventoryGUIOpen().forEach(HumanEntity::closeInventory);
        crashManager.getPlayersWithCrashInventoryGUIOpen().clear();
        crashManager.getBets().clear();
    }

    @SubCommand("reset")
    @Permission("crash.reset")
    @WrongUsage("/crash reset <player>")
    public void resetCommand(CommandSender commandSender, @Completion("#players")Player player) {
        Player sender = (Player) commandSender;
        if(this.plugin.getCrashManager().getPlayerCrashGraphMap().containsKey(player.getUniqueId())) {
            this.plugin.getCrashManager().getPlayerCrashGraphMap().put(player.getUniqueId(), new CrashGraph(player.getUniqueId(), new ArrayList<>()));
            sender.sendMessage(CC.translate("&cReset crash graph for " + player.getName()));
            sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            return;
        }
        sender.sendMessage(CC.translate("&cThat player does not have a crash graph"));
        sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
    }

    @SubCommand("stats")
    @WrongUsage("/crash stats <player>")
    public void statsCommand(CommandSender commandSender, @Completion("#players")Player player) {
        Player sender = (Player) commandSender;
        if(this.plugin.getCrashManager().getPlayerCrashGraphMap().containsKey(player.getUniqueId())) {
            StatsInventory statsInventory = new StatsInventory(sender, player);
            statsInventory.getUI().open(sender);
            sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            return;
        }
        sender.sendMessage(CC.translate("&cThat player does not have a crash graph"));
        sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
    }

    @SubCommand("bet")
    public void betCommand(CommandSender commandSender, @Optional String string) {
        Player player = (Player) commandSender;

        if(Objects.equals(string, "cancel")) {
            if(!plugin.getCrashManager().hasBetted(player)) {
                player.sendMessage(CC.translate("&cYou have not entered in this round"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }
        }

        if(plugin.getCrashManager().isActive()) {
            player.sendMessage(CC.translate("&cYou cannot enter a bet while the crash game is ongoing"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(plugin.getCrashManager().hasBetted(player)) {
            player.sendMessage(CC.translate("&cYou have already betted this round"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        double bet = Double.parseDouble(string);
        if(!EconomyUtils.hasBalance(player, bet)) {
            player.sendMessage(CC.translate("&cYou do not have sufficient funds for that"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        EconomyUtils.withdrawBalance(player, bet);
        plugin.getCrashManager().getBets().put(player, bet);
        player.sendMessage(CC.translate("&aYou have joined the crash game with $" + bet));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);

        plugin.getCrashManager().getPlayersWithCrashInventoryGUIOpen().forEach(player1 -> updateInventoryWithNewPlayer(player1, player, bet));
        CrashInventory crashInventory = new CrashInventory(player);
        crashInventory.getUI().open(player);

    }

    private void updateInventoryWithNewPlayer(Player updateFor, Player toUpdateWith, double bet) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.SKULL_ITEM, 1, (short) 3,
                "&fPlayer: &a" + toUpdateWith.getName(),
                "&fBet: &a$" + moneyFormat.format(bet)).setSkullOwner(toUpdateWith.getName());
        updateFor.getOpenInventory().getTopInventory().addItem(itemBuilder.colorize().build());

    }
}
