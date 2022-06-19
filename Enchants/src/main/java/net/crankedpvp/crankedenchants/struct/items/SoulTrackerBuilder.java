package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

public class SoulTrackerBuilder  extends CustomItem {

    public SoulTrackerBuilder(EnchantTier enchantTier) {
        super(NbtTags.SOUL_TRACKER_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.PAPER)
                .setName(enchantTier.getColor() + enchantTier.getFormatedName() + " Soul Tracker")
                .addLore(
                        "&7Apply to weapons to start tracking",
                        enchantTier.getColor() + enchantTier.getFormatedName() + " Souls&7 collected from kills.",
                        "",
                        "&c&lWARNING:&7 Previously tracked souls",
                        "&7will be released on apply."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setString("tracker-tier", enchantTier.name());
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public SoulTrackerBuilder(ItemStack itemStack) {
        super(NbtTags.SOUL_TRACKER_DATA_STRING);
        super.nbtItem = new NBTItem(itemStack);
    }

    public EnchantTier getEnchantTier() {
        return EnchantTier.valueOf(this.nbtItem.getString("tracker-tier"));
    }
}
