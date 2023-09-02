package net.crankedpvp.spawners.struct.ftop;

import com.google.common.collect.Maps;
import com.massivecraft.factions.Faction;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.SortUtils;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.ftop.FactionData;
import net.crankedpvp.spawners.utils.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.EntityType;

import java.util.EnumMap;
import java.util.Map;
import java.util.logging.Level;

public class FactionsTopManager {

    private final EnumMap<EntityType, Integer> spawnerWorth;

    public FactionsTopManager(SpawnerPlugin plugin) {
        this.spawnerWorth = new EnumMap<>(EntityType.class);

        ConfigManager configmanager = plugin.getConfigManager();
        FileConfiguration config = configmanager.getConfig(ConfigManager.ConfigFile.PRIMARY);
        ConfigurationSection configurationSection = config.getConfigurationSection("spawners.worth");

        for (String key : configurationSection.getKeys(false)) {
            int worth = configurationSection.getInt(key);
            EntityType entityType;

            try {
                entityType = EntityType.valueOf(key.toUpperCase());
            } catch (IllegalArgumentException e) {
                Bukkit.getLogger().log(Level.WARNING, "Invalid Spawner type in config");
                continue;
            }

            this.spawnerWorth.put(entityType, worth);
        }
    }

    public void recalculateFactionsTop() {
        FactionCache.getData().clear();
        Bukkit.getScheduler().runTaskAsynchronously(SpawnerPlugin.getInstance(), () -> {
            Map<FactionData, Long> factions = Maps.newHashMap();
            for (Faction faction : FactionUtils.getAllFactions()) {
                if (faction.isSafeZone() || faction.isWarZone() || faction.isWilderness())
                    continue;
                FactionData factionData = new FactionData(faction);
                factions.put(factionData, factionData.getSpawnerValue());
            }
            factions = SortUtils.sort(factions);
            Map<Integer, FactionData> data = Maps.newLinkedHashMap();
            int pos = 0;
            for (Map.Entry<FactionData, Long> entry : factions.entrySet()) {
                data.put(pos, entry.getKey());
                pos++;
            }
            FactionCache.setFactionData(data);
        });
    }

    public Map<Integer, FactionData> getTopFactions(int from, int to) {
        Map<Integer, FactionData> data = Maps.newHashMap();
        for (Map.Entry<Integer, FactionData> entry : FactionCache.getData().entrySet()) {
            int value = entry.getKey();
            if (from <= value && to >= value)
                data.put(value, entry.getValue());
        }
        return data;
    }

    public int getFactionTop(Faction faction) {
        int place=0;
        for (Map.Entry<Integer, FactionData> entry : getTopFactions(0, 9999).entrySet()) {
            if (entry.getValue().getFaction().getId().equals(faction.getId())) {
                place = entry.getKey();
                return place +1;
            }
        }
        return place;
    }

    public FactionData getFactionData(Faction faction) {
        for(FactionData value : FactionCache.getData().values()) {
            if(faction.equals(value.getFaction())) return value;
        }
        return null;
    }

    public long getValueOfSpawner(EntityType type) {
        return this.spawnerWorth.getOrDefault(type, 0);
    }
}
