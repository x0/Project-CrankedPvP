package net.crankedpvp.storageutils.utils;

import com.google.gson.*;
import lombok.SneakyThrows;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;

public class LocationSerializer implements JsonSerializer<Location> {

    public static String serialize(Location location) throws IOException {
        return net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializer.serialize(location);
    }

    @SneakyThrows
    @Override
    public JsonElement serialize(Location location, Type type, JsonSerializationContext jsonSerializationContext) {
        String serialized = serialize(location);
        JsonObject jsonElement = (JsonObject) JsonParser.parseString("{ \"location\": \"" + serialized + "\" }");
        return jsonElement.getAsJsonPrimitive("location");
    }
}
