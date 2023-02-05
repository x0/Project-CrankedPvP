package net.crankedpvp.slotbot.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.slotbot.SlotBotAPI;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Getter
public enum SlotBotType {
    SLOT_BOT("&e&lCranked", Material.DOUBLE_PLANT, Collections.emptyList()),
    HEROIC_SLOT_BOT("&5&ki&r&d&lHeroic&5&ki&r", Material.DOUBLE_PLANT, Arrays.asList("", "&7This slot bot will &fnot &7give", "&7common or uncommon rewards.")),
    MASTERY_SLOT_BOT("&c&ki&r&4&lMastery&c&ki&r", Material.DOUBLE_PLANT, Arrays.asList("", "&7This slot bot will &fnot &7give", "&7common, uncommon or rare rewards.")),
    ;

    private final String fancyName;
    private final Material material;
    private final List<String> additionalLore;

    SlotBotType(String fancyName, Material material, List<String> additionalLore) {
        this.fancyName = fancyName;
        this.material = material;
        this.additionalLore = additionalLore;
    }

    public boolean equals(ItemStack itemStack) {
        return (this == SlotBotAPI.getSlotBotType(itemStack));
    }

    public ItemStack build() {
        return this.build(1);
    }

    public ItemStack build(int amount) {
        ItemBuilder itemBuilder = new ItemBuilder(this.getMaterial(), this.fancyName + " &6&lRoll &e&lTicket",
                "&7Right-Click the Slot Roller located",
                "&7at &f/spawn &7or use &f/roll &7to",
                "&7open the slot bot machinery.",
                "",
                "&7Left-Click to insert a roll",
                "&7ticket into the machine");
        itemBuilder.addLore(this.additionalLore);
        ItemStack itemStack = itemBuilder.colorize().build();
        itemStack.setAmount(amount);
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("crankedCustomItem", "slotBotTicket");
        nbtItem.setString("slotBotType", this.name());
        return nbtItem.getItem();
    }

    public ItemStack getRandomItem() {
        return LootTableAPI.getRandomLootItem(LootTableType.SLOTBOT);
    }
}
