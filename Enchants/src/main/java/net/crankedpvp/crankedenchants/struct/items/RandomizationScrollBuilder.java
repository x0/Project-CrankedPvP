package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class RandomizationScrollBuilder extends CustomItem {

    public RandomizationScrollBuilder(EnchantTier tier) {
        super(NbtTags.RANDOMIZATION_SCROLL_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.PAPER)
                .setName(tier.getColor() + tier.getFormatedName() + " Randomization Scroll")
                .addLore(
                        "&7Apply to any " + tier.getFormatedName() + " Enchantment Book",
                        "&7to reroll the success and destroy rates.",
                        "",
                        "&7Drag n' drop onto &nenchantment book&7 to apply."
                )
                .colorize()
                .build();

        super.nbtItem = new NBTItem(itemStack);
        super.nbtItem.setString("tier", tier.name());
        super.applyID();
    }

    public RandomizationScrollBuilder(ItemStack itemStack) {
        super(NbtTags.RANDOMIZATION_SCROLL_DATA_STRING);
        super.nbtItem = new NBTItem(itemStack);
    }

    public EnchantTier getTier() {
        return EnchantTier.valueOf(super.nbtItem.getString("tier"));
    }
}
