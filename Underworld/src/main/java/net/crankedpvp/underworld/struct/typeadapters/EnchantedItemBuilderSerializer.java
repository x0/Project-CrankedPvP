package net.crankedpvp.underworld.struct.typeadapters;


import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.storageutils.gson.*;
import org.bukkit.inventory.ItemStack;

import java.lang.reflect.Type;

public class EnchantedItemBuilderSerializer implements JsonSerializer<EnchantedItemBuilder>, JsonDeserializer<EnchantedItemBuilder> {

    @Override
    public EnchantedItemBuilder deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        return new EnchantedItemBuilder((ItemStack) context.deserialize(json, ItemStack.class));
    }

    @Override
    public JsonElement serialize(EnchantedItemBuilder src, Type typeOfSrc, JsonSerializationContext context) {
        return context.serialize(src.build(), ItemStack.class);
    }
}
