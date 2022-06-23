package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class KothArmorSet extends ArmorSet {

    @ConfigValue
    private int damagePercentIncreaseToPlayers = 20;

    @ConfigValue
    private int damagePercentIncreaseToMobs = 20;

    @Override
    public String getName() {
        return "KOTH";
    }

    public ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET)).setName(CC.translate("&f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nHelmet&r")).addLore(
                CC.translate("&dReceived from opening the koth lootbag.")
        ).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE)).setName(CC.translate("&f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nChestplate&r")).addLore(CC.translate("&dReceived from opening the koth lootbag.")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS)).setName(CC.translate("&f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nLeggings&r")).addLore(CC.translate("&dReceived from opening the koth lootbag.")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS)).setName(CC.translate("&f&l&k;&r &c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&l&k;&r &f&l&nBoots&r")).addLore(CC.translate("&dReceived from opening the koth lootbag.")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&lSET BONUS"));
        message.add(CC.translate("&8* &bDeal +20% damage to all enemies."));
        message.add(CC.translate("&8* &bDeal +50% damage to mobs."));
        message.add(CC.translate("&8* &bAuto Bless."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&lSET BONUS"));
        lore.add(CC.translate("&8* &bDeal +20% damage to all enemies."));
        lore.add(CC.translate("&8* &bDeal +50% damage to mobs."));
        lore.add(CC.translate("&8* &bAuto Bless."));
        lore.add(CC.translate("&7(&oRequires all 4 koth items.&7)"));
        return lore;
    }
    
    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "KothSet");
        } else {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToMobs, event, "KothSetMob");
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.bless(player);
    }
}
