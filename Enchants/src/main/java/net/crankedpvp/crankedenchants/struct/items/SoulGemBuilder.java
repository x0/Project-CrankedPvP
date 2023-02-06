package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

public class SoulGemBuilder extends CustomItem {

    public SoulGemBuilder(int soulAmount) {
        super(NbtTags.SOUL_GEM_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.EMERALD)
                .setName(this.getSoulGemName(soulAmount))
                .addLore(
                        "",
                        "&fUse this gem to go into &e&lSoul mode&f.",
                        "&fWhile in Soul Mode. all your &nactive&r",
                        "&dSoul&f enchants will start proc-ing.",
                        "&fThe amount of souls will drain as",
                        "&fenchants proc successfully",
                        "",
                        "&7Use &6&n/splitsouls&r &7with this item",
                        "&7to split souls off of it.",
                        "",
                        "&7Place me on another &6&lSoul Gems&7 to",
                        "&7combine the amount of Souls."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setInteger("soul-amount", soulAmount);
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public SoulGemBuilder(ItemStack itemStack) {
        super(NbtTags.SOUL_GEM_DATA_STRING);
        this.nbtItem = new NBTItem(itemStack);
    }

    public int getSouls() {
        return super.nbtItem.getInteger("soul-amount");
    }

    public SoulGemBuilder setSouls(int soulAmount) {
        this.nbtItem.setInteger("soul-amount", soulAmount);
        this.updateSoulAmountName();
        return this;
    }

    public SoulGemBuilder addSouls(int amount) {
        this.setSouls(this.getSouls() + amount);
        return this;
    }

    public SoulGemBuilder removeSouls(int amount) {
        if (this.getSouls() - amount <= 0) {
            this.setSouls(0);
            return this;
        }

        this.setSouls(this.getSouls() - amount);
        return this;
    }

    public void updateSoulAmountName() {
        this.nbtItem = new NBTItem(new ItemBuilder(this.nbtItem.getItem())
                .setName(this.getSoulGemName(this.getSouls()))
                .build());
    }

    private String getSoulGemName(int soulAmount) {
        return CC.translate("&8» &6&lSoul Gem [" + getColor(soulAmount) + soulAmount + "&6&l] &8«");
    }

    private static String getColor(int amount) {
        if (amount >= 20000) {
            return ChatColor.DARK_PURPLE.toString();
        }
        if (amount >= 5000) {
            return ChatColor.DARK_RED.toString();
        }
        if (amount >= 1000) {
            return ChatColor.RED.toString();
        }
        if (amount >= 500) {
            return ChatColor.BLUE.toString();
        }
        if (amount >= 100) {
            return ChatColor.GREEN.toString();
        }
        if (amount >= 0) {
            return ChatColor.WHITE.toString();
        }
        return "";
    }
}
