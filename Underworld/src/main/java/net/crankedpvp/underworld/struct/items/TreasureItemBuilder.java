package net.crankedpvp.underworld.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.items.CustomItem;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class TreasureItemBuilder extends CustomItem {

    public TreasureItemBuilder(int tier) {
        super("underworld-treasure-item");

        Material material = this.getMaterialByTier(tier);
        ItemStack itemStack = new ItemBuilder(material)
                .setName("&f&ki&r&c☣&f&ki&r &4&lNecrotic Treasures &f&ki&r&c☣&f&ki&r")
                .setLore(
                        "&7Right-Click this lootbag to receive",
                        "&7between &f1 &7and &f4 &7random &frewards &7in",
                        "&7relation to the &cunderworld &7tier.",
                        "",
                        "&c&lInformation",
                        " &f• &7Necrotic Treasure Tier: &c" + RomanNumeral.convertToRoman(tier),
                        " &f• &7Reward Chance: &c100%",
                        "",
                        "&4(!) &7Acquired from chests in &c/underworld"
                )
                .colorize()
                .build();
        super.nbtItem = new NBTItem(itemStack);
        super.nbtItem.setInteger("treasureLevel", tier);
        super.applyID();
    }

    public TreasureItemBuilder(ItemStack itemStack) {
        super("underworld-treasure-item");
        this.nbtItem = new NBTItem(itemStack);
    }

    public void setTier(int tier) {
        this.nbtItem.setInteger("treasureLevel", tier);
    }

    public int getTier() {
        return this.nbtItem.getInteger("treasureLevel");
    }

    public LootTableType getLootTableType(int tier) {
        return LootTableType.valueOf("UNDERWORLD_TIER_" + tier);
    }

    public LootTableType getLootTableType() {
        return LootTableType.valueOf("UNDERWORLD_TIER_" + this.getTier());
    }


    private Material getMaterialByTier(int tier) {
        return getLootTableType(tier).getMaterial();
    }




}
