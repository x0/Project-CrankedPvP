package net.crankedpvp.cratekeys;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.serializer.item.ItemStackSerializer;
import net.crankedpvp.cratekeys.data.CrateData;
import net.crankedpvp.cratekeys.enums.CrateType;
import net.crankedpvp.cratekeys.items.CrateKeyItem;
import net.crankedpvp.cratekeys.managers.CrateDataManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class CrankedCrateKeysAPI {
    public static void addCrate(CrateType type, Location location) {
        FileConfiguration file = CrankedCrateKeysPlugin.getInstance().getConfig();
        List<String> crates = file.contains("crates") ? file.getStringList("crates") : Lists.newArrayList();
        crates.add(type.name() + ":" + toStringLocation(location));
        file.set("crates", crates);
        CrankedCrateKeysPlugin.getInstance().saveConfig();
        CrankedCrateKeysPlugin.getInstance().reloadConfig();
    }


    public static void givePlayerKeys(Player player, CrateType type, int amount) {
        while (amount != 0) {
            PlayerUtils.giveOrDropProtectedItem(player, CrateKeyItem.getItem(type), 60);
            amount--;
        }
    }

    public static void giveCrateKeyLoot(Player player, CrateType type) {
        ItemStack item = getRandomItem(CrankedCrateKeysPlugin.getInstance().getCrateLootManager().getCachedCrateLoot().get(type));
        PlayerUtils.giveOrDropProtectedItem(player, item, 60);

    }

    public static Double getTotalPercentageOfItems(Map<ItemStack, Double> items) {
        double totalPercentage = 0.0D;
        for (Map.Entry<ItemStack, Double> entry : items.entrySet())
            totalPercentage += (Double) entry.getValue();
        return totalPercentage;
    }

    public static ItemStack getRandomItem(Map<ItemStack, Double> items) {
        double totalPercentage = getTotalPercentageOfItems(items);
        double find = ThreadLocalRandom.current().nextDouble(0.0D, totalPercentage);
        double total = 0.0D;
        for (Map.Entry<ItemStack, Double> entry : items.entrySet()) {
            double value = (Double) entry.getValue();
            if (value + total >= find)
                return entry.getKey();
            total += value;
        }
        return null;
    }

    public static boolean isCrateKey(ItemStack item) {
        if (item == null || item.getType() == Material.AIR)
            return false;
        NBTItem wrapper = new NBTItem(item);
        if (!wrapper.hasKey("cosmicData"))
            return false;
        NBTCompound tag = wrapper.getCompound("cosmicData");
        return tag.hasKey("crate_type");
    }

    public static void removeCrate(Location location) {
        FileConfiguration file = CrankedCrateKeysPlugin.getInstance().getConfig();
        String loc = toStringLocation(location);
        List<String> crates = file.contains("crates") ? file.getStringList("crates") : Lists.newArrayList();
        for (int i = 0; i < crates.size(); i++) {
            if (((String) crates.get(i)).split(":")[1].equals(loc)) {
                crates.remove(i);
                file.set("crates", crates);
                CrankedCrateKeysPlugin.getInstance().saveConfig();
                CrankedCrateKeysPlugin.getInstance().reloadConfig();
            }
        }
    }

    public static void clearCrates() {
        CrateDataManager.clearCrates();
    }

    public static void deleteCrates() {
        FileConfiguration file = CrankedCrateKeysPlugin.getInstance().getConfig();
        file.set("crates", null);
        CrankedCrateKeysPlugin.getInstance().saveConfig();
        CrankedCrateKeysPlugin.getInstance().reloadConfig();
    }

    public static List<CrateData> getCrates() {
        List<CrateData> crates = Lists.newArrayList();
        FileConfiguration file = CrankedCrateKeysPlugin.getInstance().getConfig();
        List<String> list = file.contains("crates") ? file.getStringList("crates") : Lists.newArrayList();
        for (String data : list) {
            String[] split = data.split(":");
            crates.add(new CrateData(CrateType.valueOf(split[0]), fromStringLocation(split[1])));
        }
        return crates;
    }

    public static CrateData findCrate(Location location) {
        List<CrateData> crates = CrateDataManager.getCrates();
        for (CrateData data : crates) {
            if (data.getLocation().getX() == location.getX() &&
                    data.getLocation().getY() == location.getY() && data.getLocation().getZ() == location.getZ() &&
                    data.getLocation().getWorld().getName().equals(location.getWorld().getName()))
                return data;
        }
        return null;
    }

    public static String toStringLocation(Location location) {
        double x = location.getX();
        double y = location.getY();
        double z = location.getZ();
        float yaw = location.getYaw();
        float pitch = location.getPitch();
        String world = location.getWorld().getName();
        String result = String.valueOf(world) + " " + x + " " + y + " " + z + " " + yaw + " " + pitch;
        return result;
    }

    public static Location fromStringLocation(String location) {
        String[] list = location.split(" ");
        World world = Bukkit.getWorld(list[0]);
        double x = Double.parseDouble(list[1]);
        double y = Double.parseDouble(list[2]);
        double z = Double.parseDouble(list[3]);
        float yaw = Float.valueOf(list[4]).floatValue();
        float pitch = Float.valueOf(list[5]).floatValue();
        Location l = new Location(world, x, y, z);
        l.setPitch(pitch);
        l.setYaw(yaw);
        return l;
    }

    public static void setItems(CrateType type, Map<ItemStack, Double> items) {
        String key = String.valueOf(type.name().toLowerCase()) + ".items";
        List<String> list = Lists.newArrayList();
        for (Map.Entry<ItemStack, Double> entry : items.entrySet()) {
            list.add(ItemStackSerializer.serialize(entry.getKey()) + ":" + entry.getValue());
        }
        CrankedCrateKeysPlugin.getInstance().getConfig().set(key, list);
        CrankedCrateKeysPlugin.getInstance().saveConfig();
        CrankedCrateKeysPlugin.getInstance().reloadConfig();
    }

    public static Map<ItemStack, Double> getItems(CrateType type) {
        String key = String.valueOf(type.name().toLowerCase()) + ".items";
        if (!CrankedCrateKeysPlugin.getInstance().getConfig().contains(key))
            return Maps.newLinkedHashMap();
        Map<ItemStack, Double> map = Maps.newLinkedHashMap();
        List<String> items = CrankedCrateKeysPlugin.getInstance().getConfig().getStringList(key);
        for (String item : items) {
            String[] split = item.split(":");
            map.put(ItemStackSerializer.deserialize(split[0]), Double.valueOf(split[1]));
        }
        return map;
    }

    public static List<ItemStack> getListItems(CrateType type) {
        Map<ItemStack, Double> cachedloot = CrankedCrateKeysPlugin.getInstance().getCrateLootManager().getCachedCrateLoot().get(type);
        return new ArrayList<>(cachedloot.keySet());
    }
}
