package net.crankedpvp.lootboxes.struct;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import org.apache.commons.lang.Validate;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class LootboxRegister {
    private final CrankedLootboxes plugin;

    private final Map<String, Lootbox> lootboxes;

    public LootboxRegister(CrankedLootboxes plugin) {
        this.lootboxes = Maps.newConcurrentMap();
        this.plugin = plugin;
    }

    public Map<String, Lootbox> getLootboxes() {
        return this.lootboxes;
    }

    @Getter @Setter
    private Lootbox weeklyLootbox;


    public void register(Lootbox lootbox) {
        try {
            this.lootboxes.put(lootbox.getId(), lootbox);
            this.plugin.getLogger().info("Successfully registered lootbox: " + lootbox.getId());
        } catch (Exception var3) {
            System.err.println("&8(&c!&8) Failed to register lootbox, " + lootbox.getId());
        }
    }

    public boolean isLootbox(String name) {
        return (getLootbox(name) != null);
    }

    public Lootbox getLootbox(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        return this.lootboxes.get(name);
    }

    public void clearLootboxMap() {
        this.lootboxes.clear();
    }

    public void removeLootbox(String lootbox) {
        this.lootboxes.remove(lootbox);
    }

    public Collection<Lootbox> getLootboxObjects() {
        return Collections.unmodifiableCollection(this.lootboxes.values());
    }

    public Lootbox select(Collection<Lootbox> lootboxCollection) {
        return (lootboxCollection.size() > 0) ? ImmutableList.copyOf(lootboxCollection).get(ThreadLocalRandom.current().nextInt(lootboxCollection.size())) : null;
    }


}
