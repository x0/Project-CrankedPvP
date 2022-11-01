package net.crankedpvp.underworld.struct.player;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.storageutils.gson.annotations.JsonAdapter;
import net.crankedpvp.underworld.struct.typeadapters.EnchantedItemBuilderSerializer;
import net.crankedpvp.underworld.struct.typeadapters.UnderworldPlayerGearSerializer;
import org.bukkit.Material;

@Getter
@Setter
@AllArgsConstructor
public class UnderworldPlayerGear {

    @JsonAdapter(EnchantedItemBuilderSerializer.class)
    private final EnchantedItemBuilder helmet;
    @JsonAdapter(EnchantedItemBuilderSerializer.class)
    private final EnchantedItemBuilder chestplate;
    @JsonAdapter(EnchantedItemBuilderSerializer.class)
    private final EnchantedItemBuilder leggings;
    @JsonAdapter(EnchantedItemBuilderSerializer.class)
    private final EnchantedItemBuilder boots;
    @JsonAdapter(EnchantedItemBuilderSerializer.class)
    private final EnchantedItemBuilder weapon;

    public UnderworldPlayerGear() {
        this.helmet = this.getHelmetItemStack();
        this.chestplate = this.getChestplateItemStack();
        this.leggings = this.getLeggingsItemStack();
        this.boots = this.getBootsItemStack();
        this.weapon = this.getWeaponItemStack();
    }

    private EnchantedItemBuilder getHelmetItemStack() {
        return new EnchantedItemBuilder(new ItemBuilder(Material.LEATHER_HELMET).setUnbreakable(true).setName("&c&lUnderworld Helmet").colorize().build());
    }

    private EnchantedItemBuilder getChestplateItemStack() {
        return new EnchantedItemBuilder(new ItemBuilder(Material.LEATHER_CHESTPLATE).setUnbreakable(true).setName("&c&lUnderworld Chestplate").colorize().build());
    }

    private EnchantedItemBuilder getLeggingsItemStack() {
        return new EnchantedItemBuilder(new ItemBuilder(Material.LEATHER_LEGGINGS).setUnbreakable(true).setName("&c&lUnderworld Leggings").colorize().build());
    }

    private EnchantedItemBuilder getBootsItemStack() {
        return new EnchantedItemBuilder(new ItemBuilder(Material.LEATHER_BOOTS).setUnbreakable(true).setName("&c&lUnderworld Boots").colorize().build());
    }

    private EnchantedItemBuilder getWeaponItemStack() {
        return new EnchantedItemBuilder(new ItemBuilder(Material.GOLD_SWORD).setUnbreakable(true).setName("&c&lUnderworld Sword").colorize().build());
    }
}
