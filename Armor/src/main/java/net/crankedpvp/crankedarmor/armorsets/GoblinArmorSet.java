package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class GoblinArmorSet extends ArmorSet {
    @Override
    public String getName() {
        return "GOBLIN";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &6&lGoblin Hat &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &6&lGoblin Golden Chain &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &6&lGoblin Black Jeans &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &6&lGoblin Leather Boots &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&6&lGOBLIN SET BONUS"));
        message.add(CC.translate("&8 ● &62x EXP from Mobs."));
        message.add(CC.translate("&8 ● &6Permanent Haste III."));
        message.add(CC.translate("&8 ● &6Chance to kill multiple mobs at once."));
        message.add(CC.translate("&8 ● &6Increased % to obtain keys while grinding."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oWho’s going to pay for the ring?"));
        lore.add(CC.translate("&7&oIt doesn’t matter who pays."));
        lore.add(CC.translate("&7&oYou’ll both pay a heavy price for it anyway."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lGOBLIN SET BONUS"));
        lore.add(CC.translate("&8 ● &62x EXP from Mobs."));
        lore.add(CC.translate("&8 ● &6Permanent Haste III."));
        lore.add(CC.translate("&8 ● &6Chance to kill multiple mobs at once."));
        lore.add(CC.translate("&8 ● &6Increased % to obtain keys while grinding."));
        lore.add(CC.translate("&7(&oRequires all 4 goblin set items.&7)"));
        return lore;
    }
}
