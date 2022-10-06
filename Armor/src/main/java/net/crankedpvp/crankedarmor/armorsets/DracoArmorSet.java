package net.crankedpvp.crankedarmor.armorsets;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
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

public class DracoArmorSet extends ArmorSet {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 25;

    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 20;

    @Override
    public String getName() {
        return "DRACO";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &c&lDraco Horns &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &c&lDraco Chest of Fire &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &c&lDraco Pants of Hell &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &c&lDraco Flamey Boots &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&c&lDRACO SET BONUS"));
        message.add(CC.translate("&8 ● &c+25% Outgoing Damage."));
        message.add(CC.translate("&8 ● &c-20% Incoming Damage."));
        message.add(CC.translate("&8 ● &cDraco Fire Blast Ability."));
        message.add(CC.translate("&8 ● &cBypass enemy cactus enchant"));
        //message.add(CC.translate("&8 ● &cImmune to Silence Enchant."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oMost of the time, you have to make"));
        lore.add(CC.translate("&7&oa choice. At a certain point of the man"));
        lore.add(CC.translate("&7&oyou want to be and that's so hard."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lDRACO SET BONUS"));
        lore.add(CC.translate("&8 ● &c+25% Outgoing Damage."));
        lore.add(CC.translate("&8 ● &c-20% Incoming Damage."));
        lore.add(CC.translate("&8 ● &cDraco Fire Blast Ability."));
        lore.add(CC.translate("&8 ● &cBypass enemy cactus enchant"));
        lore.add(CC.translate("&7(&oRequires all 4 draco set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "DracoSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "DracoSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.REDSTONE;
    }

    @Override
    public String getDisplayName() {
        return "&c&lDraco";
    }

    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&c&lDraco&d&l)" : "&f&lArmor Lootbox (&c&lDraco&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &cdraco &7set collection",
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
}
