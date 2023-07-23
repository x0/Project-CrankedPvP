package net.crankedpvp.crankedarmor.armorsets.cadia;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.cadia.DiabloDevourEfectCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedarmor.tasks.DiabloEffectTask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class DiabloArmorSet extends ArmorSet implements Heroic, Weapon, Sword {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 25;

    @ConfigValue
    private double hiddenDamagePercentDecreaseFromPlayers = 20;

    @ConfigValue
    private double diabloEffectChance = 3;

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
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "DiabloSet");
            if (Math.random() < diabloEffectChance/100) {
                if (CooldownUtils.isCooldownActive((Player) attacked, "diabloEffect")) return;
                devourAbility((Player) attacked);
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.hiddenDamagePercentDecreaseFromPlayers, event, this.getName() + " Set (Hidden)");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.FIREBALL;
    }

    @Override
    public String getDisplayName() {
        return "&4&lDiablo";
    }

    @Override
    public String getSwordName() {
        return "&8» &4&lNightblood &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lDiablo Effects:"));
        lore.add(CC.translate("&f • Enjoy a 5% damage reduction."));
        lore.add(CC.translate("&f • Deal 5% more damage in lava."));
        return lore;
    }

    @Override
    public Color getColor() {
        return Color.fromRGB(219, 0, 0);
    }

    public void devourAbility(Player attacked) {
        CooldownUtils.registerCooldown(attacked, new DiabloDevourEfectCooldown("diabloEffect", 90));
        DiabloEffectTask diabloEffectTask = new DiabloEffectTask(attacked, super.getDamageHandler());
        diabloEffectTask.runTaskTimer(CrankedArmor.getInstance(), 0, 100);
    }

    @Override
    public void onWeaponAttacked(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().reduceDamage(5, event, "DiabloWeapon");
        }
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            Location loc = new Location(attacker.getWorld(), attacker.getLocation().getX(),  attacker.getLocation().clone().getY()-1,  attacker.getLocation().getZ());
            if (loc.getBlock().isLiquid()) {
                super.getDamageHandler().increaseDamage(5, event, "DiabloWeaponLava");
            }
            }
        }
    }



