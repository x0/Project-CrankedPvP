package net.crankedpvp.factionlogs.utils;


import com.massivecraft.factions.Faction;
import net.crankedpvp.factionlogs.FactionLogsPlugin;
import net.crankedpvp.factionlogs.enums.LogType;
import net.crankedpvp.factionlogs.struct.FactionLog;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FactionsLogsAPI {

    public static void log(Faction faction, FactionLog factionLog) {
        try {
            FactionLogsPlugin.getInstance().getLogManager().log(faction.getId(), factionLog);
        } catch (NullPointerException ignored) {

        }
    }

    public static void log(String id, FactionLog factionLog) {
        FactionLogsPlugin.getInstance().getLogManager().log(id, factionLog);
    }

    public static List<FactionLog> getFactionLogs(String id, LogType logType) {
        if (!FactionLogsPlugin.getInstance().getLogManager().getFactionLogManager(id).getFactionLogs().containsKey(logType)) {
            FactionLogsPlugin.getInstance().getLogManager().getFactionLogManager(id).getFactionLogs().put(logType, new ArrayList<>());
        }
        return FactionLogsPlugin.getInstance().getLogManager().getFactionLogManager(id).getFactionLogs().get(logType);
    }

    public static List<FactionLog> getFactionLogs(Faction faction, LogType logType) {
        if (!FactionLogsPlugin.getInstance().getLogManager().getFactionLogManager(faction.getId()).getFactionLogs().containsKey(logType)) {
            FactionLogsPlugin.getInstance().getLogManager().getFactionLogManager(faction.getId()).getFactionLogs().put(logType, new ArrayList<>());
        }

        return FactionLogsPlugin.getInstance().getLogManager().getFactionLogManager(faction.getId()).getFactionLogs().get(logType);
    }

    public static Map<LogType, List<FactionLog>> getFactionLogs(Faction faction) {
        return FactionLogsPlugin.getInstance().getLogManager().getFactionLogManager(faction.getId()).getFactionLogs();
    }

    public static boolean hasEmptyLog(Faction faction) {
        return FactionLogsPlugin.getInstance().getLogManager().getFactionLogManager(faction.getId()) == null;
    }


}
