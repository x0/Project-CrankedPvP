package net.crankedpvp.crankedcore.struct.typeadapters;

import net.crankedpvp.crankedcore.struct.gifts.Gift;
import net.crankedpvp.storageutils.gson.JsonArray;
import net.crankedpvp.storageutils.gson.JsonElement;
import net.crankedpvp.storageutils.gson.JsonSerializationContext;
import net.crankedpvp.storageutils.gson.JsonSerializer;

import java.lang.reflect.Type;
import java.util.List;

public class GiftsListAdapterSerializer implements JsonSerializer<List<Gift>> {

    @Override
    public JsonElement serialize(List<Gift> src, Type typeOfSrc, JsonSerializationContext context) {
        JsonArray jsonArray = new JsonArray();

        for (Gift gift : src) {
            jsonArray.add(context.serialize(gift, Gift.class));
        }

        return jsonArray;
    }
}
