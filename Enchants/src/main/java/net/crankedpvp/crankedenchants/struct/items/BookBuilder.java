package net.crankedpvp.crankedenchants.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class BookBuilder extends CustomItem {

    private int success;
    private int destroy;

    public BookBuilder(Enchantment enchantment, int level) {
        super(NbtTags.ENCHANT_BOOK_DATA_STRING);
        this.success = generateChanceSuccess(enchantment);
        this.destroy = generateChanceDestroy(enchantment);

        List<String> description = enchantment.getDescription().stream().map(str -> "&f" + str).collect(Collectors.toList());

        ItemStack itemStack = new ItemBuilder(Material.BOOK,
                enchantment.getTier().getColor() + "&l&n" + enchantment.getName() + " " + RomanNumeral.convertToRoman(level),
                "&a" + success + "% Success Rate",
                "&c" + destroy + "% Destroy Rate",
                "&6Max Level: &f" + enchantment.getMax(),
                "&7")
                .addLore(description)
                .addLore("&7",
                "&fStackable: " + (enchantment.isStackable() ? "&aYes" : "&cNo"),
                "&7" + enchantment.getType().getFormatedName() + " Enchantment",
                "&7Drag n' Drop onto an item to enchant it.").colorize().build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setString("enchantment", enchantment.getID());
        nbtItem.setInteger("level", level);
        nbtItem.setInteger("dust-value", generateDustValue());
        nbtItem.setInteger(NbtTags.SUCCESS_RATE_STRING, success);
        nbtItem.setInteger(NbtTags.DESTROY_RATE_STRING, destroy);
        this.nbtItem = nbtItem;
        super.applyID();
    }

    public BookBuilder(Enchantment enchantment) {
        this(enchantment, enchantment.getMax());
        //this(enchantment, ThreadLocalRandom.current().nextInt(1, enchantment.getMax() + 1));
    }

    public BookBuilder(ItemStack itemStack) {
        super(NbtTags.ENCHANT_BOOK_DATA_STRING);
        this.nbtItem = new NBTItem(itemStack);

        this.success = this.getSuccessRate();
        this.destroy = this.getDestroyRate();
    }

    public BookBuilder(NBTItem nbtItem) {
        super(NbtTags.ENCHANT_BOOK_DATA_STRING);
        this.nbtItem = nbtItem;

        this.success = this.getSuccessRate();
        this.destroy = this.getDestroyRate();
    }

    private int generateChanceDestroy(Enchantment enchantment) {
        //return ThreadLocalRandom.current().nextInt(70, 101);
        switch (enchantment.getTier()) {
            case SOUL:
                return ThreadLocalRandom.current().nextInt(0, 40);
            case HEROIC:
                return ThreadLocalRandom.current().nextInt(0, 75);
            case CURSED:
                return ThreadLocalRandom.current().nextInt(0, 35);
            default:
                return 0;
        }
    }

    private int generateChanceSuccess(Enchantment enchantment) {
        switch (enchantment.getTier()) {
            case SOUL:
                return ThreadLocalRandom.current().nextInt(50, 101);
            case HEROIC:
                return ThreadLocalRandom.current().nextInt(35, 101);
            case CURSED:
                return ThreadLocalRandom.current().nextInt(65, 101);
            default:
                return 100;
        }

    }

    private int generateDustValue() {
        Random random = new Random();
        return random.nextInt(16);
    }

    public int getDustValue() {
        return this.nbtItem.getInteger("dust-value");
    }

    public int getSuccessRate() {
        return this.nbtItem.getInteger(NbtTags.SUCCESS_RATE_STRING);
    }

    public int getDestroyRate() {
        return this.nbtItem.getInteger(NbtTags.DESTROY_RATE_STRING);
    }

    public BookBuilder setSuccessRate(int successRate) {
        this.success = successRate;
        this.nbtItem.setInteger(NbtTags.SUCCESS_RATE_STRING, success);

        this.nbtItem = new NBTItem(new ItemBuilder(this.nbtItem.getItem())
                .setLoreLine("&a" + success + "% Success Rate", 0)
                .colorize()
                .build());
        return this;
    }

    public BookBuilder addSuccessRate(int amount) {
        this.setSuccessRate(Math.min(100, this.getSuccessRate() + amount));
        return this;
    }

    public BookBuilder setDestroyRate(int destroyRate) {
        this.destroy = destroyRate;
        this.nbtItem.setInteger(NbtTags.DESTROY_RATE_STRING, destroy);

        this.nbtItem = new NBTItem(new ItemBuilder(this.nbtItem.getItem())
                .setLoreLine("&c" + destroy + "% Destroy Rate", 1)
                .colorize()
                .build());
        return this;
    }

    public Enchantment getBookEnchantment() {
        return EnchantRegister.getInstance().getEnchantmentFromID(this.nbtItem.getString("enchantment"));
    }

    public int getBookLevel() {
        return this.nbtItem.getInteger("level");
    }
}
