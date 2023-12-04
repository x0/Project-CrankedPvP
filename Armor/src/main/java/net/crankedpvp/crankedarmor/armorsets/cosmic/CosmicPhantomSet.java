package net.crankedpvp.crankedarmor.armorsets.cosmic;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.interfaces.Weighable;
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

public class CosmicPhantomSet extends ArmorSet implements Weapon, Sword, Listener, Heroic, Weighable {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 10;


    @Override
    public String getName() {
        return "PHANTOM";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&c&lPhantom Hood"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe fabled hood of the Phantom."))
                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&c&lPhantom Shroud"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe legendary shroud of the Phantom."))
                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&c&lPhantom Robeset"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe demonic robe of the Phantom."))
                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&c&lPhantom Sandals"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe silent sandals of the Phantom."))
                 */
                .addEnchantment(Enchantment.DEPTH_STRIDER, 3)

                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&c&lPhantom Effects"));
        message.add(CC.translate("&c • &fDeal +20% damage to enemies."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oThe phantom awaits you as"));
        lore.add(CC.translate("&7&oyour presence is necessary.."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lPhantom Effects"));
        lore.add(CC.translate("&c • &fDeal +20% damage to enemies."));
        //lore.add(CC.translate("&7&o(Requires all 4 phantom items.)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "PhantomSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {

    }

    @Override
    public Material getDisplayMaterial() {
        return Material.BLAZE_POWDER;
    }

    @Override
    public String getDisplayName() {
        return "&c&lPhantom";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7An eerie blade designed to"));
        lore.add(CC.translate("&7cut through the enemies."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lPhantom Effects"));
        lore.add(CC.translate("&c • &fDeal +10% damage to enemies"));
        //lore.add(CC.translate("&7(&oRequires all 4 phantom set items.&7)"));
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
            super.getDamageHandler().increaseDamage(5, event, "PhantomWeapon");
        }

    }

    @Override
    public Color getColor() {
        return org.bukkit.Color.fromRGB(255, 64, 64);
    }


    @Override
    public String getSwordName() {
        return "&c&lPhantom Scythe";
    }

    @Override
    public int getWeight() {
        return 1;
    }
}
