package net.crankedpvp.storageutils.struct;

import com.google.gson.Gson;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public abstract class NewSaveLoadManager<K, V extends NewKeyToSave<K>> {

    private final File dataDirectory;
    private final JavaPlugin plugin;
    private final Gson gson;
    private final Class<V> clazz;
    @Getter
    private final Map<K, V> cache;

    protected NewSaveLoadManager(JavaPlugin plugin, Gson gson, String dataDirectory, Class<V> clazz) {
        this.plugin = plugin;
        this.gson = gson;
        this.clazz = clazz;
        this.dataDirectory = new File(plugin.getDataFolder(), dataDirectory);
        this.cache = new HashMap<>();
    }


    public void loadAll() {
        if (!dataDirectory.exists()) {
            dataDirectory.mkdirs();
        }

        File[] validKitFiles = dataDirectory.listFiles((dir,name) -> name.endsWith(".json"));

        if (validKitFiles == null) {
            return;
        }

        for (File file : validKitFiles) {
            this.load(file);
        }
    }

    public void saveAll() {
        if (!dataDirectory.exists()) {
            dataDirectory.mkdirs();
        }

        for (Map.Entry<K, V> entry : cache.entrySet()) {
            this.save(this.serialize(entry.getKey()), entry.getValue());
        }

    }

    public void purge() {
        if (!dataDirectory.exists()) {
            dataDirectory.mkdirs();
        }

        for (File file : Objects.requireNonNull(dataDirectory.listFiles())) {
            K deserialize = this.deserialize(file.getName().substring(0,file.getName().length()-5));
            if (!this.containsKey(deserialize)) {
                file.deleteOnExit();
            }
        }
    }

    public void load(String dataDirectory, String key) {
        this.load(new File(this.plugin.getDataFolder() + dataDirectory, key + ".json"));
    }

    public void load(File file) {
        String fileName = file.getName();
        int fileNameLength = fileName.length();
        String key = fileName.substring(0,fileNameLength-5);

        try (FileReader reader = new FileReader(file)) {
            V valueFromJson = this.gson.fromJson(reader, clazz);
            if (valueFromJson == null) {
                return;
            }
            valueFromJson.setKey(this.deserialize(key));
            this.cache.put(this.deserialize(key), valueFromJson);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void save(String key, V v) {
        File file = new File(dataDirectory,key + ".json");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        String jsonString = this.gson.toJson(v);
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(jsonString);
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public V getFromCache(K key) {
        return this.cache.get(key);
    }

    public void addToCache(V v) {
        this.cache.put(v.getKey(), v);
    }

    public void removeFromCache(V v) {
        this.cache.remove(v.getKey());
    }

    public void removeFromCache(K key) {
        this.cache.remove(key);
    }

    public boolean containsKey(K key) {
        return this.cache.containsKey(key);
    }

    public Set<K> getCacheKeys() {
        return this.cache.keySet();
    }

    public Collection<V> getCacheValues() {
        return this.cache.values();
    }

    public abstract String serialize(K key);

    public abstract K deserialize(String key);
}
