package net.crankedpvp.crankedarmor.armorsets.current;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class MageArmorSet extends ArmorSet implements Listener, Weapon, Sword, Heroic, Weighable {

    @ConfigValue
    private double damagePercentIncreaseFromPlayers = 25;


    @Override
    public String getName() {
        return "Mage";
    }

    public ItemStack getHelmet() {
        return addDiamondArmorData((new ItemBuilder(Material.GOLD_HELMET)).setName(CC.translate("&2&lMage Helmet")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).setUnbreakable(true).build());
    }

    public ItemStack getChestplate() {
        return addDiamondArmorData((new ItemBuilder(Material.CHAINMAIL_CHESTPLATE)).setName(CC.translate("&2&lMage Chestplate")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).setUnbreakable(true).build());
    }

    public ItemStack getLeggings() {
        return addDiamondArmorData((new ItemBuilder(Material.CHAINMAIL_LEGGINGS)).setName(CC.translate("&2&lMage Leggings")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).setUnbreakable(true).build());
    }

    public ItemStack getBoots() {
        return addDiamondArmorData((new ItemBuilder(Material.GOLD_BOOTS)).setName(CC.translate("&2&lMage Boots"))                .addEnchantment(Enchantment.DEPTH_STRIDER, 3)
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).setUnbreakable(true).build());
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&2&lMage Effects"));
        message.add(CC.translate("&2 • &fEnemies deal 25% more damage to you"));
        message.add(CC.translate("&2 • &fPermanent Regeneration I Effect"));
        message.add(CC.translate("&2 • &fSeeds: Nausea"));
        message.add(CC.translate("&2 • &fGreen Dye: Poison"));
        message.add(CC.translate("&2 • &fSpider Eye: Wither"));
        message.add(CC.translate("&2 • &fRotten Flesh: Hunger"));
        message.add(CC.translate("&2 • &fCoal: Weakness"));
        message.add(CC.translate("&2 • &fGold Nugget: Slowness"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oA team player is the best player."));
        lore.add(CC.translate("&7&oTake one for the team to provide"));
        lore.add(CC.translate("&7&oimmense debuffs for your opponents."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&2&lMage Effects"));
        lore.add(CC.translate("&2 • &fEnemies deal 25% more damage to you"));
        lore.add(CC.translate("&2 • &fPermanent Regeneration I Effect"));
        lore.add(CC.translate("&2 • &fSeeds: Nausea"));
        lore.add(CC.translate("&2 • &fGreen Dye: Poison"));
        lore.add(CC.translate("&2 • &fSpider Eye: Wither"));
        lore.add(CC.translate("&2 • &fRotten Flesh: Hunger"));
        lore.add(CC.translate("&2 • &fCoal: Weakness"));
        lore.add(CC.translate("&2 • &fGold Nugget: Slowness"));
        return lore;
    }

    @Override
    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseFromPlayers, event, "MageSetIncrease");
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.REGENERATION, 1, "MageSetRegeneration");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "MageSetRegeneration");
    }


    @Override
    public Material getDisplayMaterial() {
        return Material.SEEDS;
    }


    @Override
    public String getDisplayName() {
        return "&2&lMage";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&2&lMage Effects"));
        lore.add(CC.translate("&2 • &fDeal +10% damage to enemies"));
        return lore;
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "MageWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(20, 107, 2);
    }

    @Override
    public String getSwordName() {
        return "&2&lMage Dagger";
    }


    private ItemStack addDiamondArmorData(ItemStack oldItemStack) {
        ItemStack itemStack = oldItemStack.clone();
        Material material = itemStack.getType();
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setInteger("wine-armor-override", CrankedArmorAPI.getArmorStrengthFromItem(material));
        return nbtItem.getItem();
    }

    @Override
    public int getWeight() {
        return 0;
    }
}
