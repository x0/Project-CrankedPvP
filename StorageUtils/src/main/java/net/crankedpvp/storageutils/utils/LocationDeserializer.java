package net.crankedpvp.storageutils.utils;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import lombok.SneakyThrows;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializer;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Type;

public class LocationDeserializer implements JsonDeserializer<Location> {

    public static Location deserialize(String base64) throws IOException, ClassNotFoundException {
        return LocationSerializer.deserialize(base64);
    }

    @SneakyThrows
    @Override
    public Location deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return deserialize(jsonElement.getAsJsonPrimitive().getAsString());
    }
}