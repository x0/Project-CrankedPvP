package net.crankedpvp.underworld.struct.typeadapters;


import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.storageutils.gson.*;

import java.lang.reflect.Type;

public class BossSerializer implements JsonSerializer<Boss> {

    @Override
    public JsonElement serialize(Boss src, Type typeOfSrc, JsonSerializationContext context) {
        System.out.println("attempting to serialize boss");
        JsonObject jsonElement = (JsonObject) JsonParser.parseString("{ \"boss\": \"" + src.getID() + "\" }");
        System.out.println("serializing boss: " + jsonElement.getAsJsonPrimitive("boss").getAsString());
        return jsonElement.getAsJsonPrimitive("boss");
    }
}
