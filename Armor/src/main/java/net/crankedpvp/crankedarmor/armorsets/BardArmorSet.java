package net.crankedpvp.crankedarmor.armorsets;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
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

public class BardArmorSet extends ArmorSet implements Listener, Weapon, Sword, Heroic {

    @ConfigValue
    private double damagePercentIncreaseFromPlayers = 50;


    @Override
    public String getName() {
        return "Bard";
    }

    public ItemStack getHelmet() {
        return addDiamondArmorData((new ItemBuilder(Material.GOLD_HELMET)).setName(CC.translate("&8✧ &6&lBard Helmet &8✧")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).setUnbreakable(true).build());

    }

    public ItemStack getChestplate() {
        return addDiamondArmorData((new ItemBuilder(Material.GOLD_CHESTPLATE)).setName(CC.translate("&8✧ &6&lBard Chestplate &8✧")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).setUnbreakable(true).build());
    }

    public ItemStack getLeggings() {
        return addDiamondArmorData((new ItemBuilder(Material.GOLD_LEGGINGS)).setName(CC.translate("&8✧ &6&lBard Leggings &8✧")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).setUnbreakable(true).build());
    }

    public ItemStack getBoots() {
        return addDiamondArmorData((new ItemBuilder(Material.GOLD_BOOTS)).setName(CC.translate("&8✧ &6&lBard Boots &8✧")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).setUnbreakable(true).build());
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&6&lBard Effects"));
        message.add(CC.translate("&6 • &fEnemies deal 50% more damage to you"));
        message.add(CC.translate("&6 • &fPermanent Speed IV Effect"));
        message.add(CC.translate("&6 • &fSugar: Speed"));
        message.add(CC.translate("&6 • &fFeather: Jump Boost"));
        message.add(CC.translate("&6 • &fBlaze Powder: Strength"));
        message.add(CC.translate("&6 • &fIron Ingot: Resistance"));
        message.add(CC.translate("&6 • &fGhast Tear: Regeneration"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oA team player is the best player."));
        lore.add(CC.translate("&7&oTake one for the team to provide"));
        lore.add(CC.translate("&7&ounstoppable buffs for your teammates."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lBard Effects"));
        lore.add(CC.translate("&6 • &fEnemies deal 50% more damage to you"));
        lore.add(CC.translate("&6 • &fPermanent Speed IV Effect"));
        lore.add(CC.translate("&6 • &fSugar: Speed"));
        lore.add(CC.translate("&6 • &fFeather: Jump Boost"));
        lore.add(CC.translate("&6 • &fIron Ingot: Resistance"));
        lore.add(CC.translate("&6 • &fGhast Tear: Regeneration"));
        lore.add(CC.translate("&6 • &fBlaze Powder: Strength"));
        return lore;
    }

    @Override
    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseFromPlayers, event, "BardSetIncrease");
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "BardSetSpeed");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "BardSetSpeed");
    }


    @Override
    public Material getDisplayMaterial() {
        return Material.GOLDEN_APPLE;
    }


    @Override
    public String getDisplayName() {
        return "&6&lBard";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lBard Effects"));
        lore.add(CC.translate("&6 • &f+10% Outgoing Damage"));
        return lore;
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "BardWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(232, 116, 0);
    }

    @Override
    public String getSwordName() {
        return "&8✧ &6&lBards Dagger &8✧";
    }


    private ItemStack addDiamondArmorData(ItemStack oldItemStack) {
        ItemStack itemStack = oldItemStack.clone();
        Material material = itemStack.getType();
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setInteger("wine-armor-override", getArmorStrengthFromItem(material));
        return nbtItem.getItem();
    }

    private int getArmorStrengthFromItem(Material material) {
        switch(material) {
            case GOLD_HELMET:
            case GOLD_BOOTS:
                return 3;
            case GOLD_CHESTPLATE:
                return 8;
            case GOLD_LEGGINGS:
                return 6;
            default:
                return 0;
        }
    }
}
