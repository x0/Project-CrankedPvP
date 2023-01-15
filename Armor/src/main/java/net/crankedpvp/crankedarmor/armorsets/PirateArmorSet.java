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

public class PirateArmorSet extends ArmorSet implements Weapon {

    private final double damagePercentIncreaseToPlayers = 20;

    @Override
    public String getName() {
        return "PIRATE";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &c&lPirate Cap &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &c&lPirate Coat &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &c&lPirate Pantaloons &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &c&lPirate Boots &8«"))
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
        lore.add(CC.translate("&7&oOne of the most deadly set for"));
        lore.add(CC.translate("&7&othose who are aggressive damage"));
        lore.add(CC.translate("&7&odealers!"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lEffects:"));
        lore.add(CC.translate("&f • Deal an extra " + (int) this.damagePercentIncreaseToPlayers + "% damage to all enemies."));
        lore.add(CC.translate("&f • Look cool with a neat fire effect."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lAbility:"));
        lore.add(CC.translate("&fWhile wearing this set, you can become"));
        lore.add(CC.translate("&fa Phoenix and go up to full health!"));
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
            //super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "LeviathanSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.EMERALD;
    }

    @Override
    public String getDisplayName() {
        return "&c&lPirate";
    }

    @Override
    public String getWeaponName() {
        return "&8» &c&lPirate Scythe &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lEffects:"));
        lore.add(CC.translate("&f • Have a 15% chance to negate Holy White Scrolls."));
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
