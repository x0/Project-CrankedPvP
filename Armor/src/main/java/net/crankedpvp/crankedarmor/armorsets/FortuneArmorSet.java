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

public class FortuneArmorSet extends ArmorSet implements Weapon {

    private final double damagePercentIncreaseToMobs = 20;

    @Override
    public String getName() {
        return "FORTUNE";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &e&lFortune Headband &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &e&lFortune Coat &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &e&lFortune Shorts &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &e&lFortune Slippers &8«"))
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
        lore.add(CC.translate("&7&oAn armor set for those who are truly"));
        lore.add(CC.translate("&7&oready for the grind and hustle in"));
        lore.add(CC.translate("&7&obecoming successful!"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lEffects:"));
        lore.add(CC.translate("&f • Deal " + (int) this.damagePercentIncreaseToMobs + "% more damage to all mobs."));
        lore.add(CC.translate("&f • Gain 2x more EXP."));
        lore.add(CC.translate("&f • Immune to Purge."));
        lore.add(CC.translate("&f • Permanent Resistance II effect."));
        lore.add(CC.translate("&f • Permanent Haste III effect."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lAbility:"));
        lore.add(CC.translate("&fWhile wearing this set, you can occasionally"));
        lore.add(CC.translate("&fkill more than one mob off of a stack at once."));
        lore.add(CC.translate(""));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (!(attacked instanceof Player)) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToMobs, event, "FortuneSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            //super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "DiabloSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.EXP_BOTTLE;
    }

    @Override
    public String getDisplayName() {
        return "&4&lDiablo";
    }

    @Override
    public String getWeaponName() {
        return "&8» &e&lFortune Blade &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lEffects:"));
        lore.add(CC.translate("&f • Deal " + (int) this.damagePercentIncreaseToMobs + "% more damage to all mobs."));
        lore.add(CC.translate("&f • Gain 2x more EXP."));
        lore.add(CC.translate("&f • Immune to Purge."));
        lore.add(CC.translate("&f • Permanent Resistance II effect."));
        lore.add(CC.translate("&f • Permanent Haste III effect."));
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
