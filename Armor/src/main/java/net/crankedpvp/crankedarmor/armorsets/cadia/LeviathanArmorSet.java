package net.crankedpvp.crankedarmor.armorsets.cadia;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Axe;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class LeviathanArmorSet extends ArmorSet implements Heroic, Weapon, Axe {

    @ConfigValue
    private  double damagePercentIncreaseToPlayers = 15;
    @ConfigValue
    private  double damagePercentDecreaseFromPlayers = 5;
    @ConfigValue
    private double dodgeChance = 5;
    @ConfigValue
    private int cooldown = 7;

    @Override
    public String getName() {
        return "LEVIATHAN";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &3&lWater Proof Goggles &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &3&lSoaked Vest &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &3&lEmpowered Legs of Water &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &3&lWater Dripped Shoes &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }


    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oAn armorset that is used to"));
        lore.add(CC.translate("&7&oconquer and win battles all"));
        lore.add(CC.translate("&7&othroughout the ocean!"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&3&lEffects:"));
        lore.add(CC.translate("&f • +4 Max Hearts."));
        lore.add(CC.translate("&f • Deal an extra " + (int) this.damagePercentIncreaseToPlayers + "% damage."));
        lore.add(CC.translate("&f • Enjoy a " + (int) this.damagePercentDecreaseFromPlayers + "% damage reduction."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&3&lAbility:"));
        lore.add(CC.translate("&f5% To dodge Incoming Hits"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "LeviathanSet");
        }
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            if (!ItemUtils.isAirOrNull(((Player) attacked).getItemInHand()) && ((Player) attacked).getItemInHand().getType().name().endsWith("_SWORD")) {
                super.getDamageHandler().increaseDamage(5, event, "LeviWeaponEnemySword");
            }
            Location loc = new Location(attacker.getWorld(), attacker.getLocation().getX(),  attacker.getLocation().clone().getY()-1,  attacker.getLocation().getZ());
            if (loc.getBlock().isLiquid()) {
                super.getDamageHandler().reduceDamage(10, event, "LeviWeaponWater");
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "LeviathanSet");
        }
        if(super.isOnCooldown(attacked)) return;
        if (Math.random() < dodgeChance/100) {
            super.registerCooldown(attacked, this.cooldown);
            super.getDamageHandler().cancelDamage(event, "LeviCancelDMG");
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addExtraPotionEffect(player, PotionEffectType.HEALTH_BOOST, 2, "LeviathanExtraHealth");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "LeviathanExtraHealth");
    }



    @Override
    public Material getDisplayMaterial() {
        return Material.CLAY;
    }

    @Override
    public String getDisplayName() {
        return "&3&lLeviathan";
    }

    @Override
    public String getAxeName() {
        return "&8» &3&lAqua Axe &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&3&lLeviathan Effects:"));
        lore.add(CC.translate("&f • Deal 10% more damage in water."));
        lore.add(CC.translate("&f • Deal 5% more damage to players holding swords."));
        return lore;
    }

    @Override
    public Color getColor() {
        return Color.fromRGB( 0, 194, 225 );
    }
}
