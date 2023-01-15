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

public class DiabloArmorSet extends ArmorSet implements Weapon {

    private final double damagePercentIncreaseToPlayers = 25;

    @Override
    public String getName() {
        return "DIABLO";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &4&lDevil Horns &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &4&lChest of Fury &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &4&lFiery Pants of Hell &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &4&lDemon Drip &8«"))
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
        lore.add(CC.translate("&7&oObtained from the depths of hell, the"));
        lore.add(CC.translate("&7&ofull loadout of the devil himself!"));
        lore.add(CC.translate("&7&oStolen by a demon, this set holds the"));
        lore.add(CC.translate("&7&opower of corruption and illusions."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lEffects:"));
        lore.add(CC.translate("&f • Immune to Silence."));
        lore.add(CC.translate("&f • Deal an extra " + (int) this.damagePercentIncreaseToPlayers + "% more damage."));
        lore.add(CC.translate("&f • Soul devour Ability"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lAbility:"));
        lore.add(CC.translate("&fSoul Devour ability &7&o(Summons bloody swords)"));
        lore.add(CC.translate(""));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "DiabloSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            //super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "DiabloSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.FIREWORK_CHARGE;
    }

    @Override
    public String getDisplayName() {
        return "&4&lDiablo";
    }

    @Override
    public String getWeaponName() {
        return "&8» &4&lNightblood &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lEffects:"));
        lore.add(CC.translate("&f • Enjoy a 5% damage reduction."));
        lore.add(CC.translate("&f • Deal 5% more damage in lava."));
        lore.add(CC.translate(""));
        return lore;
    }

    @Override
    public Material[] getWeaponMaterials() {
        return new Material[]{Material.DIAMOND_SWORD};
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "SacredWeapon");
        }

    }
}
