package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class YetiArmorSet extends ArmorSet implements Weapon, Listener, Heroic {

    private final double damagePercentIncreaseToPlayers = 10;
    private final double damagePercentDecreaseFromPlayers = 10;


    @Override
    public String getName() {
        return "YETI";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&b&lYeti Facemask"))
                .addLoreLine(CC.translate("&bThe savage mask of the Yeti."))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&b&lBloody Yeti Torso"))
                .addLoreLine(CC.translate("&bThe impermable chestplate of the Yeti."))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&b&lFuzzy Yeti Leggings"))
                .addLoreLine(CC.translate("&bThe cosy yet monstrous legs of the Yeti."))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&b&lBig-Yeti Boots"))
                .addLoreLine(CC.translate("&bBigfoot has nothing on these boots."))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&b&lYETI SET BONUS"));
        message.add(CC.translate("&f • &bDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to all enemies."));
        message.add(CC.translate("&f • &bEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lYETI SET BONUS"));
        lore.add(CC.translate("&f • &bDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to all enemies."));
        lore.add(CC.translate("&f • &bEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you."));
        lore.add(CC.translate("&7&o(Requires all 4 yeti items.)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "YetiSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "YetiSet");

    }

    @Override
    public Material getDisplayMaterial() {
        return Material.DIAMOND_CHESTPLATE;
    }

    @Override
    public String getDisplayName() {
        return "&b&lYeti";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7A penetrating axe used by a Yeti"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lYETI WEAPON BONUS"));
        lore.add(CC.translate("&bDeal +7.5% damage to all enemies."));
        lore.add(CC.translate("&7(&oRequires all 4 yeti set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_AXE };
    }

     */

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(7.5, event, "YetiWeapon");
        }

    }



    @Override
    public Color getColor() {
        return org.bukkit.Color.fromRGB(0, 255, 255);
    }
}
