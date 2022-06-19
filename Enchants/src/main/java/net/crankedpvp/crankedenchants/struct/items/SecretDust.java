package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class SecretDust extends CustomItem {

    public SecretDust(EnchantTier enchantTier, int maxPercent) {
        super(NbtTags.SECRET_DUST_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.FIREBALL)
                .setName(enchantTier.getColor() + enchantTier.getFormatedName() + " Secret Dust &7(Right Click)")
                .addLore(
                        "&aSuccess: +0-" + maxPercent + "%",
                        "&7Contains: &bMagic, &ePrimal,&7 or &fMystery&7 dust.",
                        "&7An unidentified satchel of dust."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("dust-tier", enchantTier.name());
        nbtItem.setInteger("dust-max-percent", maxPercent);
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public SecretDust(ItemStack itemStack) {
        super(NbtTags.SECRET_DUST_DATA_STRING);
        super.nbtItem = new NBTItem(itemStack);
    }

    public int getMaxPercent() {
        return nbtItem.getInteger("dust-max-percent");
    }

    public EnchantTier getEnchantTier() {
        return EnchantTier.valueOf(nbtItem.getString("dust-tier"));
    }

    public int generateRandomPercent() {
        Random random = new Random();
        return random.nextInt(this.getMaxPercent() + 1) + 1;
    }

    public ItemStack getDust() {
        if (Math.random() < 0.7) return MiscItems.getMysteryDust();
        return new DustBuilder(this.getEnchantTier(), this.generateRandomPercent()).build();
    }
}
