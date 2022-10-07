package net.crankedpvp.slotbot;

import net.crankedpvp.crankedutils.utils.CosmicDataUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class SlotBotAPI {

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

    public static List<ItemStack> getRewards() {
        return LootTableAPI.getAllLootFromLootTable(LootTableType.SLOTBOT);
    }

    public static ItemStack getRandomItem() {
        return LootTableAPI.getRandomLootItem(LootTableType.SLOTBOT);
        //return RandomUtils.getRandomItem(items);
    }
}
