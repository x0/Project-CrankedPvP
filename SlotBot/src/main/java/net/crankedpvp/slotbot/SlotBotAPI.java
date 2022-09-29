package net.crankedpvp.slotbot;

import de.tr7zw.nbtapi.NBTItem;
import lombok.SneakyThrows;
import net.crankedpvp.crankedutils.utils.RandomUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.serializer.item.ItemStackSerializer;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class SlotBotAPI {

    private static Map<ItemStack, Double> items = new HashMap<>();

    public static boolean isSlotBot(ItemStack itemStack) {
        if(itemStack == null || itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        if(nbtItem.getCompound("cosmicData") == null) return false;
        if(!nbtItem.getCompound("cosmicData").hasKey("customItem")) return false;
        return nbtItem.getCompound("cosmicData").getString("customItem").equals("slotBotTicket");
    }

    public static ItemStack getSlotBotTicket() {
        return getSlotBotTicket(1);
    }


    public static ItemStack getSlotBotTicket(int amount) {
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&c&lCranked &f&lSlot &c&lBot &f&lTicket",
                "&7Right-Click the Slot Bot located",
                "&7at &f/spawn &7or use &f/bot &7to",
                "&7open the slot bot machinery.",
                "",
                "&7Left-Click to insert a slot bot",
                "&7ticket into the machine").colorize().build();
        itemStack.setAmount(amount);
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.addCompound("cosmicData");
        nbtItem.getCompound("cosmicData").setString("customItem", "slotBotTicket");
        return nbtItem.getItem();

    }

    @SneakyThrows
    public static void updateHashMap() {
        items.clear();
        FileConfiguration fileConfiguration = SlotBotPlugin.getInstance().getConfig();
        if (fileConfiguration.getConfigurationSection("rewards") != null)
            fileConfiguration.getConfigurationSection("rewards").getKeys(false).forEach(key -> {
                ItemStack itemStack = ItemStackSerializer.deserialize(fileConfiguration.getConfigurationSection("rewards." + key).getString("item").replace("\r\n", ""));
                items.put(itemStack, fileConfiguration.getConfigurationSection("rewards." + key).getDouble("chance"));
            });
    }

    public static Set<ItemStack> getRewards() {
        return items.keySet();
    }

    public static ItemStack getRandomItem() {
        return RandomUtils.getRandomItem(items);
    }
}
