package net.crankedpvp.staritems.struct;

import com.google.common.collect.Maps;
import lombok.Getter;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.*;
import net.crankedpvp.staritems.staritems.Void;
import org.apache.commons.lang.Validate;
import org.bukkit.entity.Player;

import java.util.*;

public class StarItemManager {

    private final StarItemsPlugin plugin;
    private final Map<String, StarItem> starItems;
    @Getter
    private final Map<Player, List<StarItem>> cachedPlayers;
    public StarItemManager(StarItemsPlugin plugin) {
        this.plugin = plugin;
        this.starItems = Maps.newConcurrentMap();
        this.cachedPlayers = Maps.newConcurrentMap();
    }

    public void initialize() {

        this.registerAll(
                new Absence(),
                new AngelBoots(),
                new BlackoutBlindfold(),
                new BlurredSoaker(),
                new Combo(),
                new Discharge(),
                new Frostbite(),
                new GalacticVisor(),
                new GloopGetaway(),
                new GoldenEyeBandage(),
                new HermesBoots(),
                new IgnitedHolograph(),
                new Olympus(),
                new PortableBard(),
                new SantasBeard(),
                new Void()
        );
        /*

        this.registerAll(
                new CosmicAbsence(), new CosmicAngelBoots(), new CosmicDischarge(),
                new CosmicGalacticVisor(), new CosmicHermesBoots(), new CosmicIgnitedHolograph(),
                new CosmicOlympus(), new CosmicSantasBeard(), new CosmicVoid()
        );

         */


        /*
        this.registerAll(
                new Absence(), new Discharge(), new HermesBoots(),
                new IgnitedHolograph(), new SantasBeard()

        );
        this.register(new Olympus());
        this.registerAll(new Void(), new AngelBoots());
        this.registerAll(new PortableBard(), new Combo());

        this.registerAll(new BlurredSoaker(), new GalacticVisor(), new GloopGetaway(), new GoldenEyeBandage(), new BlackoutBlindfold());

        this.registerAll(new DeterioratedGolem(), new Frostbite());

         */
    }

    public void removeFromCacheCompletely(Player player) {
        this.cachedPlayers.remove(player);
    }

    public void addToCache(Player player, List<StarItem> starItems) {
        this.cachedPlayers.put(player, starItems);
    }

    public void addToCache(Player player, StarItem starItem) {
        if(this.cachedPlayers.containsKey(player)) {
            if(this.cachedPlayers.get(player).size() <= 0) {
                this.cachedPlayers.put(player, new ArrayList<>(Arrays.asList(starItem)));
                return;
            }
            List<StarItem> starItems = this.cachedPlayers.get(player);
            if(!starItems.contains(starItem)) starItems.add(starItem);
            this.cachedPlayers.put(player, starItems);
            return;
        }
        this.cachedPlayers.put(player, new ArrayList<>(Arrays.asList(starItem)));
    }

    public void removeFromCache(Player player, StarItem starItem) {
        if(this.cachedPlayers.containsKey(player)) {
            if(this.cachedPlayers.get(player).contains(starItem)) {
                List<StarItem> starItems = this.cachedPlayers.get(player);
                if(starItems.size() == 1) {
                    this.removeFromCacheCompletely(player);
                    return;
                }
                starItems.remove(starItem);
                this.cachedPlayers.put(player, starItems);
                return;
            }
        }
        this.removeFromCacheCompletely(player);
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
