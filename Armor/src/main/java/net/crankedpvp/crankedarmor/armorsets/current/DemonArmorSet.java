package net.crankedpvp.crankedarmor.armorsets.current;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.interfaces.Weighable;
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

public class DemonArmorSet extends ArmorSet implements Weapon, Sword, Heroic, Weighable {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 40;
    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 40;


    @ConfigValue
    private double demonAbilityChance = 3;


    @Override
    public String getName() {
        return "DEMON";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&2&lDemon Eyes"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&2&lDemon Bloody Torso"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&2&lDemon Tail"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&2&lDemon Spikes"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DEPTH_STRIDER, 3)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&2&lDemon Effects"));
        message.add(CC.translate("&4 • &fDeal +40% damage to enemies"));
        message.add(CC.translate("&4 • &fEnemies deal 40% less damage to you"));
        message.add(CC.translate("&4 • &fDemon Devour Skulls Ability."));
        message.add(CC.translate("&4 • &fChance to bypass armored"));
        message.add(CC.translate("&4 • &fExtra hearts from iron golem pet"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oWe don't beat the reaper by"));
        lore.add(CC.translate("&7&oliving longer, we beat the reaper"));
        lore.add(CC.translate("&7&oby living well and living fully."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lReaper Effects"));
        lore.add(CC.translate("&4 • &fDeal +35% damage to enemies"));
        lore.add(CC.translate("&4 • &fEnemies deal 35% less damage to you"));
        lore.add(CC.translate("&4 • &fReaper Hell Trap Ability."));
        lore.add(CC.translate("&4 • &fChance to bypass armored"));
        lore.add(CC.translate("&4 • &fExtra hearts from iron golem pet"));
        //lore.add(CC.translate("&7(&oRequires all 4 reaper set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "ReaperSet");
            Player victim = (Player) attacked;

        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "ReaperSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.BLAZE_POWDER;
    }

    @Override
    public String getDisplayName() {
        return "&4&lDemon";
    }

    @Override
    public String getSwordName() {
        return "&2&lDemon Trident";
    }

    @Override
    public int getWeight() {
        return 7;
    }



    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oWe don't beat the reaper by"));
        lore.add(CC.translate("&7&oliving longer, we beat the reaper"));
        lore.add(CC.translate("&7&oby living well and living fully."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lReaper Effects"));
        lore.add(CC.translate("&4 • &fDeal +15% damage to enemies"));
        //lore.add(CC.translate("&7(&oRequires all 4 reaper set items.&7)"));
        return lore;
    }


    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(15, event, "DemonWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(199, 0, 0);
    }
}

