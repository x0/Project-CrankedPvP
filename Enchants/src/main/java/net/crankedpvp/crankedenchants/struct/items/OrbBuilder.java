package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Locale;
import java.util.UUID;

public class OrbBuilder extends CustomItem {

    public OrbBuilder(OrbType orbType, int slots, int successRate) {
        super(NbtTags.ORB_DATA_STRING);

        String loreFix = orbType == OrbType.ARMOR ? "slots on a piece of armor by " : "slots on a weapon by ";

        ItemStack itemStack = new ItemBuilder(Material.EYE_OF_ENDER)
                .setName("&6&l" + orbType.getFancyName() + " Enchantment Orb [&a&n" + slots + "&6&l]")
                .addLore(
                        "&a" + successRate + "% Success Rate",
                        "",
                        "&6+" + (slots - 9) + " Enchantment Slot",
                        "&6" + slots + " Max Enchantment Slots",
                        "",
                        "&eIncrease the amount of enchantment",
                        "&e" + loreFix + (slots - 9) + ".",
                        "&eUp to a maximum of " + slots + ".",
                        "&7Drag n' Drop onto " + orbType.name().toLowerCase(Locale.ROOT) + " to apply."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setInteger(NbtTags.SUCCESS_RATE_STRING, successRate);
        nbtItem.setInteger(NbtTags.SLOTS_AMOUNT_STRING, slots);
        nbtItem.setString(NbtTags.ORB_TYPE_STRING, orbType.name());
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public OrbBuilder(ItemStack itemStack) {
        super(NbtTags.ORB_DATA_STRING);
        super.nbtItem = new NBTItem(itemStack);
    }

    public int getSlots() {
        return this.nbtItem.getInteger(NbtTags.SLOTS_AMOUNT_STRING);
    }

    public int getSuccessRate() {
        return this.nbtItem.getInteger(NbtTags.SUCCESS_RATE_STRING);
    }

    public OrbBuilder setSuccessRate(int successRate) {
        this.nbtItem.setInteger(NbtTags.SUCCESS_RATE_STRING, successRate);

        this.nbtItem = new NBTItem(new ItemBuilder(this.nbtItem.getItem())
                .setLoreLine("&a" + successRate + "% Success Rate", 0)
                .colorize()
                .build());
        return this;
    }

    public OrbBuilder addSuccessRate(int amount) {
        this.setSuccessRate(Math.min(100, this.getSuccessRate() + amount));
        return this;
    }

    public OrbType getOrbType() {
        return OrbType.valueOf(this.nbtItem.getString(NbtTags.ORB_TYPE_STRING));
    }

    public enum OrbType {
        WEAPON(EnchantType.WEAPON),
        ARMOR(EnchantType.ARMOR);

        final EnchantType applicableItems;

        OrbType(EnchantType applicableItems) {
            this.applicableItems = applicableItems;
        }

        public boolean canBeAppliedToItem(ItemStack itemStack) {
            return this.applicableItems.getItems().contains(itemStack.getType());
        }

        public String getFancyName() {
            return StringUtils.toNiceString(this.name());
        }
    }
}
