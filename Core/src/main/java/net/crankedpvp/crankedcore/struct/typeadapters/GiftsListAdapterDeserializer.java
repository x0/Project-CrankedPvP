package net.crankedpvp.crankedcore.struct.typeadapters;

import net.crankedpvp.crankedcore.struct.gifts.Gift;
import net.crankedpvp.storageutils.gson.JsonArray;
import net.crankedpvp.storageutils.gson.JsonDeserializationContext;
import net.crankedpvp.storageutils.gson.JsonDeserializer;
import net.crankedpvp.storageutils.gson.JsonElement;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GiftsListAdapterDeserializer implements JsonDeserializer<List<Gift>> {

    @Override
    public List<Gift> deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonArray jsonArray = ((JsonArray) json);
        List<Gift> gifts = new ArrayList<>();

        for (JsonElement element : jsonArray) {
            try {
                gifts.add(context.deserialize(element.getAsJsonObject(), Gift.class));
            } catch (IllegalStateException exception) {
                exception.printStackTrace();
            }
        }

        return gifts;
    }
}
