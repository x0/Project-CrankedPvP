package net.crankedpvp.crankedarmor.armorsets.cadia;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedarmor.tasks.RoverLanternTask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class RoverArmorSet extends ArmorSet implements Heroic, Weapon, Sword {

    @ConfigValue
    private  double damagePercentDecreaseFromPlayers = 20;
    @ConfigValue
    private  double damagePercentIncreaseToPlayers = 25;
    @ConfigValue
    private  double lanternEffectChance = 3;
    @ConfigValue
    private  int lanternEffectDuration = 5;
    @ConfigValue
    private int cooldown = 90;

    @Override
    public String getName() {
        return "ROVER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &f&lRover Helmet &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &f&lRover Chestplate &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &f&lRover Leggings &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &f&lRover Boots &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }


    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oAn armorset for those who prefer"));
        lore.add(CC.translate("&7&oto play passively while making you"));
        lore.add(CC.translate("&7&olook confident."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&f&lEffects:"));
        lore.add(CC.translate("&f • Enjoy a " + (int) this.damagePercentDecreaseFromPlayers + "% damage reduction from enemies."));
        lore.add(CC.translate("&f • Walk around with confidence."));
        lore.add(CC.translate("&f • Spiritual Damage Ability."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&f&lAbility:"));
        lore.add(CC.translate("&fSpiritual Damage ability &7&o(Summons a heat seeking lantern)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            if (RoverLanternTask.lanterned.containsKey(attacked.getUniqueId())) {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "LanternExtraDamage");
            }
            if (Math.random() < lanternEffectChance/100) {
                if (RoverLanternTask.lanterned.containsKey(attacked.getUniqueId())) return;
                if(super.isOnCooldown((Player) attacked)) return;
                super.registerCooldown((Player) attacked, this.cooldown);
                Location loc = attacked.getLocation().add(0, 2, 0);
                ArmorStand armorStand = (ArmorStand) attacked.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
                armorStand.setVisible(false);
                armorStand.setGravity(false);
                armorStand.setHelmet(new ItemStack(Material.SEA_LANTERN));
                RoverLanternTask.lanterned.put(attacked.getUniqueId(), armorStand);
                Bukkit.getScheduler().runTaskLaterAsynchronously(CrankedArmor.getInstance(), ()-> {
                    RoverLanternTask.stop(attacked.getUniqueId());
                }, lanternEffectDuration* 20L);
            }

        }
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "RoverSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "RoverSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.QUARTZ;
    }

    @Override
    public String getDisplayName() {
        return "&f&lRover";
    }

    @Override
    public String getSwordName() {
        return "&8» &f&lRover Blade &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&f&lRover Effects:"));
        lore.add(CC.translate("&f • Deal 10% more damage to enemies."));
        lore.add(CC.translate("&f • 100% chance to block enemy Phoenix."));
        return lore;
    }

    @Override
    public Color getColor() {
        return Color.fromRGB( 255, 255, 255 );
    }
}
