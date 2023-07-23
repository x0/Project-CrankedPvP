package net.crankedpvp.crankedarmor.armorsets.cadia;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Axe;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class OrcArmorSet extends ArmorSet implements Heroic, Weapon, Axe {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 10;
    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 10;


    @ConfigValue
    private final double orcAbilityChance = 3;

    @ConfigValue
    private final int orcAbilityDuration = 5;

    @Override
    public String getName() {
        return "ORC";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &b&lOrc Headgear &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &b&lOrc Thornplate &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &b&lOrc Kneeguard &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &b&lOrc Fuzzy Boots &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }


    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oBecome enraged like a beast while wearing"));
        lore.add(CC.translate("&7&othis set for those who play both passive"));
        lore.add(CC.translate("&7&oand aggressive."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lEffects:"));
        lore.add(CC.translate("&f • Deal an extra " + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies."));
        lore.add(CC.translate("&f • Enjoy a " + (int) this.damagePercentDecreaseFromPlayers + "% damage reduction."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lAbility:"));
        lore.add(CC.translate("&fWhile wearing this set, you can become"));
        lore.add(CC.translate("&fEnraged and receive a great amount of"));
        lore.add(CC.translate("&fstrength for a limited period of time."));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "OrcSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "OrcSet");
        }

        if (Math.random() < orcAbilityChance / 100) {
            PotionEffectUtils.addPotionEffect(attacked, PotionEffectType.INCREASE_DAMAGE, 3, "OrcAbility", orcAbilityDuration);
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.EMERALD;
    }

    @Override
    public String getDisplayName() {
        return "&b&lOrc";
    }

    @Override
    public String getAxeName() {
        return "&8» &b&lOrc Axe &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lOrc Effects:"));
        lore.add(CC.translate("&f • Deal 10% more durability damage."));
        lore.add(CC.translate("&f • Deal 5% more damage to players holding axes."));
        return lore;
    }

    @Override
    public Color getColor() {
        return Color.fromRGB(0, 255, 253);
    }


    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(5, event, "OrcWeapon");
        }


    }
}
