package net.crankedpvp.staritems.struct;

import com.google.common.collect.Maps;
import lombok.Getter;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.*;
import org.apache.commons.lang.Validate;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;

public class StarItemManager {

    private StarItemsPlugin plugin;
    private Map<String, StarItem> starItems;
    @Getter
    private Map<Player, StarItem> cachedPlayers;
    public StarItemManager(StarItemsPlugin plugin) {
        this.plugin = plugin;
        this.starItems = Maps.newConcurrentMap();
        this.cachedPlayers = Maps.newConcurrentMap();
    }

    public void initialize() {
        this.registerAll(
                new BlurredSoaker(),
                new GalacticVisor(),
                new PicloramMadness(),
                new GloopGetaway(),
                new Discharge(),
                new RustyBlindfold(),
                new DeterioratedGolem(),
                new ModernBlindfold(),
                new HermesBoots()
        );
    }

    public void registerAll(StarItem... starItems) {
        for (StarItem starItem : starItems) {
            this.register(starItem);
        }
    }

    public void register(StarItem starItem) {
        try {
            this.starItems.put(starItem.getID(), starItem);
            this.plugin.getServer().getPluginManager().registerEvents(starItem, this.plugin);
            this.plugin.getLogger().info("Successfully registered star item: " + starItem.getID());
        } catch (Exception e) {
            this.plugin.getLogger().warning("Failed to register star item: " + starItem.getID());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.starItems.clear();
    }

    public void unregister(StarItem starItem) {
        this.starItems.remove(starItem.getID());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isStarItem(String name) {
        return (this.getStarItemFromID(name) != null);
    }

    public StarItem getStarItemFromID(String id) {
        Validate.notNull(id);
        Validate.notEmpty(id);
        return this.starItems.get(id.toLowerCase());
    }

    public StarItem getStarItemFromName(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        name = this.getStarItemIDFromName(name);
        return this.starItems.get(name.toLowerCase());
    }

    public String getStarItemIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<StarItem> getStarItems() {
        return Collections.unmodifiableCollection(this.starItems.values());
    }

}
