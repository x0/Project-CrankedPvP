package net.crankedpvp.spawners.struct.ftop;

import com.google.common.collect.Maps;
import net.crankedpvp.spawners.data.ftop.FactionData;

import java.util.Map;

public class FactionCache {
    private static Map<Integer, FactionData> factions = Maps.newHashMap();

    public static Map<Integer, FactionData> getData() {
        return factions;
    }

    public static void setFactionData(Map<Integer, FactionData> factions) {
        FactionCache.factions = factions;
    }
}
