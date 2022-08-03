package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.listeners.KothSetListener;
import net.crankedpvp.crankedarmor.listeners.SpectreSetListener;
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
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class KothArmorSet extends ArmorSet {
    public KothArmorSet() {
        CrankedArmor.getInstance().getServer().getPluginManager().registerEvents(new KothSetListener(), CrankedArmor.getInstance());
    }

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 20;

    @ConfigValue
    private double damagePercentIncreaseToMobs = 20;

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
        message.add(CC.translate("&8 ● &b+10% Outgoing Damage."));
        message.add(CC.translate("&8 ● &b-10% Incoming Damage."));
        message.add(CC.translate("&8 ● &bPermanent Speed IV."));
        message.add(CC.translate("&8 ● &bAuto Bless."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oObtained from open the KOTH Lootbag."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH &f&lSET BONUS"));
        lore.add(CC.translate("&8 ● &b+10% Outgoing Damage."));
        lore.add(CC.translate("&8 ● &b-10% Incoming Damage."));
        lore.add(CC.translate("&8 ● &bPermanent Speed IV."));
        lore.add(CC.translate("&8 ● &bAuto Bless."));
        lore.add(CC.translate("&7(&oRequires all 4 koth set items.&7)"));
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
        PotionEffectUtils.addPotionEffectToPlayer(player, PotionEffectType.SPEED, 4);
    }
}
