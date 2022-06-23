package net.crankedpvp.crankedmasks.struct;

import com.google.common.collect.Lists;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.crankedmasks.struct.masks.ReindeerMask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@Getter
public enum MaskType {
    SANTA(CC.AquaB + "Santa Mask", Lists.newArrayList(CC.Red + "+2 Max Hearts"), Lists.newArrayList(CC.Gray + "An eerie mask imbued with", CC.Gray + "Christmas Joy that knows", CC.Gray + "who is naughty or nice."),
            "eyJ0aW1lc3RhbXAiOjE1Mzk2ODUyNDc4MjgsInByb2ZpbGVJZCI6ImM3ZmRkYjlhYWRmZDRiZTNiMzI2ZDcwMGRmMjUyZTg4IiwicHJvZmlsZU5hbWUiOiJTYW50YSIsInRleHR1cmVzIjp7IlNLSU4iOnsidXJsIjoiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS8zZjg2NjgyMWJmYmY1MWMwNWZmNzk4YWYxMDk1NzVhZmZhMThjNzc5MTUxODEwYjUyZTk5YzU0N2MzMzc5ZWI3In19fQ==",
            new ReindeerMask()),
    ;

    private String display;

    private List<String> perks;

    private List<String> lore;

    private Mask mask;

    private String texture;

    MaskType(String display, List<String> perks, List<String> lore, String texture, Mask mask) {
        this.display = display;
        this.lore = lore;
        this.perks = perks;
        this.mask = mask;
        this.texture = texture;
    }

    public ItemStack getItem() {
        ItemStack skull = SkullUtils.getSkull(this.texture);
        skull = new ItemBuilder(skull).setName(this.display)
                .addLore(this.perks)
                .addLore(this.lore)
                .addLore("")
                .addLore(CC.translate("&7&oAttach this mask to any helmet"))
                .addLore(CC.translate("&7to give it a visual override!"))
                .addLore("")
                .addLore(CC.translate("&7To equip, place this mask on a helmet."))
                .addLore(CC.translate("&7To remove, right-click helmet while attached."))
                .build();
        NBTItem wrapper = new NBTItem(skull);
        wrapper.setString("cosmicType", "mask");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("maskType", this.name());
        return wrapper.getItem();
    }

    public ItemStack apply(ItemStack item) {
        short durability = item.getDurability();
        short maxDurability = item.getType().getMaxDurability();
        item = new ItemBuilder(item).addLore(CC.translate("&7&lATTACHED: " + this.display + " &f(" + String.join(", ", this.perks) + "&f)")).build();

        NBTItem wrapper = new NBTItem(item);
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("maskType", name());
        return wrapper.getItem();
    }

    public ItemStack remove(ItemStack item) {
        NBTItem nbt = new NBTItem(item);
        NBTCompound cosmicData = nbt.getOrCreateCompound("cosmicData");
        cosmicData.removeKey("maskType");
        item = nbt.getItem();
        List<String> lore = item.getItemMeta().getLore();
        if(lore != null) {
            lore.removeIf(string -> string.startsWith("&7&lATTACHED:"));
            item = new ItemBuilder(item).setLore(lore).build();
        }

        return item;
    }
}
