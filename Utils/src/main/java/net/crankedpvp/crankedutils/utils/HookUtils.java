package net.crankedpvp.crankedutils.utils;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.modifiers.AttributeModifier;
import net.crankedpvp.crankedutils.modifiers.ModifierType;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.Collections;

public class HookUtils {
    public static String NBT_STRING = "hookItem";
    public static String NBT_KEY = "hookItem";

    public static ItemStack applyHookData(ItemStack itemStack) {
        if(!itemStack.getType().name().endsWith("_HOE")) return null;
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        itemBuilder.addLore(Arrays.asList("", "&7A powerful hoe that has the ability", "&7to harness Axe & Sword enchants."));
        NBTItem wrapper = new NBTItem(itemBuilder.colorize().build());
        wrapper.setString(NBT_KEY, NBT_STRING);
        ItemStack finalItem = wrapper.getItem();
        Pair<ModifierType, Double> modifierTypePair = new Pair<>(ModifierType.ATTACK_DAMAGE, 7D);
        finalItem = AttributeModifier.applyModifications(finalItem, Collections.singletonList(modifierTypePair));
        return finalItem;
    }
}
