package net.crankedpvp.staff.managers;

import net.crankedpvp.staff.StaffPlugin;
import net.crankedpvp.staff.struct.Report;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import org.bukkit.entity.Player;

import java.util.UUID;

public class ReportManager extends NewSaveLoadManager<UUID, Report> {

    public ReportManager(StaffPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "reports", Report.class);
    }

    public void createReport(Player reporter, Player reported, String reason) {
        super.addToCache(new Report(reporter, reported, reason));
    }

    @Override
    public String serialize(UUID uuid) {
        return uuid.toString();
    }

    @Override
    public UUID deserialize(String s) {
        return UUID.fromString(s);
    }
}
