package net.crankedpvp.gambling.dice.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.inventory.CrashStatsInventory;
import net.crankedpvp.gambling.dice.DiceAPI;
import net.crankedpvp.gambling.dice.inventory.DiceInventory;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.text.DecimalFormat;

@Command("dice")
@Alias({"bustadice", "dices"})
public class DiceCommand extends CommandBase {

    private static final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    private final GamblingPlugin plugin;
    public DiceCommand(GamblingPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender, @Optional Double bet) {
        Player player = (Player)commandSender;
        if(bet == null) {
            DiceInventory diceInventory = new DiceInventory(player);
            diceInventory.getUI().open(player);
            return;
        }

        DiceInventory diceInventory = new DiceInventory(player, bet);
        diceInventory.getUI().open(player);
    }

    @SubCommand("bet")
    public void betCommand(CommandSender commandSender, Double bet) {
        Player player = (Player)commandSender;
        if(bet == null) {
            DiceInventory diceInventory = new DiceInventory(player);
            diceInventory.getUI().open(player);
            return;
        }

        DiceInventory diceInventory = new DiceInventory(player, bet);
        diceInventory.getUI().open(player);

        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("target")
    @Alias({"multi", "targetmultiplier", "setautopayout", "payout", "autopayout", "tm", "multiplier"})
    public void setAutoPayoutCommand(CommandSender commandSender, Double autoPayout) {
        Player player = (Player) commandSender;
        if(autoPayout < 1) {
            player.sendMessage(CC.translate(DiceAPI.prefix + "&cYou cannot set your target multiplier below 1x"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        plugin.getGambleManager().getGambleUser(player.getUniqueId()).setDiceTargetMultiplier(autoPayout);
        player.sendMessage(CC.translate(DiceAPI.prefix + "&7Your new target multiplier is: " + autoPayout));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    @SubCommand("adminstats")
    @Alias({"as", "adminstats"})
    @Permission("cranked.admin")
    public void adminStatsCommand(CommandSender commandSender) {
        commandSender.sendMessage("Overall Winnings: " + moneyFormat.format(this.plugin.getOverallDiceWinnings()));
        commandSender.sendMessage("Overall Losings: " + moneyFormat.format(this.plugin.getOverallDiceLosings()));
        commandSender.sendMessage("Overall Player Profit: " + moneyFormat.format(this.plugin.getOverallDiceWinnings() - this.plugin.getOverallDiceLosings()));
    }

}