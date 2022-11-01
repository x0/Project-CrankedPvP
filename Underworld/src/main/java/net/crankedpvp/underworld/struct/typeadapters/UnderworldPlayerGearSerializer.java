package net.crankedpvp.underworld.struct.typeadapters;

import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.storageutils.gson.*;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerGear;
import org.bukkit.inventory.ItemStack;

import java.lang.reflect.Type;

public class UnderworldPlayerGearSerializer implements JsonDeserializer<UnderworldPlayerGear>, JsonSerializer<UnderworldPlayerGear> {

    @Override
    public JsonElement serialize(UnderworldPlayerGear underworldPlayerGear, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();

        System.out.println("saving gearsssss");

        jsonObject.add("boots", serializeEnchantedItemBuilder(underworldPlayerGear.getBoots(), jsonSerializationContext));
        jsonObject.add("leggings", serializeEnchantedItemBuilder(underworldPlayerGear.getLeggings(), jsonSerializationContext));
        jsonObject.add("chestplate", serializeEnchantedItemBuilder(underworldPlayerGear.getChestplate(), jsonSerializationContext));
        jsonObject.add("helmet", serializeEnchantedItemBuilder(underworldPlayerGear.getHelmet(), jsonSerializationContext));
        jsonObject.add("weapon", serializeEnchantedItemBuilder(underworldPlayerGear.getWeapon(), jsonSerializationContext));

        return jsonObject;
    }

    @Override
    public UnderworldPlayerGear deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        return new UnderworldPlayerGear(
                this.deserializeEnchantedItemBuilder(jsonObject.get("helmet"), jsonDeserializationContext),
                this.deserializeEnchantedItemBuilder(jsonObject.get("chestplate"), jsonDeserializationContext),
                this.deserializeEnchantedItemBuilder(jsonObject.get("leggings"), jsonDeserializationContext),
                this.deserializeEnchantedItemBuilder(jsonObject.get("boots"), jsonDeserializationContext),
                this.deserializeEnchantedItemBuilder(jsonObject.get("weapon"), jsonDeserializationContext)
        );
    }

    public EnchantedItemBuilder deserializeEnchantedItemBuilder(JsonElement json, JsonDeserializationContext context) {
        return new EnchantedItemBuilder((ItemStack) context.deserialize(json, ItemStack.class));
    }

    public JsonElement serializeEnchantedItemBuilder(EnchantedItemBuilder src, JsonSerializationContext context) {
        return context.serialize(src.build(), ItemStack.class);
    }
}
