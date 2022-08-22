package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.utils.ExpBottleAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("xpbottle")
@Alias("expbottle")
public class ExpBottleCommand extends CommandBase {

    @Default
    public void onDefault(CommandSender sender, @Optional String amount) {
        Player p = (Player) sender;
        if (amount == null) {
            for (String line : Language.EXP_BOTTLE_HELP.getValuesAsList()) {
                p.sendMessage(CC.translate(line));
            }
            return;
        }
        if (amount.contains(".")) {
            Language.WITHDRAW_DECIMAL.send(p);
            return;
        }

        int amountInt;
        try {
            amountInt = Integer.parseInt(amount);
        } catch (NumberFormatException e) {
            amountInt = (int) NumberUtils.getValueFromFormat(amount);

        }


        withdrawExp(p, amountInt);


    }


    @SubCommand("all")
    public void onExpBottleString(CommandSender sender) {
        Player p = (Player) sender;
        int amount = p.getTotalExperience();
        withdrawExp(p, amount);
    }


    public void withdrawExp(Player p, int amount) {
        if (amount < 25) {
            p.sendMessage(ChatColor.RED + "You must withdraw at least 25XP points per bottle.");
            return;
        }
        float currentXp = p.getTotalExperience();
        if (currentXp < amount) {
            Language.EXP_BOTTLE_NOT_ENOUGH.send(p);
            return;
        }
        XPUtils.removeExperience(p, amount);
        p.sendMessage(CC.translate(Language.EXP_BOTTLE_WITHDRAW.getMessage().replace("%amount%", NumberUtils.formatMoney(amount))));
        p.playSound(p.getLocation(), Sound.ORB_PICKUP, 1.0f, 0.2f);
        PlayerUtils.giveOrDropProtectedItem(p, ExpBottleAPI.getXpBottle(amount, p), 60);
    }
}