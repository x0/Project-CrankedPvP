package net.crankedpvp.underworld.utils;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class WaveSpawnerUtils {

    public static boolean isWaveSpawnerPlacer(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.JUKEBOX) return false;

        NBTItem nbtItem = new NBTItem(itemStack);
        if (!nbtItem.hasKey("cosmicData")) return false;
        return nbtItem.getString("cosmicData").equals("wave-spawner-placer");
    }

    public static int getWaveSpawnerTimeFromWaveSpawnerPlacer(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getInteger("wave-spawner-time");
    }

    public static Material getWaveSpawnerMaterialFromWaveSpawnerPlacer(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        return Material.valueOf(nbtItem.getString("wave-spawner-material"));
    }

    public static Boss getWaveSpawnerBossFromWaveSpawnerPlacer(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        return BossRegister.getInstance().getBossFromID(nbtItem.getString("wave-spawner-boss"));
    }

    public static LootTableType getWaveSpawnerLootFromWaveSpawnerPlacer(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        return LootTableType.valueOf(nbtItem.getString("wave-spawner-loot"));
    }

    public static ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }
}
