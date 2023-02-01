package net.crankedpvp.staff.struct;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class ReportCooldown extends CurrentCooldown {

    public ReportCooldown() {
        super("report_cooldown", 60);
    }
}
