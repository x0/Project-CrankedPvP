package net.crankedpvp.crankedenchants;

import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEquipEvent;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.EnchantmentCache;
import net.crankedpvp.crankedenchants.struct.cache.WeaponEnchantCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorEquipEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.NbtWrapper;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.Set;

import static net.crankedpvp.crankedenchants.struct.NbtTags.ENCHANTS_TAG;

public class CrankedEnchantsAPI {

    public static boolean isRandomEnchantBook(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.BOOK) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.BOOK_DATA_STRING);
    }

    public static boolean itemHasEnchantment(ItemStack itemStack, @NotNull String enchantment) {
        if (ItemUtils.isAirOrNull(itemStack)) return false;
        return NbtWrapper.hasKeyInCompound(itemStack, ENCHANTS_TAG, enchantment);
    }

    public static boolean itemHasEnchantment(ItemStack itemStack, @NotNull Enchantment enchantment) {
        return itemHasEnchantment(itemStack, enchantment.getID());
    }

    public static int getEnchantmentLevelFromItem(@NotNull ItemStack itemStack, @NotNull String enchantment) {
        return NbtWrapper.getIntegerFromCompound(itemStack, ENCHANTS_TAG, enchantment);
    }

    public static int getEnchantmentLevelFromItem(@NotNull ItemStack itemStack, @NotNull Enchantment enchantment) {
        return getEnchantmentLevelFromItem(itemStack, enchantment.getID());
    }

    public static EnchantTier getRandomEnchantBookTier(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        return EnchantTier.valueOf(nbtItem.getString(NbtTags.BOOK_TIER_DATA_STRING).toUpperCase(Locale.ROOT));
    }

    public static boolean isCustomItem(ItemStack itemStack) {
        if (itemStack == null) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return (nbtItem.hasKey(NbtTags.DATA_STRING));
    }

    public static boolean isEnchantBook(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.BOOK) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.ENCHANT_BOOK_DATA_STRING);
    }

    public static boolean isSoulTracker(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.PAPER) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.SOUL_TRACKER_DATA_STRING);
    }

    public static boolean isSecretDust(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.FIREBALL) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.SECRET_DUST_DATA_STRING);
    }

    public static boolean isEnchantmentOrb(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.EYE_OF_ENDER) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.ORB_DATA_STRING);
    }

    public static boolean isSoulGem(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.EMERALD) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.SOUL_GEM_DATA_STRING);
    }

    public static boolean isDust(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.SUGAR && itemStack.getType() != Material.GLOWSTONE_DUST) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.DUST_DATA_STRING);
    }

    public static boolean isInfernalDust(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.REDSTONE) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.INFERNAL_DUST_DATA_STRING);
    }

    public static boolean isBlackScroll(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.INK_SACK) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.BLACK_SCROLL_DATA_STRING);
    }

    public static boolean isHeroicBlackScroll(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.INK_SACK) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.HEROIC_BLACK_SCROLL_DATA_STRING);
    }

    public static boolean isOmniBlackScroll(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.INK_SACK) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.OMNI_BLACK_SCROLL_DATA_STRING);
    }
    public static boolean isWhiteScroll(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.EMPTY_MAP) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.WHITE_SCROLL_DATA_STRING);
    }

    public static boolean isTransmogScroll(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.PAPER) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.TRANSMOG_SCROLL_DATA_STRING);
    }

    public static boolean isRandomizationScroll(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.PAPER) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.RANDOMIZATION_SCROLL_DATA_STRING);
    }

    public static boolean isSoulPearl(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.ENDER_PEARL) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.SOUL_PEARL_DATA_STRING);
    }

    public static boolean isRenameTag(ItemStack itemStack) {
        if (itemStack == null) return false;
        if (itemStack.getType() != Material.NAME_TAG) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getString(NbtTags.DATA_STRING).equals(NbtTags.RENAME_TAG_DATA_STRING);
    }

    public static Set<Enchantment> getEnchantments(Player player) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.getEnchants();
    }

    public static void addEnchantmentToPlayer(Player player, Enchantment enchantment, int level) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        enchantmentCache.addEnchantment(enchantment, level);
    }

    public static void removeEnchantmentFromPlayer(Player player, Enchantment enchantment, int level) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        enchantmentCache.removeEnchantment(enchantment, level);
    }

    public static boolean hasEnchantment(Player player, Enchantment enchantment) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.hasEnchantment(enchantment);
    }

    public static boolean hasEnchantment(Player player, String enchantmentID) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.hasEnchantment(enchantmentID);
    }

    public static Integer getEnchantmentLevel(Player player, Enchantment enchantment) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.getEnchantInfo(enchantment).getLevel();
    }

    public static Integer getEnchantmentLevel(Player player, String enchantmentID) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.getEnchantInfo(enchantmentID).getLevel();
    }

    public static Integer getEnchantmentAmount(Player player, Enchantment enchantment) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.getEnchantInfo(enchantment).getAmount();
    }

    public static Integer getEnchantmentAmount(Player player, String enchantmentID) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.getEnchantInfo(enchantmentID).getAmount();
    }

    public static EnchantInfo getEnchantmentInfo(Player player, Enchantment enchantment) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.getEnchantInfo(enchantment);
    }

    public static EnchantInfo getEnchantmentInfo(Player player, String enchantmentID) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        return enchantmentCache.getEnchantInfo(enchantmentID);
    }

    private static EnchantmentCache getEnchantCache(Player player) {
        EnchantmentCache enchantmentCache = (EnchantmentCache) CacheManager.getInstance().getCachedPlayer(player).getCache(NbtTags.ENCHANTMENT_CACHE_ID);

        if (enchantmentCache == null) {
            enchantmentCache = (EnchantmentCache) CacheManager.getInstance().getCachedPlayer(player).registerCache(new EnchantmentCache());
        }

        return enchantmentCache;
    }

    public static void clearEnchantsFromCache(Player player) {
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        enchantmentCache.clearEnchantments();
    }

    public static void clearEnchantsFromCacheFromOneArmorItem(Player player, ItemStack itemStack) {
        if (!ItemUtils.isArmor(itemStack)) return;
        EnchantmentCache enchantmentCache = getEnchantCache(player);
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
        enchantedItemBuilder.getEnchantments().forEach((enchantment, level) -> {
            enchantmentCache.removeEnchantment(enchantment, level);
            if (enchantment instanceof ArmorEquipEventEnchant) {
                ArmorEquipEventEnchant equipEventEnchant = ((ArmorEquipEventEnchant) enchantment);
                equipEventEnchant.runArmorUnEquipEvent(player, level);
            }
        });
    }

    public static void reprocEnchants(Player player) {
        if (player == null || player.isDead()) return;
        clearEnchantsFromCache(player);
        PotionEffectUtils.clearPlayerEffects(player);
        for (ItemStack itemStack : player.getInventory().getArmorContents()) {
            if (!ItemUtils.isEnchantable(itemStack)) continue;
            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
            enchantedItemBuilder.getEnchantments().forEach((enchant, level) -> {
                if (enchant instanceof ArmorEquipEventEnchant) {
                    EnchantProcEvent procEvent = new EnchantProcOnEquipEvent(player, enchant, level);
                    Bukkit.getPluginManager().callEvent(procEvent);
                    if(procEvent.isCancelled()) return;
                    ((ArmorEquipEventEnchant) enchant).runArmorEquipEvent(player, level);
                }
                addEnchantmentToPlayer(player, enchant, level);
            });
        }
    }

    public static void reprocEnchantsFromOneArmorItem(Player player, ItemStack itemStack) {
        if (player == null || player.isDead()) return;
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
        enchantedItemBuilder.getEnchantments().forEach((enchant, level) -> {
            if (enchant instanceof ArmorEquipEventEnchant) {
                EnchantProcEvent procEvent = new EnchantProcOnEquipEvent(player, enchant, level);
                Bukkit.getPluginManager().callEvent(procEvent);
                if(procEvent.isCancelled()) return;
                ((ArmorEquipEventEnchant) enchant).runArmorEquipEvent(player, level);
            }
            addEnchantmentToPlayer(player, enchant, level);
        });
    }

    public static WeaponEnchantCache getWeaponEnchantCache(Player player) {
        WeaponEnchantCache enchantmentCache = (WeaponEnchantCache) CacheManager.getInstance().getCachedPlayer(player).getCache(NbtTags.WEAPON_ENCHANTMENT_CACHE_ID);

        if (enchantmentCache == null) {
            enchantmentCache = (WeaponEnchantCache) CacheManager.getInstance().getCachedPlayer(player).registerCache(new WeaponEnchantCache());
        }

        return enchantmentCache;
    }

    public static Set<Enchantment> getWeaponEnchantments(Player player) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        return enchantmentCache.getEnchants();
    }

    public static void addWeaponEnchantmentToPlayer(Player player, Enchantment enchantment, int level) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        enchantmentCache.addEnchantment(enchantment, level);
    }

    public static void removeEnchantmentFromPlayer(Player player, Enchantment enchantment) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        enchantmentCache.removeEnchantment(enchantment);
    }

    public static boolean hasWeaponEnchantment(Player player, Enchantment enchantment) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        return enchantmentCache.hasEnchantment(enchantment);
    }

    public static boolean hasWeaponEnchantment(Player player, String enchantmentID) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        return enchantmentCache.hasEnchantment(enchantmentID);
    }

    public static Integer getWeaponEnchantmentLevel(Player player, Enchantment enchantment) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        return enchantmentCache.getEnchantLevel(enchantment);
    }

    public static int getWeaponSlot(Player player) {
        return getWeaponEnchantCache(player).getSwordSlot();
    }

    public static Integer getWeaponEnchantmentLevel(Player player, String enchantmentID) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        return enchantmentCache.getEnchantLevel(enchantmentID);
    }

    public static void cacheWeaponEnchants(Player player, EnchantedItemBuilder enchantedItemBuilder) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        enchantmentCache.clearEnchantments();
        enchantedItemBuilder.getEnchantments().forEach(enchantmentCache::addEnchantment);
        enchantmentCache.setSwordSlot(player.getInventory().getHeldItemSlot());
        enchantmentCache.updateTime();
    }

    public static void cacheWeaponEnchants(Player player, ItemStack itemStack) {
        WeaponEnchantCache enchantmentCache = getWeaponEnchantCache(player);
        enchantmentCache.clearEnchantments();

        for (String enchantID : NbtWrapper.getKeysFromCompound(itemStack, ENCHANTS_TAG)) {
            enchantmentCache.addEnchantment(enchantID, NbtWrapper.getIntegerFromCompound(itemStack, ENCHANTS_TAG, enchantID));
        }

        enchantmentCache.setSwordSlot(player.getInventory().getHeldItemSlot());
        enchantmentCache.updateTime();
    }
}
