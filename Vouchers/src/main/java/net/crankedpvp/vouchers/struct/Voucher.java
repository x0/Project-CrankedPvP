package net.crankedpvp.vouchers.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@Getter @AllArgsConstructor
public class Voucher {
    private final String id;
    private final Material material;
    private final String displayName;
    private final List<String> displayLore;
    private final boolean glowing;
    private final List<String> executeCommands;
    private final List<String> blockedPermissions;
    private final List<String> messages;

    public ItemStack createVoucherItem(int amount) {
        ItemBuilder itemBuilder = new ItemBuilder(material, amount, (short)0, displayName).setLore(getDisplayLore());
        if(this.glowing) itemBuilder.setGlowing();
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "voucher");
        nbtItem.setString("voucherType", getId());
        return nbtItem.getItem();
    }

    public ItemStack createVoucherItem() {
        return createVoucherItem(1);
    }
}
