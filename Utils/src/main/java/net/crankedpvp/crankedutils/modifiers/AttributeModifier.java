package net.crankedpvp.crankedutils.modifiers;

import net.minecraft.server.v1_8_R3.*;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;

public class AttributeModifier {

    public static ItemStack applyModification(ItemStack itemStack, ModifierType modifierType, double amount) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(itemStack);
        NBTTagCompound compound = nmsStack.getTag();
        if (compound == null) {
            compound = new NBTTagCompound();
            nmsStack.setTag(compound);
            compound = nmsStack.getTag();
        }
        NBTTagList modifiers = new NBTTagList();
        NBTTagCompound healthboost = new NBTTagCompound();
        healthboost.set("AttributeName", new NBTTagString(modifierType.getModifier()));
        healthboost.set("Name", new NBTTagString(modifierType.getModifier()));
        healthboost.set("Amount", new NBTTagDouble(amount));
        healthboost.set("Operation", new NBTTagInt(0));
        healthboost.set("UUIDLeast", new NBTTagInt(894654));
        healthboost.set("UUIDMost", new NBTTagInt(2872));
        modifiers.add(healthboost);
        compound.set("AttributeModifiers", modifiers);
        nmsStack.setTag(compound);
        return CraftItemStack.asBukkitCopy(nmsStack);
    }

}
