package net.crankedpvp.factionlogs.utils;


import com.massivecraft.factions.Faction;
import net.crankedpvp.factionlogs.FactionLogsPlugin;
import net.crankedpvp.factionlogs.enums.LogType;
import net.crankedpvp.factionlogs.struct.FactionLog;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class FactionsLogsAPI {
    public static void log(Faction faction, FactionLog factionLog) {
        try {
            FactionLogsPlugin.getInstance().getLogManager().getFactionLogsData(faction.getId()).addFactionLog(factionLog);
        } catch (NullPointerException exception) {
            exception.printStackTrace();
        }
    }

    public static void log(String id, FactionLog factionLog) {
        try {
            FactionLogsPlugin.getInstance().getLogManager().getFactionLogsData(id).addFactionLog(factionLog);
        } catch (NullPointerException exception) {
            exception.printStackTrace();
        }    }

    public static List<FactionLog> getFactionLogs(String id, LogType logType) {
        if (FactionLogsPlugin.getInstance().getLogManager().getFactionLogsData(id).getLogs().containsKey(logType)) {
            return FactionLogsPlugin.getInstance().getLogManager().getFactionLogsData(id).getLogs().get(logType);
        }
        return Collections.emptyList();
    }

    public static List<FactionLog> getFactionLogs(Faction faction, LogType logType) {
        if (FactionLogsPlugin.getInstance().getLogManager().getFactionLogsData(faction.getId()).getLogs().containsKey(logType)) {
            return FactionLogsPlugin.getInstance().getLogManager().getFactionLogsData(faction.getId()).getLogs().get(logType);
        }
        return Collections.emptyList();

    }

    public static Map<LogType, List<FactionLog>> getFactionLogs(Faction faction) {
        return FactionLogsPlugin.getInstance().getLogManager().getFactionLogsData(faction.getId()).getLogs();
    }

    public static boolean hasEmptyLog(Faction faction) {
        return FactionLogsPlugin.getInstance().getLogManager().getFactionLogsData(faction.getId()).getLogs().isEmpty();
    }


}
