package net.crankedpvp.underworld.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.underworld.struct.WaveSpawnerDifficulty;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nullable;

import static net.crankedpvp.underworld.struct.WaveSpawnerStrings.*;

public class WaveSpawnerItem {

    public static ItemStack getWaveSpawnerItem(@Nullable Location location) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.JUKEBOX)
                .setName("&6The Wave Spawner Placer")
                .setLore(
                        "&7&oAdmin item used to place",
                        "&7&owave spawners in the underworld",
                        "",
                        "&6&lUsage",
                        "&7Right-Click on the ground to",
                        "&7place a new wave spawner"
                )
                ;

        if (location != null) {
            itemBuilder.addLore(
                    "",
                    "&6&lLinked Location",
                    "&eWorld: &7" + location.getWorld().getName(),
                    "&eX: &7" + location.getBlockX(),
                    "&eY: &7" + location.getBlockY(),
                    "&eZ: &7" + location.getBlockZ()
            );
        }

        itemBuilder
                .setGlowing()
                .colorize();

        NBTItem nbtItem = new NBTItem(itemBuilder.build());
        nbtItem.setString(COSMIC_DATA, WAVE_SPAWNER_ITEM_ID);

        if (location != null)
            nbtItem.setString(WAVE_SPAWNER_ITEM_LINKED_LOCATION, LocationSerializerDeserializer.serialize(location));

        return nbtItem.getItem();
    }

    public static ItemStack getWaveSpawnerItem() {
        return getWaveSpawnerItem(null);
    }
}
