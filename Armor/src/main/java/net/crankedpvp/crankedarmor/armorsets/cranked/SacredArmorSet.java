package net.crankedpvp.crankedarmor.armorsets.cranked;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class SacredArmorSet extends ArmorSet implements Weapon, Heroic {

    private final double damagePercentIncreaseToPlayers = 5;

    private final double damagePercentDecreaseFromPlayers = 15;

    @Override
    public String getName() {
        return "SACRED";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &b&lSacred Grail &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &b&lSacred Chained Torso &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &b&lSacred Jeans &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &b&lSacred Jumpers &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&b&lSACRED SET BONUS"));
        message.add(CC.translate("&f • &b+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        message.add(CC.translate("&f • &b-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        message.add(CC.translate("&f • &b+5% Outgoing Axe Damage."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oYour sacred space is where you"));
        lore.add(CC.translate("&7&ocan find yourself again and again."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lSACRED SET BONUS"));
        lore.add(CC.translate("&f • &b+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        lore.add(CC.translate("&f • &b-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        lore.add(CC.translate("&f • &b+5% Outgoing Axe Damage."));
        lore.add(CC.translate("&7(&oRequires all 4 sacred set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            if (attacker.getItemInHand() != null && attacker.getItemInHand().getType().name().endsWith("_AXE")) {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers + 5, event, "SacredSetAxe");
            } else {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "SacredSet");
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "SacredSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.SNOW_BALL;
    }

    @Override
    public String getDisplayName() {
        return "&b&lSacred";
    }

    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&b&lSacred&d&l)" : "&f&lArmor Lootbox (&b&lSacred&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &bsacred &7set collection",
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

    /*
    @Override
    public String getWeaponName() {
        return "&8✧ &b&lSacred Tomohawk &8✧";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oYour sacred space is where you"));
        lore.add(CC.translate("&7&ocan find yourself again and again."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lSACRED WEAPON BONUS"));
        lore.add(CC.translate("&f • &b+10% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 sacred set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_AXE };
    }

     */

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "SacredWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(84, 238, 255);
    }
}
