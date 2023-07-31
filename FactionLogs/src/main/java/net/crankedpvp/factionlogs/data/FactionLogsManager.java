package net.crankedpvp.factionlogs.data;

import net.crankedpvp.factionlogs.FactionLogsPlugin;
import net.crankedpvp.storageutils.utils.SaveLoadManager;

public class FactionLogsManager extends SaveLoadManager<FactionLogsData> {

    public FactionLogsManager() {
        super(FactionLogsPlugin.getInstance(), FactionLogsPlugin.getInstance().getGson(), "data/", FactionLogsData.class);
    }

    public FactionLogsData getFactionLogsData(String factionId) {
        if (!super.containsKey(factionId)) {
            FactionLogsData factionLogsData = new FactionLogsData(factionId);
            addToCache(factionLogsData);
        }
        return getFromCache(factionId);
    }
}
