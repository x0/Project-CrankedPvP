package net.crankedpvp.showcase.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import org.bukkit.inventory.ItemStack;

import java.util.*;

@Getter
@Setter
public class ShowcasePlayer implements NewKeyToSave<UUID> {

    private UUID uuid;
    private final List<ShowcaseItem> showcaseItems;

    public ShowcasePlayer(UUID uuid) {
        this.uuid = uuid;
        this.showcaseItems = new ArrayList<>();
    }

    @Override
    public UUID getKey() {
        return this.uuid;
    }

    @Override
    public void setKey(UUID uuid) {
        this.uuid = uuid;
    }

    public void addShowcaseItem(ItemStack item) {
        this.showcaseItems.add(new ShowcaseItem(item, System.currentTimeMillis()));
    }

    public void removeShowcaseItem(ShowcaseItem showcaseItem) {
        this.showcaseItems.remove(showcaseItem);
    }
}
