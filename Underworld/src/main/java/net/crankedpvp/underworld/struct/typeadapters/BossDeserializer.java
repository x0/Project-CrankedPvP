package net.crankedpvp.underworld.struct.typeadapters;


import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.storageutils.gson.JsonDeserializationContext;
import net.crankedpvp.storageutils.gson.JsonDeserializer;
import net.crankedpvp.storageutils.gson.JsonElement;

import java.lang.reflect.Type;

public class BossDeserializer implements JsonDeserializer<Boss> {

    @Override
    public Boss deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        return BossRegister.getInstance().getBossFromID(json.getAsJsonPrimitive().getAsString());
    }
}
