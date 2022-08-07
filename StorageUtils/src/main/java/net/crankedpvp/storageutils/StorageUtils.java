package net.crankedpvp.storageutils;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import lombok.Getter;
import net.crankedpvp.storageutils.utils.*;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Type;
import java.util.List;

@Getter
public class StorageUtils extends JavaPlugin {

    @Getter
    private static StorageUtils instance;
    private final Type listType = new TypeToken<List<ItemStack>>(){}.getType();

    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .serializeNulls()
            .registerTypeAdapter(ItemStack.class, new ItemStackSerializer()).setLenient()
            .registerTypeAdapter(ItemStack.class, new ItemStackDeserializer()).setLenient()
            .registerTypeAdapter(ItemStack[].class, new ItemStackArraySerializer()).setLenient()
            .registerTypeAdapter(ItemStack[].class, new ItemStackArrayDeserializer()).setLenient()
            .registerTypeAdapter(Location.class, new LocationSerializer()).setLenient()
            .registerTypeAdapter(Location.class, new LocationDeserializer()).setLenient()
            .registerTypeAdapter(listType, new ItemStackArrayListSerializer()).setLenient()
            .registerTypeAdapter(listType, new ItemStackArrayListDeserializer()).setLenient()
            .setFieldNamingPolicy(FieldNamingPolicy.IDENTITY)
            .create();

    @Override
    public void onEnable() {
        instance = this;
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}