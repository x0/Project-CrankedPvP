package net.crankedpvp.crankedarmor.armorsets.cadia;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Bow;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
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

public class MarksmanArmorSet extends ArmorSet implements Heroic, Weapon, Bow {

    @ConfigValue
    private  double bowDamagePercentIncreaseToPlayers = 30;
    @ConfigValue
    private  double bowDamagePercentDecreaseFromPlayers = 25;

    @Override
    public String getName() {
        return "MARKSMAN";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &a&lMarksman Glasses &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &a&lMarksman Vest &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &a&lMarksman Pants &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &a&lMarksman Boots &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }


    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oHave an eye of an eagle? Become a"));
        lore.add(CC.translate("&7&omarksman with this armor set."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&a&lEffects:"));
        lore.add(CC.translate("&f • Permanent Speed III effect."));
        lore.add(CC.translate("&f • Bows deal " + (int) this.bowDamagePercentIncreaseToPlayers + "% extra damage."));
        lore.add(CC.translate("&f • Enemy bows deal " + (int) this.bowDamagePercentDecreaseFromPlayers + "% less damage."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&a&lAbility:"));
        lore.add(CC.translate("&fWhile wearing this set, you can go into"));
        lore.add(CC.translate("&fa Spectral mode becoming invincible!"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 3, "MarksmanSet");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "MarksmanSet");
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.BOW;
    }

    @Override
    public String getDisplayName() {
        return "&a&lMarksman";
    }

    @Override
    public String getBowName() {
        return "&8» &a&lMarksman Sniper &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&a&lMarksman Effects:"));
        lore.add(CC.translate("&f • Enemy bows deal 25% less damage."));
        lore.add(CC.translate("&f • Marksman Bow gives 30% extra bow damage."));
        lore.add(CC.translate("&f • Tag players and deal more damage."));
        return lore;
    }


    @Override
    public Color getColor() {
        return Color.fromRGB( 143, 255, 36 );
    }
}
