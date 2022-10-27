package net.crankedpvp.crankedenchants.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Getter
public class InfernalDustBuilder extends CustomItem {

    public InfernalDustBuilder(EnchantTier enchantTier) {
        super(NbtTags.INFERNAL_DUST_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.REDSTONE)
                .setName("&4&lInfernal Dust &8(" + enchantTier.getColor() + enchantTier.getFormatedName() + "&8)")
                .addLore(
                        "&7Apply to a " + enchantTier.getColor() + enchantTier.getFormatedName() + " &7Enchanted Book",
                        "&7to set the success rate to " + enchantTier.getColor() + "100%",
                        "",
                        "&7Place dust on an enchantment book"
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setString("dust-tier", enchantTier.name());
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public InfernalDustBuilder(ItemStack itemStack) {
        super(NbtTags.INFERNAL_DUST_DATA_STRING);
        this.nbtItem = new NBTItem(itemStack);
    }

    public EnchantTier getEnchantTier() {
        return EnchantTier.valueOf(this.nbtItem.getString("dust-tier"));
    }
}
