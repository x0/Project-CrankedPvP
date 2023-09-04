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

    public FactionData getOrCreate(Faction faction) {

        if(!faction.isNormal()) return null;

        if(super.containsKey(faction.getId())) {
            return super.getFromCache(faction.getId());
        }

        FactionData factionData = new FactionData(faction.getId());
        super.addToCache(factionData);
        return factionData;
    }


}
