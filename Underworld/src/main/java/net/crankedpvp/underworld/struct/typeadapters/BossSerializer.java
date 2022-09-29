package net.crankedpvp.underworld.struct.typeadapters;


import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.storageutils.gson.*;

import java.lang.reflect.Type;

public class BossSerializer implements JsonSerializer<Boss> {

    @Override
    public JsonElement serialize(Boss src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject jsonElement = (JsonObject) JsonParser.parseString("{ \"boss\": \"" + src.getID() + "\" }");
        return jsonElement.getAsJsonPrimitive("boss");
    }
}
