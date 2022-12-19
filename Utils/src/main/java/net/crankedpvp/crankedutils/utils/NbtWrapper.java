package net.crankedpvp.crankedutils.utils;

import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.minecraft.server.v1_8_R3.NBTTagString;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;

import java.util.Set;

public class NbtWrapper {

    public static boolean hasNBTTag(ItemStack item, String key) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tagCompound = nmsStack.getTag();
        if (tagCompound == null) return false;
        if (tagCompound.getString(key).equalsIgnoreCase("")) {
            return false;
        }

        return tagCompound.getString(key) != null;
    }

    public static ItemStack setNBTTag(ItemStack item, String tagName, String value) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tagCompound = (nmsStack.hasTag()) ? nmsStack.getTag() : new NBTTagCompound();
        tagCompound.set(tagName, new NBTTagString(value));
        item = CraftItemStack.asBukkitCopy(nmsStack);
        return item;
    }

    public static String getNBTTag(ItemStack item, String key) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tagCompound = nmsStack.getTag();
        if (tagCompound == null) return null;
        return tagCompound.getString(key);
    }

    public static boolean hasCompound(ItemStack item, String compound) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        if (!nmsStack.hasTag()) return false;
        NBTTagCompound tagCompound = nmsStack.getTag().getCompound(compound);
        return tagCompound != null;
    }

    public static Set<String> getKeysFromCompound(ItemStack item, String compound) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tagCompound = nmsStack.getTag().getCompound(compound);
        return tagCompound.c();
    }

    public static boolean hasKeyInCompound(ItemStack item, String compound, String key) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        if (!nmsStack.hasTag()) return false;
        NBTTagCompound tagCompound = nmsStack.getTag().getCompound(compound);
        if (tagCompound == null) return false;
        return tagCompound.hasKey(key);
    }

    public static String getStringFromCompound(ItemStack item, String compound, String key) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tagCompound = nmsStack.getTag().getCompound(compound);
        return tagCompound.getString(key);
    }

    public static Integer getIntegerFromCompound(ItemStack item, String compound, String key) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tagCompound = nmsStack.getTag().getCompound(compound);
        return tagCompound.getInt(key);
    }
}