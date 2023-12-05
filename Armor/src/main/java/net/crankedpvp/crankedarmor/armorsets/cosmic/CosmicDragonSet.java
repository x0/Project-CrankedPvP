package net.crankedpvp.crankedarmor.armorsets.cosmic;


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
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PotionEffectAddEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CosmicDragonSet extends ArmorSet implements Listener, Weapon, Sword, Heroic, Weighable {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 15;

    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 20;


    @Override
    public String getName() {
        return "Dragon";
    }

    public ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET)).setName(CC.translate("&e&lDecapitated Dragon Skull")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE)).setName(CC.translate("&e&lFiery Chestplate of Dragons")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS)).setName(CC.translate("&e&lScorched Leggings of Dragons")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4).addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS)).setName(CC.translate("&e&lDragon Slayer Battle Boots")).addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)                .addEnchantment(Enchantment.DEPTH_STRIDER, 3)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&e&lDragon Effects"));
        message.add(CC.translate("&e • &fDeal +15% damage to enemies"));
        message.add(CC.translate("&e • &fEnemies deal 15% less damage to you"));
        message.add(CC.translate("&e • &fImmune to slowness."));
        message.add(CC.translate("&e • &fChance to reflect silence"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oDid dragons even exist..?"));
        lore.add(CC.translate("&7&oWait, do they still exist..?"));
        lore.add(CC.translate("&7&oUnleash undeniable power with this set."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lDragon Effects"));
        lore.add(CC.translate("&e • &fDeal +15% damage to enemies"));
        lore.add(CC.translate("&e • &fEnemies deal 15% less damage to you"));
        lore.add(CC.translate("&e • &fImmune to slowness."));
        lore.add(CC.translate("&e • &fChance to reflect silence"));
        //lore.add(CC.translate("&7(&oRequires all 4 dragon set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "DragonSetIncrease");
        }
    }

    @Override
    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "DragonSetReduce");
        }
    }

    public void onEquip(Player player) {
    }

    public void onUnequip(Player player) {
    }


    @Override
    public Material getDisplayMaterial() {
        return Material.EYE_OF_ENDER;
    }


    @Override
    public String getDisplayName() {
        return "&e&lDragon";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&e&lDragon Effects"));
        lore.add(CC.translate("&e • &fDeal +10% damage to enemies"));
        //lore.add(CC.translate("&7(&oRequires all 4 dragon set items.&7)"));
        return lore;
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "DragonWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(232, 220, 0);
    }

    @Override
    public String getSwordName() {
        return "&e&lDragon Dagger &8✧";
    }



    @EventHandler
    public void onPotionEffectInKothSet(PotionEffectAddEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        if (CrankedArmorAPI.getCurrentArmorSet(player) != null && Objects.equals(CrankedArmorAPI.getCurrentArmorSet(player), this)) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }
    }

    @Override
    public int getWeight() {
        return 8;
    }
}
