package net.crankedpvp.lootboxes.struct;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import org.apache.commons.lang.Validate;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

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

    public Map<String, Lootbox> getSortedLootboxes() {
        return sort(this.lootboxes);
    }


    public Map<String, Lootbox> sort(Map<String, Lootbox> map) {
        List<Map.Entry<String, Lootbox>> list = new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.comparingByKey());
        Collections.reverse(list);
        Map<String, Lootbox> result = new LinkedHashMap<>();
        for (int i = list.size() - 1; i >= 0; i--) {
            Map.Entry<String, Lootbox> entry = list.get(i);
            result.put(entry.getKey(), entry.getValue());
        }
        return result;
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

    public List<Lootbox> getLootboxesAsList() {
        return new ArrayList<>(this.lootboxes.values());
    }

    public List<String> getLootboxesAsIDs() {
        return getLootboxesAsList().stream()
                .map(Lootbox::getId)
                .collect(Collectors.toList());
    }

    public Lootbox select(Collection<Lootbox> lootboxCollection) {
        return (lootboxCollection.size() > 0) ? ImmutableList.copyOf(lootboxCollection).get(ThreadLocalRandom.current().nextInt(lootboxCollection.size())) : null;
    }


}
