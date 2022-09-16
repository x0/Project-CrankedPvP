package net.crankedpvp.underworld.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class WaveSpawnerItem {

    public static ItemStack getWaveSpawnerItem(int timeBetweenWavesInSeconds, Material blockMaterial, Boss boss, LootTableType lootTable) {
        ItemStack itemStack = new ItemBuilder(Material.JUKEBOX)
                .setName("&6The Wave Spawner Placer")
                .setLore(
                        "&7&oAdmin item used to place",
                        "&7&owave spawners in the underworld",
                        "",
                        "&6&lUsage",
                        "&7Right-Click on the ground to",
                        "&7place a new wave spawner",
                        "",
                        "&6&lSettings",
                        "&eTime: &7" + TimeUtils.formatSeconds(timeBetweenWavesInSeconds),
                        "&eMaterial: &7" + StringUtils.toNiceString(blockMaterial.name()),
                        "&eBoss: &7" + boss.getName(),
                        "&eLoot: &7" + StringUtils.toNiceString(lootTable.name())
                )
                .setGlowing()
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("cosmicData", "wave-spawner-placer");
        nbtItem.setInteger("wave-spawner-time", timeBetweenWavesInSeconds);
        nbtItem.setString("wave-spawner-material", blockMaterial.name());
        nbtItem.setString("wave-spawner-boss", boss.getID());
        nbtItem.setString("wave-spawner-loot", lootTable.name());

        return nbtItem.getItem();
    }

    public static ItemStack getWaveSpawnerItem() {
        return getWaveSpawnerItem(0, Material.CHEST, BossRegister.getInstance().getBossFromID("tieronedemon"), LootTableType.BOSS_TIER_ONE_DEMON);
    }
}
