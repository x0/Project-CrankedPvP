package net.crankedpvp.crankedarmor.armorsets.cadia;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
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
import java.util.UUID;

public class RavagerArmorSet extends ArmorSet implements Heroic, Weapon, Sword {

    @ConfigValue
    private  double damagePercentIncreaseToPlayers = 15;
    @ConfigValue
    private  double damagePercentDecreaseFromPlayers = 10;
    @ConfigValue
    private double ravagerAbilityChance = 7;
    @ConfigValue
    private double antiBlockPlaceChance = 5;
    @ConfigValue
    private int antiBlockPlaceDuration = 5;

    public static List<UUID> antiBlockPlace = new ArrayList<>();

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
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "RavagerArmorSet");
            if (CrankedArmorAPI.getCurrentArmorSet((Player) attacked) == null) {
                super.getDamageHandler().increaseDamage(25, event, "RavagerArmorSetNoArmorset");
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            Location loc = new Location(attacker.getWorld(), attacker.getLocation().getX(),  attacker.getLocation().clone().getY()-1,  attacker.getLocation().getZ());
            if (loc.getBlock().isLiquid()) {
                super.getDamageHandler().reduceDamage(15, event, "RavagerArmorSetWater");
            } else {
                super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "RavagerArmorSet");
            }
        }
        if (Math.random() < ravagerAbilityChance/100) {
            if (FactionUtils.isInsideOwnFaction(attacked)) {
                PotionEffectUtils.addPotionEffect(attacked, PotionEffectType.DAMAGE_RESISTANCE, 2, "RavagerAbility", 5);
            }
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
    public String getSwordName() {
        return "&8» &9&lRavager's Wraith &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&9&lRavager Effects:"));
        lore.add(CC.translate("&f • Deal 5% more damage to players holding blocks."));
        lore.add(CC.translate("&f • Chance to disable players from placing blocks temporarily."));
        return lore;
    }

    @Override
    public Color getColor() {
        return Color.fromRGB( 34, 166, 255 );
    }


    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            if (ItemUtils.isAirOrNull(((Player) attacked).getItemInHand())) return;
            if (((Player) attacked).getItemInHand().getType().isBlock()) {
                super.getDamageHandler().increaseDamage(5, event, "RavagerWeapon");
            }
            if (Math.random() < antiBlockPlaceChance) {
                if (antiBlockPlace.contains(attacked.getUniqueId())) return;
                antiBlockPlace.add(attacked.getUniqueId());
               attacked.sendMessage(CC.translate("&9&l* RAVAGER SWORD ANTI BLOCK PLACE &7[5s] &9&l*"));
                Bukkit.getScheduler().runTaskLaterAsynchronously(CrankedArmor.getInstance(), ()-> {
                    antiBlockPlace.remove(attacked.getUniqueId());
                }, antiBlockPlaceDuration* 20L);
            }
        }
    }

}
