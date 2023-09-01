package net.crankedpvp.pvptop.data;

import com.massivecraft.factions.Faction;
import net.crankedpvp.pvptop.PvPTopPlugin;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;

public class PvPTopManager extends NewSaveLoadManager<String, FactionData> {

    public PvPTopManager(PvPTopPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data", FactionData.class);
    }

    @Override
    public String serialize(String string) {
        return string;
    }

    @Override
    public String deserialize(String string) {
        return string;
    }

    public void addOrCreate(Faction faction, int points) {

        if(super.containsKey(faction.getId())) {
            FactionData factionData = super.getFromCache(faction.getId());
            factionData.setPoints(factionData.getPoints() + points);
            return;
        }

        super.addToCache(new FactionData(faction.getId(), points));
    }

    public void removeOrCreate(Faction faction, int points) {

        if(super.containsKey(faction.getId())) {
            FactionData factionData = super.getFromCache(faction.getId());
            factionData.setPoints(factionData.getPoints() - points);
            return;
        }

        FactionData factionData = new FactionData(faction.getId(), 0);
        factionData.removePoints(points);
        super.addToCache(factionData);
    }
}
