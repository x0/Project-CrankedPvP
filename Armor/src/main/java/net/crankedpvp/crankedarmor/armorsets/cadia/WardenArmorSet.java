package net.crankedpvp.crankedarmor.armorsets.cadia;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Axe;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class WardenArmorSet extends ArmorSet implements Heroic, Weapon, Axe {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 10;

    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 20;

    @ConfigValue
    private double lockdownAbilityChance = 3;

    @Override
    public String getName() {
        return "WARDEN";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &e&lWarden Riot Helmet &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &e&lWarden Tac Vest &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &e&lWarden Khakis &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &e&lWarden Boots &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }


    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oA strict yet intense armor set witholding"));
        lore.add(CC.translate("&7&othe power of the entire facility."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lEffects:"));
        lore.add(CC.translate("&f • Deal an extra " + (int) this.damagePercentIncreaseToPlayers + "% more damage."));
        lore.add(CC.translate("&f • Enjoy a  " + (int) this.damagePercentDecreaseFromPlayers + "% damage reduction."));
        lore.add(CC.translate("&f • Immune to Dimensional Rift Ability"));
        lore.add(CC.translate("&f • Lockdown Ability"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lAbility:"));
        lore.add(CC.translate("&fSpawn a 6x6 Cage to force close quarter"));
        lore.add(CC.translate("&fcombat against your foes and deal 1.5x more"));
        lore.add(CC.translate("&fdamage for a limited time"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, this.getName() + " Set");

        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, this.getName() + " Set");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.IRON_BARDING;
    }

    @Override
    public String getDisplayName() {
        return "&e&lWarden";
    }

    @Override
    public String getAxeName() {
        return "&8» &e&lWarden Baton &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lWarden Effects:"));
        lore.add(CC.translate("&f • Deal an extra 10% damage to all enemies"));
        lore.add(CC.translate("&f • Chance to disable enemies Grappler's"));
        return lore;
    }

    @Override
    public Color getColor() {
        return Color.fromRGB(223, 227, 11);
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, this.getName() + " Weapon");
        }
    }
}



