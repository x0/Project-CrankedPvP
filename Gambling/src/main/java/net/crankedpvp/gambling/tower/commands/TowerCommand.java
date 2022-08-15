package net.crankedpvp.gambling.tower.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.mines.inventory.MinesDifficultySelectionInventory;
import net.crankedpvp.gambling.mines.inventory.MinesInformationInventory;
import net.crankedpvp.gambling.tower.inventory.TowerDifficultySelectionInventory;
import net.crankedpvp.gambling.tower.inventory.TowerInformationInventory;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("tower")
@Alias("towers")
public class TowerCommand extends CommandBase {

    private final GamblingPlugin plugin;
    public TowerCommand(GamblingPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender, @Optional Double bet) {
        Player player = (Player) commandSender;
        if(bet == null) {
            TowerInformationInventory towerInformationInventory = new TowerInformationInventory(player);
            towerInformationInventory.getUI().open(player);
            player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
            return;
        }

        if(bet < 1) {
            player.sendMessage(CC.translate("&cBet cannot be less than $1"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(EconomyUtils.hasBalance(player, bet)) {
            TowerDifficultySelectionInventory towerDifficultySelectionInventory = new TowerDifficultySelectionInventory(player, bet);
            towerDifficultySelectionInventory.getUI().open(player);
            return;
        }

        player.sendMessage(CC.translate("&cYou cannot afford this bet"));
        player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
    }


}
