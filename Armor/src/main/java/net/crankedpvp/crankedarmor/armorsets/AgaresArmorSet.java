package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class AgaresArmorSet extends ArmorSet {


    @Override
    public String getName() {
        return "AGARES";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &a&lAgares Scope Goggles &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &a&lAgares Bullet Vest &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &a&lAgares Cammo Pants &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &a&lAgares Airmax 45's &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&a&lAGARES SET BONUS"));
        message.add(CC.translate("&8 ● &a+30% Outgoing Bow Damage."));
        message.add(CC.translate("&8 ● &a-25% Outgoing Bow Damage."));
        message.add(CC.translate("&8 ● &aPermanent Speed III."));
        message.add(CC.translate("&8 ● &aPermanent Jump Boost IV."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oAgares is a devout follower of the Holy"));
        lore.add(CC.translate("&7&oChurch and believes that all humans"));
        lore.add(CC.translate("&7&oshould offer their lives to their god."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&a&lAGARES SET BONUS"));
        lore.add(CC.translate("&8 ● &a+30% Outgoing Bow Damage."));
        lore.add(CC.translate("&8 ● &a-25% Outgoing Bow Damage."));
        lore.add(CC.translate("&8 ● &aPermanent Speed III."));
        lore.add(CC.translate("&8 ● &aPermanent Jump Boost IV."));
        lore.add(CC.translate("&7(&oRequires all 4 agares set items.&7)"));
        return lore;
    }
}
