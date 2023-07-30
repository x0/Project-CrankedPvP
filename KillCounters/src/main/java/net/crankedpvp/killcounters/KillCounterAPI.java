package net.crankedpvp.killcounters;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class KillCounterAPI {

    public static ItemStack addOrbToItem(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();
        List<String> lore = meta.hasLore() ? meta.getLore() : new ArrayList<>();
        KillCounterPlugin.getInstance().getConfig().getStringList("Applied.Lore").forEach(line -> lore.add(CC.translate(line.replace("%kills%", "0"))));
        meta.setLore(lore);
        itemStack.setItemMeta(meta);
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setBoolean("killCounterApplied", true);
        nbtItem.setInteger("killCount", 0);
        return nbtItem.getItem();
    }

    public static ItemStack incrementKillsOnCounter(ItemStack itemStack, int amount) {
        if(itemStack == null) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.getBoolean("killCounterApplied")) return null;
        if(!nbtItem.hasKey("killCount")) return null;
        ItemMeta meta = itemStack.getItemMeta();
        List<String> lore = meta.getLore();
        KillCounterPlugin.getInstance().getConfig().getStringList("Applied.Lore").forEach(configLine -> {
            configLine = configLine.replace("%kills%", String.valueOf(nbtItem.getInteger("killCount")));
            String finalConfigLine = configLine;
            lore.removeIf(line -> CC.translate(line).equals(CC.translate(finalConfigLine)));
        });
        KillCounterPlugin.getInstance().getConfig().getStringList("Applied.Lore").forEach(configLine -> {
            lore.add(CC.translate(configLine.replace("%kills%", String.valueOf(nbtItem.getInteger("killCount") + amount))));
        });
        meta.setLore(lore);

        itemStack.setItemMeta(meta);

        NBTItem nbtItem1 = new NBTItem(itemStack);
        nbtItem1.setInteger("killCount", nbtItem1.getInteger("killCount") + amount);
        return nbtItem1.getItem();
    }

    public static ItemStack removeKillsOnCounter(ItemStack itemStack, int amount) {
        if(itemStack == null) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.getBoolean("killCounterApplied")) return null;
        if(!nbtItem.hasKey("killCount")) return null;
        ItemMeta meta = itemStack.getItemMeta();
        List<String> lore = meta.getLore();
        KillCounterPlugin.getInstance().getConfig().getStringList("Applied.Lore").forEach(configLine -> {
            configLine = configLine.replace("%kills%", String.valueOf(nbtItem.getInteger("killCount")));
            String finalConfigLine = configLine;
            lore.removeIf(line -> CC.translate(line).equals(CC.translate(finalConfigLine)));
        });
        KillCounterPlugin.getInstance().getConfig().getStringList("Applied.Lore").forEach(configLine -> {
            lore.add(CC.translate(configLine.replace("%kills%", String.valueOf(nbtItem.getInteger("killCount") - amount))));
        });
        meta.setLore(lore);

        itemStack.setItemMeta(meta);

        NBTItem nbtItem1 = new NBTItem(itemStack);
        nbtItem1.setInteger("killCount", nbtItem1.getInteger("killCount") + amount);
        return nbtItem1.getItem();
    }

    public static ItemStack deleteKillCounterFromItem(ItemStack itemStack) {
        if(itemStack == null) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.getBoolean("killCounterApplied")) return null;
        if(!nbtItem.hasKey("killCount")) return null;
        ItemMeta meta = itemStack.getItemMeta();
        List<String> lore = meta.getLore();
        KillCounterPlugin.getInstance().getConfig().getStringList("Applied.Lore").forEach(configLine -> {
            configLine = configLine.replace("%kills%", String.valueOf(nbtItem.getInteger("killCount")));
            String finalConfigLine = configLine;
            lore.removeIf(line -> CC.translate(line).equals(CC.translate(finalConfigLine)));
        });
        itemStack.setItemMeta(meta);
        NBTItem nbtItem1 = new NBTItem(itemStack);
        nbtItem1.removeKey("killCount");
        nbtItem1.removeKey("killCounterApplied");
        return nbtItem1.getItem();
    }

}
