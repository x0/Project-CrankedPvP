package net.crankedpvp.gambling.mines.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.bombs.inventory.BombsDifficultySelectionInventory;
import net.crankedpvp.gambling.bombs.inventory.BombsInformationInventory;
import net.crankedpvp.gambling.mines.inventory.MinesDifficultySelectionInventory;
import net.crankedpvp.gambling.mines.inventory.MinesInformationInventory;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("mines")
public class MinesCommand extends CommandBase {

    private final GamblingPlugin plugin;
    public MinesCommand(GamblingPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender, @Optional Double bet) {
        Player player = (Player) commandSender;
        if(bet == null) {
            MinesInformationInventory minesInformationInventory = new MinesInformationInventory(player);
            minesInformationInventory.getUI().open(player);
            player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
            return;
        }

        if(bet < 1) {
            player.sendMessage(CC.translate("&cBet cannot be less than $1"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(EconomyUtils.hasBalance(player, bet)) {
            EconomyUtils.withdrawBalance(player, bet);
            MinesDifficultySelectionInventory minesDifficultySelectionInventory = new MinesDifficultySelectionInventory(player, bet);
            minesDifficultySelectionInventory.getUI().open(player);
            return;
        }

        player.sendMessage(CC.translate("&cYou cannot afford this bet"));
        player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
    }
}
