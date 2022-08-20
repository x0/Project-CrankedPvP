package net.crankedpvp.crankedutils.utils.items;

import org.apache.commons.lang.StringUtils;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class ItemUtils {

    private ItemUtils() {

    }

    public static String getDisplayName(ItemStack is) {
        return is.hasItemMeta() && is.getItemMeta().hasDisplayName() ? is.getItemMeta().getDisplayName() : StringUtils.capitaliseAllWords(is.getType().name().toLowerCase().replace("_", " "));
    }
    public static boolean isBoots(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && (itemStack.getType().name().contains("_BOOTS")));
    }

    public static boolean isLeggings(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && (itemStack.getType().name().contains("_LEGGINGS")));
    }

    public static boolean isChestplate(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && (itemStack.getType().name().contains("_CHESTPLATE")));
    }

    public static boolean isHelmet(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && (itemStack.getType().name().contains("_HELMET")));
    }

    public static boolean isArmor(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && (itemStack
                .getType().name().contains("_HELMET") || itemStack
                .getType().name().contains("_CHESTPLATE") || itemStack
                .getType().name().contains("_LEGGINGS") || itemStack
                .getType().name().contains("_BOOTS")));
    }

    public static boolean isTool(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && (itemStack
                .getType().name().contains("_SHOVEL") || itemStack
                .getType().name().contains("_HOE") || itemStack
                .getType().name().contains("_PICKAXE")));
    }

    public static boolean isWeapon(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && (itemStack
                .getType().name().contains("_SWORD") || itemStack
                .getType().name().contains("_AXE")));
    }

    public static boolean isSword(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && itemStack
                .getType().name().contains("_SWORD"));
    }

    public static boolean isAxe(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && itemStack
                .getType().name().contains("_AXE"));
    }

    public static boolean isEnchantable(ItemStack itemStack) {
        if (isAirOrNull(itemStack)) return false;
        return (isTool(itemStack) ||
                isArmor(itemStack) ||
                isWeapon(itemStack) ||
                itemStack.getType() == Material.BOW);
    }

    public static boolean isSkull(ItemStack itemStack) {
        return (!isAirOrNull(itemStack) && itemStack.getType() == Material.SKULL_ITEM);
    }

    public static boolean isAirOrNull(ItemStack item){
        return item == null || item.getType().equals(Material.AIR);
    }

    public static ItemStack decreaseItemStackAmountByOne(ItemStack itemStack) {
        if (itemStack.getAmount() == 1) return null;

        itemStack.setAmount(itemStack.getAmount() - 1);
        return itemStack;
    }
}
