package net.crankedpvp.slotbot;

import lombok.SneakyThrows;
import net.crankedpvp.crankedutils.utils.CosmicDataUtils;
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

    private static final Map<ItemStack, Double> items = new HashMap<>();

    public static boolean isSlotBot(final ItemStack itemStack) {
        return CosmicDataUtils.getStringFromCosmicData(itemStack).equals("slotBotTicket");
    }

    public static ItemStack getSlotBotTicket() {
        return getSlotBotTicket(1);
    }


    public static ItemStack getSlotBotTicket(final int amount) {
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&4&lDevil &f&lRoll &c&lTicket",
                "&7Right-Click the Slot Bot located",
                "&7at &f/spawn &7or use &f/bot &7to",
                "&7open the slot bot machinery.",
                "",
                "&7Left-Click to insert a slot bot",
                "&7ticket into the machine").colorize().build();
        itemStack.setAmount(amount);
        return CosmicDataUtils.addStringWithCosmicData(itemStack, "slotBotTicket");

    }

    @SneakyThrows
    public static void updateHashMap() {
        items.clear();
        final FileConfiguration fileConfiguration = SlotBotPlugin.getInstance().getConfig();
        if (fileConfiguration.getConfigurationSection("rewards") != null)
            fileConfiguration.getConfigurationSection("rewards").getKeys(false).forEach(key -> {
                final ItemStack itemStack = ItemStackSerializer.deserialize(fileConfiguration.getConfigurationSection("rewards." + key).getString("item").replace("\r\n", ""));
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
