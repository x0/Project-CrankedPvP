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

public class KothArmorSet extends ArmorSet implements Weapon {

    private final double damagePercentDecreaseFromPlayers = 10;

    @Override
    public String getName() {
        return "INFERNO";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lCap of the Hill &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 5)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lShield of the Hill &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lTrousers of the Hill &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lShoes of the Hill &8«"))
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
        lore.add(CC.translate("&7&oAn armorset rewarded to only those"));
        lore.add(CC.translate("&7&owho know throughout the pirate realm"));
        lore.add(CC.translate("&7&oas Kings!"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&f&lEffects:"));
        lore.add(CC.translate("&f • 50% chance to negate damage from mobs."));
        lore.add(CC.translate("&f • Permanent Speed III."));
        lore.add(CC.translate("&f • Receive " + (int) this.damagePercentDecreaseFromPlayers + "% less damage from players & mobs."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&f&lAbilities:"));
        lore.add(CC.translate("&fWhile wearing this set, you are able"));
        lore.add(CC.translate("&fto capture outposts much faster!"));
        lore.add(CC.translate(""));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            //super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "DiabloSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "KothSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.REDSTONE_TORCH_ON;
    }

    @Override
    public String getDisplayName() {
        return "&f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r";
    }

    @Override
    public String getWeaponName() {
        return "&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lPoker &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lEffects:"));
        lore.add(CC.translate("&f • Deal 15% more damage to players."));
        lore.add(CC.translate("&f • Deal 20% more damage to mobs."));
        lore.add(CC.translate(""));
        return lore;
    }

    @Override
    public Material[] getWeaponMaterials() {
        return new Material[]{Material.DIAMOND_AXE, Material.DIAMOND_SWORD};
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "SacredWeapon");
        }

    }
}
