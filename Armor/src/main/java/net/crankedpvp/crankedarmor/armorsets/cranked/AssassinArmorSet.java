package net.crankedpvp.crankedarmor.armorsets.cranked;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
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

public class AssassinArmorSet extends ArmorSet implements Listener, Weapon, Sword, Heroic, Weighable {

    private final double damagePercentIncreaseToPlayersBehind = 30;
    private final double damagePercentIncreaseToPlayers = 20;
    private final double damagePercentDecreaseFromPlayers = 10;

    @Override
    public String getName() {
        return "ASSASSIN";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&3&lAssassin Horns"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&3&lAssassin Shield"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&3&lAssassin Joggers"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&3&lAssassin Spiked Shoes"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public void onEquip(Player player) {
        PotionEffectUtils.bless(player);
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "AssassinSet");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "AssassinSet");
    }

    @Override
    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "AssassinSet");
            if(PlayerUtils.isPlayerBehind(attacker, attacked)) {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayersBehind, event, "AssassinSetBehind");
            }
        }

    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&3&lAssassin Effects"));
        message.add(CC.translate("&3 • &fDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies"));
        message.add(CC.translate("&3 • &fDeal +" + (int) this.damagePercentIncreaseToPlayersBehind + "% damage to enemies from behind"));
        message.add(CC.translate("&3 • &fEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you"));
        message.add(CC.translate("&3 • &fPermanent Speed IV."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oFrom the fiery depths of the underworld,"));
        lore.add(CC.translate("&7&oThis armor set shows you when it's time"));
        lore.add(CC.translate("&7&ofor a fresh start."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&3&lAssassin Effects"));
        lore.add(CC.translate("&3 • &fDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies"));
        lore.add(CC.translate("&3 • &fDeal +" + (int) this.damagePercentIncreaseToPlayersBehind + "% damage to enemies from behind"));
        lore.add(CC.translate("&3 • &fEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you"));
        lore.add(CC.translate("&3 • &fPermanent Speed IV."));
        //lore.add(CC.translate("&7(&oRequires all 4 assassin set items.&7)"));
        return lore;
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.GOLD_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&3&lAssassin";
    }

    /*
    @Override
    public String getWeaponName() {
        return "&3&lAssassin Scythe";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oFrom the fiery depths of the underworld,"));
        lore.add(CC.translate("&7&oThis armor set shows you when it's time"));
        lore.add(CC.translate("&7&ofor a fresh start."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&3&lAssassin Effects"));
        lore.add(CC.translate("&3 • &fDeal +5% damage to enemies"));
        lore.add(CC.translate("&3 • &fDeal +10% damage to enemies from behind"));
        //lore.add(CC.translate("&7(&oRequires all 4 assassin set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD };
    }

     */

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(5, event, "AssassinWeapon");
            if(PlayerUtils.isPlayerBehind(attacker, attacked)) {
                super.getDamageHandler().increaseDamage(10, event, "AssassinWeaponBehind");
            }
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(3, 177, 252);
    }

    @Override
    public String getSwordName() {
        return "&3&lAssassin Scythe";
    }

    @Override
    public int getWeight() {
        return 4;
    }
}
