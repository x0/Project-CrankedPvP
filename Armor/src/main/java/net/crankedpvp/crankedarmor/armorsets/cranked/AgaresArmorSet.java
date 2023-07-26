package net.crankedpvp.crankedarmor.armorsets.cranked;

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

public class AgaresArmorSet extends ArmorSet implements Weapon, Heroic {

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
                .setName(CC.translate("&8✧ &a&lAgares Camo Pants &8✧"))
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

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "AgaresSetSpeed");
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.JUMP, 4, "AgaresSetJump");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "AgaresSetSpeed");
        PotionEffectUtils.removePotionEffect(player, "AgaresSetJump");
    }

    //TODO on bow
    //TODO on bowed

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&a&lAGARES SET BONUS"));
        message.add(CC.translate("&f • &a+30% Outgoing Bow Damage."));
        message.add(CC.translate("&f • &a-25% Outgoing Bow Damage."));
        message.add(CC.translate("&f • &aPermanent Speed IV."));
        message.add(CC.translate("&f • &aPermanent Jump Boost IV."));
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
        lore.add(CC.translate("&f • &a+35% Outgoing Bow Damage."));
        lore.add(CC.translate("&f • &a-25% Incoming Bow Damage."));
        lore.add(CC.translate("&f • &aPermanent Speed IV."));
        lore.add(CC.translate("&f • &aPermanent Jump Boost IV."));
        lore.add(CC.translate("&7(&oRequires all 4 agares set items.&7)"));
        return lore;
    }

    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&a&lAgares&d&l)" : "&f&lArmor Lootbox (&a&lAgares&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &aagares &7set collection",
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
        return Material.SPONGE;
    }

    @Override
    public String getDisplayName() {
        return "&a&lAgares";
    }

/*
    @Override
    public String getWeaponName() {
        return "&8✧ &a&lAgares Longbow &8✧";
    }

 */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add("");
        lore.add(CC.translate("&7&oAgares is a devout follower of the Holy"));
        lore.add(CC.translate("&7&oChurch and believes that all humans"));
        lore.add(CC.translate("&7&oshould offer their lives to their god."));
        lore.add("");
        lore.add(CC.translate("&a&lAGARES WEAPON BONUS"));
        lore.add(CC.translate("&f • &a+20% Outgoing Bow Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 agares set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.BOW };
    }

     */

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(153, 255, 51);
    }
}
