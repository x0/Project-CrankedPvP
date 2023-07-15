package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.cooldown.InfernoAbilityCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Axe;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedarmor.tasks.InfernoBleedTask;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.cooldowns.PetCooldown;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.List;

public class InfernoArmorSet extends ArmorSet implements Heroic, Weapon, Axe {

    @ConfigValue
    private  double damagePercentIncreaseToPlayers = 20;
    @ConfigValue
    private int cobWebDuration = 5;
    @ConfigValue
    private int cobWebRadius = 6;
    @ConfigValue
    private double cobWebAbilityChance = 3;
    @ConfigValue
    private double pushBackAbilityChance = 3;
    @ConfigValue
    private int cooldown = 90;

    @ConfigValue
    private double hiddenDamagePercentDecreaseFromPlayers = 20;

    @Override
    public String getName() {
        return "INFERNO";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &6&lCap of Ignition &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &6&lVest of Combustion &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &6&lScorched Leggings &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &6&lPyromaniac Boots &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oOne of the most sacred pieces of armor"));
        lore.add(CC.translate("&7&ohanded down to those who are worthy"));
        lore.add(CC.translate("&7&oof yielding the power of the sun!"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lEffects:"));
        lore.add(CC.translate("&f • Permanent Fire Resistance I effect."));
        lore.add(CC.translate("&f • Deal an extra " + (int) this.damagePercentIncreaseToPlayers + "% damage to all enemies."));
        lore.add(CC.translate("&f • Amaterasu ability."));
        lore.add(CC.translate("&f • Heatwave ability."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lAbilities:"));
        lore.add(CC.translate("&fAmaterasu ability &7&o(Summons cob webs and bleed effect)"));
        lore.add(CC.translate("&fHeatwave ability &7&o(Pushes back opponents and damages them)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "InfernoSet");
            if(super.isOnCooldown((Player) attacked)) return;
            if (Math.random() < cobWebAbilityChance/100) {
                super.registerCooldown((Player) attacked, this.cooldown);
                cobWebAbility((Player) attacked);
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.hiddenDamagePercentDecreaseFromPlayers, event, this.getName() + " Set (Hidden)");
            if(super.isOnCooldown(attacked)) return;
            if (Math.random() < pushBackAbilityChance/100) {
                super.registerCooldown(attacked, this.cooldown);
                pushAwayAbility(attacked.getLocation(), attacker, 1.7);
            }
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.FIRE_RESISTANCE, 1, "InfernoFireRes");

    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "InfernoFireRes");

    }

    @Override
    public Material getDisplayMaterial() {
        return Material.BLAZE_ROD;
    }

    @Override
    public String getDisplayName() {
        return "&6&lInferno";
    }

    @Override
    public String getAxeName() {
        return "&8» &6&lSuper Hot Fire &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lInferno Effects:"));
        lore.add(CC.translate("&f • Enjoy a 5% damage reduction from enemies."));
        lore.add(CC.translate("&f • Deal an extra 5% damage to all enemies."));
        return lore;
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(5, event, "InfernoWeapon");
        }
    }

    @Override
    public void onWeaponAttacked(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().reduceDamage(5, event, "InfernoWeapon");
        }
    }

    @Override
    public Color getColor() {
        return Color.fromRGB( 238, 136, 0 );
    }

    public void cobWebAbility(Player player) {
        for(Player target : PVPUtils.getNearbyEnemyPlayersExceptPlayer(player, cobWebRadius)) {
            Location location = target.getLocation();

            Block underBlock = location.clone().getBlock();

            Material underBlockType = underBlock.getType();

            boolean setAtLeastOne = false;
            if(underBlockType == Material.AIR) {
                BlockUtil.setBlockFast(underBlock, Material.WEB.getId(), (byte) 0, false);
                InfernoBleedTask.bleedPlayers.add(player.getUniqueId());
                setAtLeastOne = true;
            }
            if(setAtLeastOne) {
                Bukkit.getScheduler().runTaskLater(CrankedPets.getInstance(), () -> {
                    if (underBlock.getType() == Material.WEB) {
                        BlockUtil.setAir(underBlock, true);
                        InfernoBleedTask.bleedPlayers.remove(player.getUniqueId());
                    }
                }, cobWebDuration * 20L);

            }
        }
    }



    public void pushAwayAbility( Location center,  Entity entity,  double speed) {
        final Vector unitVector = entity.getLocation().toVector().subtract(center.toVector());
        if (unitVector.length() != 0.0) {
            unitVector.normalize();
        }
        entity.setVelocity(unitVector.multiply(speed));
        super.getDamageHandler().damage((LivingEntity) entity, 5, "InfernoPushback");
    }
}
