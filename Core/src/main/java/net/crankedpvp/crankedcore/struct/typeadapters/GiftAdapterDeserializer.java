package net.crankedpvp.crankedcore.struct.typeadapters;

import net.crankedpvp.crankedcore.struct.gifts.Gift;
import net.crankedpvp.storageutils.gson.JsonDeserializationContext;
import net.crankedpvp.storageutils.gson.JsonDeserializer;
import net.crankedpvp.storageutils.gson.JsonElement;
import net.crankedpvp.storageutils.gson.JsonObject;

import java.lang.reflect.Type;

public class GiftAdapterDeserializer implements JsonDeserializer<Gift> {

    @Override
    public Gift deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonObject jsonObject = json.getAsJsonObject();

/*        Gift gift = new Gift(
                jsonObject.getAsJsonPrimitive("").getAsString()
        );
        */
        return context.deserialize(json, typeOfT);
    }
}
