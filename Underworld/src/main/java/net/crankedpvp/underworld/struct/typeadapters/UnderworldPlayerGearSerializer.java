package net.crankedpvp.underworld.struct.typeadapters;

import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.storageutils.gson.*;
import net.crankedpvp.underworld.struct.player.EnchantsAndLevels;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerGear;

import java.lang.reflect.Type;

public class UnderworldPlayerGearSerializer implements JsonDeserializer<UnderworldPlayerGear>, JsonSerializer<UnderworldPlayerGear> {

    @Override
    public JsonElement serialize(UnderworldPlayerGear underworldPlayerGear, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();

        for (GearType gearType : underworldPlayerGear.getAllGearTypes()) {
            JsonObject enchants = new JsonObject();

            EnchantsAndLevels enchantsAndLevels = underworldPlayerGear.getEnchantsAndLevels(gearType);

            for (Enchantment enchant : enchantsAndLevels.getEnchants()) {
                enchants.add(enchant.getID(), new JsonPrimitive(enchantsAndLevels.getEnchantmentLevel(enchant)));
            }

            jsonObject.add(gearType.name(), enchants);
        }

        return jsonObject;
    }

    @Override
    public UnderworldPlayerGear deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject gearTypeObject = jsonElement.getAsJsonObject();
        UnderworldPlayerGear underworldPlayerGear = new UnderworldPlayerGear();

        for (String gearTypeString : gearTypeObject.keySet()) {
            GearType gearType = GearType.valueOf(gearTypeString);
            JsonObject enchantsObject = gearTypeObject.getAsJsonObject(gearTypeString);
            for (String enchantAsString : enchantsObject.keySet()) {
                underworldPlayerGear.getEnchantsAndLevels(gearType).addOrUpdateEnchantment(EnchantRegister.getInstance().getEnchantmentFromID(enchantAsString), enchantsObject.get(enchantAsString).getAsJsonPrimitive().getAsInt());
            }
        }

        return underworldPlayerGear;
    }
}
