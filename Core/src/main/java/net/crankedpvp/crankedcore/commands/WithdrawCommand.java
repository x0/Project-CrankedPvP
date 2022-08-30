package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.utils.ExpBottleAPI;
import net.crankedpvp.crankedcore.utils.MoneyNotesAPI;
import net.crankedpvp.crankedutils.utils.*;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("withdraw")
@Alias({"w", "note", "banknote"})
public class WithdrawCommand extends CommandBase {
    private final int MAX_WITHDRAW = 1000000000;
    private final int MIN_WITHDRAW = 10000;

    @Default
    public void onDefault(CommandSender sender, @Optional String amount) {
        Player p = (Player) sender;
        if (amount == null) {
            for (String line : Language.NOTE_HELP.getValuesAsList()) {
                p.sendMessage(CC.translate(line));
            }
            return;
        }
        if (amount.contains(".") || amount.contains(",")) {
            Language.WITHDRAW_DECIMAL.send(p);
            return;
        }

        int amountInt;
        try {
            amountInt = Integer.parseInt(amount);
        } catch (NumberFormatException e) {
            amountInt = (int) NumberUtils.getValueFromFormat(amount);

        }



        withdrawMoney(p, amountInt);


    }


    @SubCommand("all")
    public void onNoteString(CommandSender sender) {
        Player p = (Player) sender;
        int amount = (int) EconomyUtils.getBalance(p);
        withdrawMoney(p, amount);
    }


    public void withdrawMoney(Player p, int amount) {
        if (amount < MIN_WITHDRAW) {
            p.sendMessage(ChatColor.RED + "You must withdraw at least $" + NumberUtils.formatMoney(MIN_WITHDRAW) + " per bank note.");
            return;
        }
        if (amount > MAX_WITHDRAW) {
            p.sendMessage(ChatColor.RED + "You can only withdraw a max of $" + NumberUtils.formatMoney(MAX_WITHDRAW) + " per bank note.");
            return;
        }

        if (!EconomyUtils.hasBalance(p, amount)) {
            Language.NOTE_NOT_ENOUGH.send(p);
            return;
        }
        EconomyUtils.withdrawBalance(p, amount);
        p.sendMessage(CC.translate(Language.NOTE_WITHDRAW.getMessage().replace("%amount%", NumberUtils.formatMoney(amount))));
        p.playSound(p.getLocation(), Sound.ENDERDRAGON_WINGS, 1.0f, 0.1f);
        PlayerUtils.giveOrDropProtectedItem(p, MoneyNotesAPI.getNote(amount, p), 60);
    }
}