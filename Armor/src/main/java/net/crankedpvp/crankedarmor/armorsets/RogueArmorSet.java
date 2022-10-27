package net.crankedpvp.crankedarmor.armorsets;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class RogueArmorSet extends ArmorSet {



    @Override
    public String getName() {
        return "ROGUE";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &c&lRogue Horns &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &c&lRogue Shield &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &c&lRogue Joggers &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &c&lRogue Spiked Shoes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public void onEquip(Player player) {
    }

    public void onUnequip(Player player) {
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&c&lROGUE SET BONUS"));
        message.add(CC.translate("&8 ● &c+15% Outgoing Damage"));
        message.add(CC.translate("&8 ● &c+15% Outgoing Damage from behind"));
        message.add(CC.translate("&8 ● &cPermanent Speed IV."));
        message.add(CC.translate("&8 ● &cAuto Bless"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oFrom the fiery depths of the underworld,"));
        lore.add(CC.translate("&7&oThis armor set shows you when it's time"));
        lore.add(CC.translate("&7&ofor a fresh start."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lROGUE SET BONUS"));
        lore.add(CC.translate("&8 ● &c+15% Outgoing Damage"));
        lore.add(CC.translate("&8 ● &c+15% Outgoing Damage from behind."));
        lore.add(CC.translate("&8 ● &cPermanent Speed IV."));
        lore.add(CC.translate("&8 ● &cAuto Bless."));
        lore.add(CC.translate("&7(&oRequires all 4 rogue set items.&7)"));
        return lore;
    }

    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&c&lRogue&d&l)" : "&f&lArmor Lootbox (&c&lRogue&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &crogue &7set collection",
                "");
        itemBuilder.addLoreLine("&f&l * 1x " + this.getBoots().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getLeggings().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getChestplate().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getHelmet().getItemMeta().getDisplayName());

        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "armorSetLootbox");
        nbtItem.setString("armorSetLootboxType", getID());
        nbtItem.setBoolean("enchanted", enchanted);
        nbtItem.setBoolean("random", random);
        player.getInventory().addItem(nbtItem.getItem());
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.SPONGE;
    }

    @Override
    public String getDisplayName() {
        return "&c&lRogue";
    }

}
