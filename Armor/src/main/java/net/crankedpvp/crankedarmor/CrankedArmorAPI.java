package net.crankedpvp.crankedarmor;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.modifiers.AttributeModifier;
import net.crankedpvp.crankedutils.modifiers.ModifierType;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;

import java.util.Collections;
import java.util.Objects;

public class CrankedArmorAPI {

    public static boolean isHeroicArmorUpgrade(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasKey("crankedCustomItem")) return false;
        return Objects.equals(nbtItem.getString("crankedCustomItem"), "heroicArmorUpgrade");
    }

    public static boolean isHeroicWeaponUpgrade(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasKey("crankedCustomItem")) return false;
        return Objects.equals(nbtItem.getString("crankedCustomItem"), "heroicWeaponUpgrade");
    }

    public static boolean isHeroicHookUpgrade(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasKey("crankedCustomItem")) return false;
        return Objects.equals(nbtItem.getString("crankedCustomItem"), "heroicHookUpgrade");
    }

    public static boolean isArmorHeroic(ItemStack itemStack) {
        if(!isArmorSet(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getBoolean("heroic");
    }

    public static boolean isWeaponHeroic(ItemStack itemStack) {
        if(!ItemUtils.isWeapon(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getBoolean("heroic");
    }

    public static boolean isArmorSet(ItemStack itemStack) {
        if(!ItemUtils.isArmor(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        NBTCompound cosmicData = nbtItem.getCompound("cosmicData");
        if(cosmicData == null) return false;
        return cosmicData.hasKey("armorSetType");
    }

    public static boolean isWeapon(ItemStack itemStack) {
        if(!ItemUtils.isWeapon(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.hasKey("weaponType");
    }



    public static ArmorSet getArmorSetFromHeroicArmorUpgrade(ItemStack itemStack) {
        if(!isHeroicArmorUpgrade(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(nbtItem.getString("heroicType"));
    }

    public static ArmorSet getArmorSetFromHeroicWeaponUpgrade(ItemStack itemStack) {
        if(!isHeroicWeaponUpgrade(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(nbtItem.getString("heroicType"));
    }

    public static ArmorSet getArmorSetFromHeroicHookUpgrade(ItemStack itemStack) {
        if(!isHeroicHookUpgrade(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(nbtItem.getString("heroicType"));
    }

    public static ArmorSet getSetTypeOnItem(ItemStack item) {
        if (item == null || item.getType() == Material.AIR)
            return null;
        NBTItem wrapper = new NBTItem(item);
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        return cosmicData.hasKey("armorSetType") ? ArmorSetRegister.getInstance().getArmorSetFromID(cosmicData.getString("armorSetType")) : null;
    }

    public static boolean hasSetTypeOnItem(ItemStack item) {
        if (item == null || item.getType() == Material.AIR)
            return false;
        NBTItem wrapper = new NBTItem(item);
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        return cosmicData.hasKey("armorSetType");
    }

    public static ArmorSet getCurrentArmorSet(Player player) {
        CachedPlayer cachedPlayer = CacheManager.getInstance().getCachedPlayer(player);
        if (cachedPlayer == null) return null;
        ArmorSetCache cache = (ArmorSetCache) cachedPlayer.getCache("armor_set");
        if (cache == null) return null;
        return cache.getCurrentArmorSet();
    }

    public static ArmorSet getArmorSetFromWeaponInHand(Player player) {
        if(player == null) return null;
        if(ItemUtils.isAirOrNull(player.getItemInHand())) return null;
        NBTItem nbtItem = new NBTItem(player.getItemInHand());
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return null;
        if(!nbtCompound.hasKey("weaponType")) return null;
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(nbtCompound.getString("weaponType"));
    }

    public static ArmorSet getArmorSetFromWeaponTypeOfItem(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return null;
        if(!nbtCompound.hasKey("weaponType")) return null;
        return CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(nbtCompound.getString("weaponType"));
    }

    public static void refreshArmorSets(Player player) {
        CachedPlayer armorSetPlayer = CrankedUtils.getInstance().getCacheManager().getCachedPlayer(player);
        ArmorSetCache cache = (ArmorSetCache) (armorSetPlayer.hasCache("armor_set") ? armorSetPlayer.getCache("armor_set") : armorSetPlayer.registerCache(new ArmorSetCache(player)));
        cache.getArmorSets().keySet().forEach(toRemove -> toRemove.onUnequip(player));
        cache.setCurrentArmorSet(null);
        cache.getArmorSets().clear();

        ItemStack[] armor = player.getInventory().getArmorContents();

        for (ItemStack item : armor) {
            if (item == null) continue;
            if (item.getType() == Material.AIR) continue;

            if (hasSetTypeOnItem(item)) {
                ArmorSet set = getSetTypeOnItem(item);
                //cache.removeArmorSet(set);
                //set.onUnequip(player);
                cache.addArmorSet(set);
                //set.onEquip(player);
            }

        }
    }

    public static boolean isPlayersWeaponSameAsSet(Player player) {
        if(getArmorSetFromWeaponInHand(player) == null) return false;
        if(getCurrentArmorSet(player) == null) return false;
        return Objects.equals(getArmorSetFromWeaponInHand(player), getCurrentArmorSet(player));
    }

    public static int getArmorStrengthFromItem(Material material) {
        switch(material) {
            case GOLD_HELMET:
            case GOLD_BOOTS:
            case DIAMOND_HELMET:
            case DIAMOND_BOOTS:
                return 3;
            case DIAMOND_CHESTPLATE:
            case GOLD_CHESTPLATE:
            case CHAINMAIL_CHESTPLATE:
                return 8;
            case DIAMOND_LEGGINGS:
            case GOLD_LEGGINGS:
            case CHAINMAIL_LEGGINGS:
                return 6;
            default:
                return 0;
        }
    }

    public static ItemStack addWineArmorOverride(ItemStack itemStack, int amount) {
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setInteger("wine-armor-override", amount);
        return nbtItem.getItem();
    }

    public static ItemStack heroifyArmor(ItemStack oldItemStack, ArmorSet armorSet) {
        ItemStack itemStack = oldItemStack.clone();
        if(!(armorSet instanceof Heroic)) return itemStack;
        itemStack.setDurability((short) 0);
        Material material = itemStack.getType();
        itemStack.setType(Material.getMaterial("LEATHER_" + itemStack.getType().name().split("_")[1]));
        LeatherArmorMeta leatherArmorMeta = (LeatherArmorMeta) itemStack.getItemMeta().clone();
        leatherArmorMeta.setColor(((Heroic) armorSet).getColor());
        leatherArmorMeta.spigot().setUnbreakable(true);
        leatherArmorMeta.addItemFlags(ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ATTRIBUTES);
        itemStack.setItemMeta(leatherArmorMeta);
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setBoolean("heroic", true);
        nbtItem.setInteger("wine-armor-override", getArmorStrengthFromItem(material));
        return addLore(nbtItem.getItem()).clone();
    }

    public static ItemStack heroifyWeapon(ItemStack itemStack, ArmorSet armorSet) {
        return heroifyWeapon(itemStack);
    }

    public static ItemStack heroifyHook(ItemStack itemStack, ArmorSet armorSet) {
        return heroifyHook(itemStack);
    }

    public static ItemStack heroifyWeapon(ItemStack itemStack) {
        itemStack.setDurability((short) 0);
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        itemBuilder.setUnbreakable(true);
        itemBuilder.addItemFlag(ItemFlag.HIDE_ATTRIBUTES);
        itemBuilder.addItemFlag(ItemFlag.HIDE_UNBREAKABLE);
        itemBuilder.setType(Material.getMaterial("GOLD_" + itemStack.getType().name().split("_")[1]));
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setBoolean("heroic", true);
        ItemStack finalItem = addLore(nbtItem.getItem());
        Pair<ModifierType, Double> modifierTypePair = new Pair<>(ModifierType.ATTACK_DAMAGE, 7D);
        return AttributeModifier.applyModifications(finalItem, Collections.singletonList(modifierTypePair)).clone();
    }

    public static ItemStack heroifyHook(ItemStack itemStack) {
        itemStack.setDurability((short) 0);
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        itemBuilder.setName(itemBuilder.getItemMeta().getDisplayName().replace("Diamond", "Golden"));
        itemBuilder.setUnbreakable(true);
        itemBuilder.addItemFlag(ItemFlag.HIDE_ATTRIBUTES);
        itemBuilder.addItemFlag(ItemFlag.HIDE_UNBREAKABLE);
        itemBuilder.setType(Material.getMaterial("GOLD_" + itemStack.getType().name().split("_")[1]));
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setBoolean("heroic", true);
        ItemStack finalItem = addLore(nbtItem.getItem());
        Pair<ModifierType, Double> modifierTypePair = new Pair<>(ModifierType.ATTACK_DAMAGE, 7D);
        return AttributeModifier.applyModifications(finalItem, Collections.singletonList(modifierTypePair)).clone();
    }

    private static ItemStack addLore(ItemStack itemStack) {
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        itemBuilder.addLoreLine("");
        itemBuilder.addLoreLine("&4This item is stronger than diamond.");
        return itemBuilder.colorize().build();
    }

    public static boolean canUseBardEffects(Player player) {
        if(StarItemsAPI.playerHasStarItem(player, "portablebard")) return true;
        ArmorSet armorSet = getCurrentArmorSet(player);
        if(armorSet == null) return false;
        return armorSet.getID().equals("bard");
    }

    public static boolean canUseMageEffects(Player player) {
        if(StarItemsAPI.playerHasStarItem(player, "portablemage")) return true;
        ArmorSet armorSet = getCurrentArmorSet(player);
        if(armorSet == null) return false;
        return armorSet.getID().equals("mage");
    }
}
