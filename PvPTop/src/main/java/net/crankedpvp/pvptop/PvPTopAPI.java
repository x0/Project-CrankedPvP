package net.crankedpvp.pvptop;

import com.massivecraft.factions.Faction;

public class PvPTopAPI {

    public static void addPoints(Faction faction, int amount) {
        PvPTopPlugin.getInstance().getPvpTopManager().addOrCreate(faction, amount);
    }

    public static void removePoints(Faction faction, int amount) {
        PvPTopPlugin.getInstance().getPvpTopManager().removeOrCreate(faction, amount);
    }

    /*
    public static void addPoints(Faction faction) {
        UpdateFactionPointsEvent updateFactionPointsEvent = new UpdateFactionPointsEvent(faction, 1, 1);
        updateFactionPointsEvent.callEvent();
    }

     */
}
