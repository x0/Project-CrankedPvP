package net.crankedpvp.monthlycrates.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.monthlycrates.MonthlyCratesPlugin;
import net.crankedpvp.monthlycrates.inventory.MonthlyCrateInventory;
import net.crankedpvp.monthlycrates.managers.MonthlyCrateManager;
import org.bukkit.entity.Player;

import java.util.UUID;

@Command("viewcrateopen")
public class ViewCrateOpenCommand extends CommandBase {

    private final MonthlyCratesPlugin plugin;
    public ViewCrateOpenCommand(MonthlyCratesPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player, String crateID) {
        MonthlyCrateManager monthlyCrateManager = this.plugin.getMonthlyCrateManager();
        if(!monthlyCrateManager.getMonthlyCrateBeingOpened().containsKey(UUID.fromString(crateID))) return;

        MonthlyCrateInventory monthlyCrateInventory = monthlyCrateManager.getMonthlyCrateBeingOpened().get(UUID.fromString(crateID));
        if(!monthlyCrateInventory.isActive()) {
            player.sendMessage(CC.translate("&d&lMonthly Crates &8" + Arrow.arrow() + " &eThat monthly crate has finished opened"));
            SoundUtils.tryPlayErrorSound(player);
            return;
        }
        monthlyCrateManager.getMonthlyCrateBeingOpened().get(UUID.fromString(crateID)).getUI().open(player);
    }
}
