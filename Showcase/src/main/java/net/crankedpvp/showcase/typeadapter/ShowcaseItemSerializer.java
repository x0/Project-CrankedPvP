package net.crankedpvp.showcase.typeadapter;

import net.crankedpvp.crankedutils.utils.serializer.item.ItemStackSerializer;
import net.crankedpvp.showcase.data.ShowcaseItem;
import net.crankedpvp.storageutils.gson.JsonArray;
import net.crankedpvp.storageutils.gson.JsonObject;
import net.crankedpvp.storageutils.gson.JsonSerializationContext;
import net.crankedpvp.storageutils.gson.JsonSerializer;

import java.lang.reflect.Type;
import java.util.List;

public class ShowcaseItemSerializer implements JsonSerializer<List<ShowcaseItem>> {

    @Override
    public net.crankedpvp.storageutils.gson.JsonElement serialize(List<ShowcaseItem> showcaseItems, Type type, JsonSerializationContext context) {
        JsonArray jsonArray = new JsonArray();

        for (ShowcaseItem showcaseItem : showcaseItems) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("showcaseTime", showcaseItem.getShowcaseTime());
            jsonObject.addProperty("showcaseItemStack", ItemStackSerializer.serialize(showcaseItem.getShowcaseItemStack()));
            jsonArray.add(jsonObject);
        }

        return jsonArray;
    }
}
