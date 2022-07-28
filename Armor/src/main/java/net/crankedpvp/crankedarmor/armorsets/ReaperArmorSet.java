package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class ReaperArmorSet extends ArmorSet {
    @Override
    public String getName() {
        return "REAPER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &4&lReaper Red Eyes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &4&lReaper Vest &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &4&lReaper Pants of Cuts &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &4&lReaper Dark Timbs &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&4&lREAPER SET BONUS"));
        message.add(CC.translate("&8 ● &4+20% Outgoing Damage."));
        message.add(CC.translate("&8 ● &4-15% Incoming Damage."));
        message.add(CC.translate("&8 ● &4Reaper Rage Ability."));
        message.add(CC.translate("&8 ● &4+10% Outgoing Damage Behind your enemy."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lREAPER SET BONUS"));
        lore.add(CC.translate("&8 ● &4+20% Outgoing Damage."));
        lore.add(CC.translate("&8 ● &4-15% Incoming Damage."));
        lore.add(CC.translate("&8 ● &4Reaper Rage Ability."));
        lore.add(CC.translate("&8 ● &4+10% Outgoing Damage Behind your enemy."));
        lore.add(CC.translate("&7(&oRequires all 4 reaper set items.&7)"));
        return lore;
    }
}
