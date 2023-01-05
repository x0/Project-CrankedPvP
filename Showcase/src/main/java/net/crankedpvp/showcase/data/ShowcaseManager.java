package net.crankedpvp.showcase.data;

import net.crankedpvp.showcase.ShowcasePlugin;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;

import java.util.UUID;

public class ShowcaseManager extends SaveLoadManager<ShowcasePlayer> {

    public ShowcaseManager(ShowcasePlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "/data", ShowcasePlayer.class);
    }

    public ShowcasePlayer getShowcasePlayer(UUID uuid) {
        if (!containsKey(uuid.toString())) {
            ShowcasePlayer showcasePlayer = new ShowcasePlayer(uuid);
            addToCache(showcasePlayer);
        }
        return getFromCache(uuid.toString());
    }
}