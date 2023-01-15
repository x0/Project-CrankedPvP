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

public class RavagerArmorSet extends ArmorSet implements Weapon {

    private final double damagePercentIncreaseToPlayers = 15;
    private final double damagePercentDecreaseFromPlayers = 10;

    @Override
    public String getName() {
        return "RAVAGER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &9&lScratch Resistant Goggles &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &9&lOversized Trench Coat &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &9&lLousy Trousers &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &9&lSteel Toed Galoshes &8«"))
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
        lore.add(CC.translate("&7&oAn armorset destined to ravage all of those"));
        lore.add(CC.translate("&7&owho dare not wear armor worthy of battle."));
        lore.add(CC.translate("&7&oLet it be know that even the mightiest"));
        lore.add(CC.translate("&7&oof explosions cannot best me."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&9&lEffects:"));
        lore.add(CC.translate("&f • Deal an extra " + (int) this.damagePercentIncreaseToPlayers + "% damage to all enemies."));
        lore.add(CC.translate("&f • Deal an extra 25% more damage to players not in Armor Sets."));
        lore.add(CC.translate("&f • Enjoy a 15% damage reduction when in water."));
        lore.add(CC.translate("&f • Enjoy a " + (int) this.damagePercentDecreaseFromPlayers + "% damage reduction when not in water."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&9&lAbility:"));
        lore.add(CC.translate("&fRavaged Absorption ability &7&o(Resistance II temporarily in claim)"));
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
        return Material.GOLDEN_CARROT;
    }

    @Override
    public String getDisplayName() {
        return "&9&lRavager";
    }

    @Override
    public String getWeaponName() {
        return "&8» &9&lRavager's Wraith &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&9&lEffects:"));
        lore.add(CC.translate("&f • Deal 5% more damage to players holding blocks."));
        lore.add(CC.translate("&f • Chance to disable players from placing blocks temporarily."));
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
