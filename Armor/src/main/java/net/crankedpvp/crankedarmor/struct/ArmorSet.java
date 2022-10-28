package net.crankedpvp.crankedarmor.struct;

import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public abstract class ArmorSet implements Listener {

    @Getter
    private final DamageHandler damageHandler;

    public ArmorSet() {
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
    }

    public abstract String getName();

    protected abstract ItemStack getHelmet();

    protected abstract ItemStack getChestplate();

    protected abstract ItemStack getLeggings();

    protected abstract ItemStack getBoots();

    public abstract List<String> getEquipMessage();

    public abstract List<String> getArmorLore();

    public abstract Material getDisplayMaterial();

    public abstract String getDisplayName();

    public abstract void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random);

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {}

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {}

    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {}

    public void onWeaponAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {}

    public void onEquip(Player player) {}

    public void onUnequip(Player player) {}

    public List<ItemStack> getArmorSet() {
        return Arrays.asList(this.getHelmet(), this.getChestplate(), this.getLeggings(), this.getBoots());
    }

    public String getID() {
        return this.getName().toLowerCase(Locale.ROOT).replace(" ", "");
    }

    public void givePlayerArmorSet(Player player) {
        getSetItemsWithData().forEach(itemStack -> player.getInventory().addItem(itemStack));
    }

    public List<ItemStack> getSetItemsWithData() {
        return this.getArmorSet().stream().map(this::applyData).collect(Collectors.toList());
    }

    public ItemStack applyData(ItemStack itemStack) {
        ItemBuilder itemBuilder = new ItemBuilder(itemStack).addLore(this.getArmorLore());
        NBTItem nbtItem = new NBTItem(itemBuilder.build());
        NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
        cosmicData.setString("armorSetType", this.getName());
        nbtItem.setString("armorSet", this.getID());
        return nbtItem.getItem();
    }


    public ItemStack getDisplayItem() {
        ItemBuilder itemBuilder = new ItemBuilder(getDisplayMaterial(), "&f&lArmor Set: &r" + this.getDisplayName(), this.getArmorLore());
        itemBuilder.addLore("", "&7&oClick to view this armor set category");
        return itemBuilder.colorize().build();
    }

    public ItemStack buildWeaponItem(Material material) {
        if(!(this instanceof Weapon))return null;
        Weapon weapon = (Weapon) this;
        ItemBuilder itemBuilder = new ItemBuilder(material, "&8✧ " + weapon.getWeaponName() + " &8✧", weapon.getWeaponLore());
        org.bukkit.enchantments.Enchantment enchantment = Arrays.stream(weapon.getWeaponMaterials()).collect(Collectors.toList()).contains(Material.BOW) ? org.bukkit.enchantments.Enchantment.ARROW_DAMAGE : org.bukkit.enchantments.Enchantment.DAMAGE_ALL;
        itemBuilder.addEnchantment(enchantment, 5);
        itemBuilder.addEnchantment(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
        cosmicData.setString("weaponType", this.getID());
        nbtItem.setString("weaponType", this.getID());
        return nbtItem.getItem();
    }

}
