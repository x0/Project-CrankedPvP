package net.crankedpvp.crankedarmor.armorsets.cranked;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.listeners.SpiritSetListener;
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

public class SpiritArmorSet extends ArmorSet implements Weapon, Heroic {

    public SpiritArmorSet() {
        CrankedArmor.getInstance().getServer().getPluginManager().registerEvents(new SpiritSetListener(), CrankedArmor.getInstance());
    }

    private final double damagePercentIncreaseToPlayers = 7.5;
    private final double damagePercentDecreaseFromPlayers = 15;

    @Override
    public String getName() {
        return "SPIRIT";
    }

    @Override
    public String getDisplayName() {
        return "&e&lSpirit";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &e&lSpirit Cap &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &e&lSpirit Vest &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &e&lSpirit Cape &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &e&lSpirit Shoes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&e&lSPIRIT SET BONUS"));
        message.add(CC.translate("&f • &e+" + this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        message.add(CC.translate("&f • &e-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        message.add(CC.translate("&f • &e-50% Incoming Armor Durability."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oLife without liberty is"));
        lore.add(CC.translate("&7&olike a body without spirit."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lSPIRIT SET BONUS"));
        lore.add(CC.translate("&f • &e+" + this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        lore.add(CC.translate("&f • &e-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        lore.add(CC.translate("&f • &e-50% Incoming Armor Durability."));
        lore.add(CC.translate("&7(&oRequires all 4 spirit set items.&7)"));
        return lore;
    }



    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "SpiritSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "SpiritSet");
        }
    }

    //TODO decrease armor dura damage

    @Override
    public Material getDisplayMaterial() {
        return Material.GOLD_INGOT;
    }

    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&e&lSpirit&d&l)" : "&f&lArmor Lootbox (&e&lSpirit&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &espirit &7set collection",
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
        return "&8✧ &e&lSpirit Sword &8✧";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oLife without liberty is"));
        lore.add(CC.translate("&7&olike a body without spirit."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lSPIRIT WEAPON BONUS"));
        lore.add(CC.translate("&f • &e+10% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 spirit set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD };
    }

     */

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "SpiritWeapon");
        }

    }


    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(255, 248, 54);
    }
}
