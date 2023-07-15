package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.*;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedarmor.tasks.PirateFireEffectTask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class KothArmorSet extends ArmorSet implements Heroic, Weapon, Sword, Axe {

    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 10;

    @Override
    public String getName() {
        return "KOTH";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lCap of the Hill &8«"))
                .addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 5)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lShield of the Hill &8«"))
                .addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 5)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lTrousers of the Hill &8«"))
                .addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 5)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lShoes of the Hill &8«"))
                .addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 5)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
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
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Monster) {
            if(Math.random() < 0.5) {
                super.getDamageHandler().cancelDamage(event, "KothMobEffect");
            }
        }
        super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "KothSet");
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(15, event, "KothWeaponPlayer");
        } else {
            super.getDamageHandler().increaseDamage(20, event, "KothWeaponMobs");

        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 3, "KothSpeed");

    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "KothSpeed");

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
    public String getSwordName() {
        return "&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lPoker &8«";
    }

    @Override
    public String getAxeName() {
        return "&8» &f&k;&c&lK&6&l.&e&lO&a&l.&b&lT&5&l.&d&lH&f&k;&r &f&lScraper &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&f&lKoth Effects:"));
        lore.add(CC.translate("&f • Deal 15% more damage to players."));
        lore.add(CC.translate("&f • Deal 20% more damage to mobs."));
        return lore;
    }

    @Override
    public Color getColor() {
        return Color.fromRGB( 255, 255, 255 );
    }
}
