package net.crankedpvp.staff.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Completion;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.staff.StaffPlugin;
import net.crankedpvp.staff.struct.ReportCooldown;
import org.bukkit.entity.Player;

@Command("report")
public class ReportCommand extends CommandBase {

    private final StaffPlugin plugin;

    public ReportCommand(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @WrongUsage("&c/report <player> <reason>")
    public void defaultCommand(Player sender, @Completion("#players")  Player reported, String[] reason) {
        if (CooldownUtils.isCooldownActive(sender, "report_cooldown")) {
            sender.sendMessage(CC.translate("&a&lStaff&8 " + Arrow.arrow() + " &7You are currently on report cooldown for " + CooldownUtils.getFormattedCooldown(sender, "report_cooldown") + "."));
            return;
        }

        this.plugin.getReportManager().createReport(sender, reported, String.join(" ", reason));
        sender.sendMessage(CC.translate("&a&lStaff&8 " + Arrow.arrow() + " &7You have successfully reported &a" + reported.getName() + "&7 for &a" + String.join(" ", reason) + "&7."));
        CooldownUtils.registerCooldown(sender, new ReportCooldown());
    }
}
