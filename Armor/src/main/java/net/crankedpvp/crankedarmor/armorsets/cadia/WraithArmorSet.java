package net.crankedpvp.crankedarmor.armorsets.cadia;

import net.crankedpvp.arcade.ArcadeAPI;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.cadia.WraithAbilityCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Color;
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

public class WraithArmorSet extends ArmorSet implements Heroic, Weapon, Sword {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 20;
    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 15;
    @ConfigValue
    private double wraithAbilityChance = 3;

    @ConfigValue
    private int abilityDuration = 5;
    @ConfigValue
    private int abilityCooldown = 60;

    @ConfigValue
    private double hiddenDamagePercentDecreaseFromPlayers = 10;

    private List<UUID> wraithDamage = new ArrayList<>();


    @Override
    public String getName() {
        return "WRAITH";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &d&lGlasses of Travel &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &d&lCompressed Shield &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &d&lObsidian Plated Leggings &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &d&lAnkle Weighted Boots &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oAn versatile armorset that holds the"));
        lore.add(CC.translate("&7&ocapability of keeping you protected"));
        lore.add(CC.translate("&7&owhile having a form of aggression."));
        lore.add(CC.translate("&7&oUtilize the power of the Void to your"));
        lore.add(CC.translate("&7&oadvantage."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&d&lWraith Effects"));
        lore.add(CC.translate("&d • &fPermanent Speed IV effect."));
        lore.add(CC.translate("&d • &fDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies."));
        lore.add(CC.translate("&d • &fEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you"));
        lore.add(CC.translate("&d • &fDimensional Rift Ability."));
        /*
        lore.add(CC.translate(""));
        lore.add(CC.translate("&d&lAbility:"));
        lore.add(CC.translate("&d • &fDimensional Rift ability &7&o(Chance to go"));
        lore.add(CC.translate(" &7&oinvisible and deal 2x damage)"));

         */
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "WraithSet");
            if (wraithDamage.contains(attacker.getUniqueId())) {
                super.getDamageHandler().increaseDamage(100, event, "WraithAbility");
            }
        }
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&d&lWraith Effects"));
        message.add(CC.translate("&d • &fPermanent Speed IV effect."));
        message.add(CC.translate("&d • &fDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies."));
        message.add(CC.translate("&d • &fEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you"));
        message.add(CC.translate("&d • &fDimensional Rift Ability."));
        /*
        message.add(CC.translate(""));
        message.add(CC.translate("&d&lAbility:"));
        message.add(CC.translate("&d • &fDimensional Rift ability &7&o(Chance to go"));
        message.add(CC.translate(" &7&oinvisible and deal 2x damage)"));

         */
        return message;
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "wraithSpeed");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "wraithSpeed");
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "WraithSet");
            super.getDamageHandler().reduceDamage(this.hiddenDamagePercentDecreaseFromPlayers, event, this.getName() + " Set (Hidden)");
        }

        if (attacked.getWorld().getName().equals(ArcadeAPI.WORLD_NAME)) return;
        if(CooldownUtils.isCooldownActive(attacked, "WraithAbilityCooldown")) return;
        if (Math.random() < wraithAbilityChance / 100) {
            CooldownUtils.registerCooldown(attacked, new WraithAbilityCooldown(this.abilityCooldown));
            for (Player other : Bukkit.getOnlinePlayers()) {
                if (other.getUniqueId() == attacked.getUniqueId()) continue;
                if (other.canSee(attacked)) other.hidePlayer(attacked);
            }
            wraithDamage.add(attacked.getUniqueId());
            Bukkit.getScheduler().runTaskLaterAsynchronously(CrankedArmor.getInstance(), () -> {
                for (Player other : Bukkit.getOnlinePlayers()) {
                    if (other.getUniqueId() == attacked.getUniqueId()) continue;
                    if (!other.canSee(attacked)) other.showPlayer(attacked);
                }
                wraithDamage.remove(attacked.getUniqueId());
            }, abilityDuration * 20L);
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.ENDER_PORTAL_FRAME;
    }

    @Override
    public String getDisplayName() {
        return "&d&lWraith";
    }

    @Override
    public String getSwordName() {
        return "&8✧ &d&lVoicer &8✧";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&d&lWraith Effects:"));
        lore.add(CC.translate("&d • &fDeal an extra 5% damage."));
        return lore;
    }


    @Override
    public Color getColor() {
        return Color.fromRGB(248, 79, 245);
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(5, event, "WraithWeapon");
        }
    }
}
