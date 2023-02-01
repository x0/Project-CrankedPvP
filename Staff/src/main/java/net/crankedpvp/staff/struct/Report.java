package net.crankedpvp.staff.struct;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import org.bukkit.entity.Player;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class Report implements NewKeyToSave<UUID> {

    private UUID ReportID;
    private String reason;
    private UUID reporter;
    private UUID reported;
    private LocalDateTime dateTimeOfReport;

    public Report(Player reporter, Player reported, String reason) {
        this.reporter = reporter.getUniqueId();
        this.reported = reported.getUniqueId();
        this.reason = reason;

        this.dateTimeOfReport = LocalDateTime.now();
        this.ReportID = UUID.randomUUID();
    }


    @Override
    public UUID getKey() {
        return this.ReportID;
    }

    @Override
    public void setKey(UUID uuid) {
        this.ReportID = uuid;
    }
}
