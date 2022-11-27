package net.crankedpvp.underworld.utils;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.DyeColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import static net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerStrings.*;

public class WaveSpawnerUtils {

    public static boolean isWaveSpawnerPlacer(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.JUKEBOX) return false;

        NBTItem nbtItem = new NBTItem(itemStack);
        if (!nbtItem.hasKey(COSMIC_DATA)) return false;
        return nbtItem.getString(COSMIC_DATA).equals(WAVE_SPAWNER_ITEM_ID);
    }

    public static boolean hasWaveSpawnerLinkLocation(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.hasKey(WAVE_SPAWNER_ITEM_LINKED_LOCATION);
    }

    public static Location getWaveSpawnerLinkLocation(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        return LocationSerializerDeserializer.deserialize(nbtItem.getString(WAVE_SPAWNER_ITEM_LINKED_LOCATION));
    }

    public static ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }


    public static WaveSpawnerTier getTierFromLevel(double level) {
        int tierValue = (int) Math.min(Math.floor(level / 16), 5);
        return WaveSpawnerTier.values()[tierValue];
    }
}
