package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PotionEffectAddEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class KothArmorSet extends ArmorSet implements Listener, Weapon, Heroic {

    private final double damagePercentIncreaseToPlayers = 30;


    private final double damagePercentDecreaseFromPlayers = 20;


    @Override
    public String getName() {
        return "KOTH";
    }

    public ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET)).setName(CC.translate("&8✧ &f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nHelmet&r &8✧")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE)).setName(CC.translate("&8✧ &f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nChestplate&r &8✧")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS)).setName(CC.translate("&8✧ &f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nLeggings&r &8✧")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS)).setName(CC.translate("&8✧ &f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nBoots&r &8✧")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&lSET BONUS"));
        message.add(CC.translate("&f • &b+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        message.add(CC.translate("&f • &b-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        message.add(CC.translate("&f • &bPermanent Speed IV."));
        message.add(CC.translate("&f • &bAuto Bless."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oObtained from open the KOTH Lootbag."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&lSET BONUS"));
        lore.add(CC.translate("&f • &b+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        lore.add(CC.translate("&f • &b-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        lore.add(CC.translate("&f • &bPermanent Speed IV."));
        lore.add(CC.translate("&f • &bAuto Bless."));
        lore.add(CC.translate("&7(&oRequires all 4 koth set items.&7)"));
        return lore;
    }
    
    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "KothSetIncrease");
        }
    }

    @Override
    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "KothSetReduce");
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.bless(player);
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "KothSet");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "KothSet");

    }


    @Override
    public Material getDisplayMaterial() {
        return Material.EMERALD;
    }

    @Override
    public String getDisplayName() {
        return "&f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r";
    }

    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&c&lK&6&l&e&lo&a&l&b&lt&5&l&d&lh&d&l)" : "&f&lArmor Lootbox (&c&lK&6&l&e&lo&a&l&b&lt&5&l&d&lh&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &cK&6&eo&a&bt&5&dh&f &7set collection",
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

    @EventHandler
    public void onPotionEffectInKothSet(PotionEffectAddEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        if (CrankedArmorAPI.getCurrentArmorSet(player) != null && Objects.equals(CrankedArmorAPI.getCurrentArmorSet(player), this)) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }
    }

    /*
    @Override
    public String getWeaponName() {
        return "&8✧ &f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nScalpel&r &8✧";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oObtained from open the KOTH Lootbag."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&lWEAPON BONUS"));
        lore.add(CC.translate("&f • &b+20% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 koth set items.&7)"));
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
            super.getDamageHandler().increaseDamage(20, event, "KothWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(255, 255, 255);
    }
}
