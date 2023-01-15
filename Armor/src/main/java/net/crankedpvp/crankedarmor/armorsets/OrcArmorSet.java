package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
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

public class OrcArmorSet extends ArmorSet implements Weapon {

    private final double damagePercentIncreaseToPlayers = 10;
    private final double damagePercentDecreaseFromPlayers = 10;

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

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("&a&lArmorsets &8➥ &7You have &aequipped &7the " + getDisplayName() + " &7armorset!");
        return message;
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
        lore.add(CC.translate("&fEnraged and receive a gerat amount of"));
        lore.add(CC.translate("&fstrength for a limited period of time."));
        lore.add(CC.translate(""));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "LeviathanSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "LeviathanSet");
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
    public String getWeaponName() {
        return "&8» &b&lOrc Axe &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lEffects:"));
        lore.add(CC.translate("&f • Deal 10% more durability damage."));
        lore.add(CC.translate("&f • Deal 5% more damage to players holding axes."));
        lore.add(CC.translate(""));
        return lore;
    }

    @Override
    public Material[] getWeaponMaterials() {
        return new Material[]{Material.DIAMOND_AXE};
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "SacredWeapon");
        }

    }
}
