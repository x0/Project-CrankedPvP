package net.crankedpvp.showcase.data;

import lombok.Getter;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.inventory.ItemStack;

import java.util.*;

@Getter
public class ShowcasePlayer implements KeyToSave {
    private UUID uuid;
    private final List<ShowcaseItem> showcaseItems;
    public ShowcasePlayer(UUID uuid) {
        this.uuid = uuid;
        this.showcaseItems = new ArrayList<>();
    }

    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String s) {
        this.uuid = UUID.fromString(s);
    }

    public void addShowcaseItem(ItemStack item) {
        this.showcaseItems.add(new ShowcaseItem(item, System.currentTimeMillis()));
    }

    public void removeShowcaseItem(ShowcaseItem showcaseItem) {
        this.showcaseItems.remove(showcaseItem);
    }
}
