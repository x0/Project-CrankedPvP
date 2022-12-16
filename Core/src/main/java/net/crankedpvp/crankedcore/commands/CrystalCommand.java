package net.crankedpvp.crankedcore.commands;

import net.crankedpvp.crankedutils.utils.CC;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.struct.crystals.CrystalItem;
import net.crankedpvp.crankedcore.struct.crystals.EnchantEnum;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("crystal")
public class CrystalCommand extends CommandBase {

    @Default
    @WrongUsage("&cUsage: /crystal <enchant> <level> [player]")
    @Permission("cranked.admin")
    public void onCommand(CommandSender sender, @Completion("#enum") EnchantEnum enchant, @Completion("#range:1-9") Integer level, @Optional @Completion("#players") Player player) {

        if (level > enchant.getMaxLevel()) {
            sender.sendMessage(CC.translate("&c&lWARNING &cyou redeemed a crystal above the max level"));
        }

        if (player != null) {
            player.getInventory().addItem(CrystalItem.createCrystal(enchant, level));
            return;
        }

        if (sender instanceof Player) {
            ((Player) sender).getInventory().addItem(CrystalItem.createCrystal(enchant, level));
        }
    }
}
