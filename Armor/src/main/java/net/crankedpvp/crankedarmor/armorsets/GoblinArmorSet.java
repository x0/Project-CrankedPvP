package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class GoblinArmorSet extends ArmorSet implements Weapon, Heroic {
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
        message.add(CC.translate("&f • &62x EXP from Mobs."));
        message.add(CC.translate("&f • &6Permanent Haste III."));
        message.add(CC.translate("&f • &6Permanent Speed IV."));
        message.add(CC.translate("&f • &6Chance to kill multiple mobs at once."));
        message.add(CC.translate("&f • &6Increased % to obtain keys while grinding."));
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
        lore.add(CC.translate("&f • &62x EXP from Mobs."));
        lore.add(CC.translate("&f • &6Permanent Haste III."));
        lore.add(CC.translate("&f • &6Permanent Speed IV."));
        lore.add(CC.translate("&f • &6Chance to kill multiple mobs at once."));
        lore.add(CC.translate("&f • &6Increased % to obtain keys while grinding."));
        lore.add(CC.translate("&7(&oRequires all 4 goblin set items.&7)"));
        return lore;
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.FAST_DIGGING, 3, "GoblinSetHaste");
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "GoblinSetSpeed");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "GoblinSetHaste");
        PotionEffectUtils.removePotionEffect(player, "GoblinSetSpeed");
    }

    //TODO exp boost


    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&6&lGoblin&d&l)" : "&f&lArmor Lootbox (&6&lGoblin&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &6goblin &7set collection",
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

     */

    @Override
    public Material getDisplayMaterial() {
        return Material.GOLD_NUGGET;
    }

    @Override
    public String getDisplayName() {
        return "&6&lGoblin";
    }

    /*
    @Override
    public String getWeaponName() {
        return "&8✧ &6&lGoblin Pick Pocket &8✧";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oWho’s going to pay for the ring?"));
        lore.add(CC.translate("&7&oIt doesn’t matter who pays."));
        lore.add(CC.translate("&7&oYou’ll both pay a heavy price for it anyway."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lGOBLIN WEAPON BONUS"));
        lore.add(CC.translate("&f • &6+10% Key Grind Chance"));
        lore.add(CC.translate("&f • &6+35% EXP Gain"));
        lore.add(CC.translate("&f • &6+15% Chance to kill multiple mobs at once"));
        lore.add(CC.translate("&7(&oRequires all 4 goblin set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD };
    }

     */

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(255, 136, 18);
    }
}
