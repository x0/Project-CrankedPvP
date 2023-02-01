package net.crankedpvp.staff.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.staff.StaffPlugin;
import net.crankedpvp.staff.inventories.ReportsGUI;
import org.bukkit.entity.Player;

@Command("reports")
public class ViewReportsCommand extends CommandBase {

    private final StaffPlugin plugin;

    public ViewReportsCommand(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("displayname.Mod")
    public void defaultCommand(Player sender) {
        ReportsGUI reportsGUI = new ReportsGUI();
        reportsGUI.getReportsInventory().open(sender);
    }
}
