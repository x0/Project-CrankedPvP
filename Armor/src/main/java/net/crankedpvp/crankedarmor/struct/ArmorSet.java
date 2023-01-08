package net.crankedpvp.crankedarmor.struct;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.StringUtils;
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

    public String getColorAsString() {
        return this.getDisplayName().split("&l")[0];
    }

    public String getNameWithColor() {
        return this.getColorAsString() + StringUtils.getProperCase(this.getName());
    }

    public ItemStack buildHeroicUpgrade(int chance) {
        if(!(this instanceof Heroic)) {
            CrankedArmor.getInstance().getServer().getLogger().info(this.getName() + " is not heroicable");
            return null;
        }

        ItemBuilder itemBuilder = new ItemBuilder(Material.INK_SACK, 1, (short) 11);
        itemBuilder.setName("&e&lHeroic (" + this.getDisplayName() + "&e&l) Upgrade");
        itemBuilder.setLore("&7Drag n Drop this item onto any " + this.getNameWithColor(),
                "&7armor piece for a &e" + chance + "% &7chance",
                "&7to empower it with heroic buffs",
                "",
                "&eAbilities",
                "&f • &eSame armor strength as diamond armor",
                "&f • &e-5% Incoming Damage");
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "heroicUpgrade");
        nbtItem.setString("heroicType", this.getID());
        return nbtItem.getItem();
    }

    public ItemStack buildWeaponItem(Material material) {
        if(!(this instanceof Weapon))return null;
        Weapon weapon = (Weapon) this;
        ItemBuilder itemBuilder = new ItemBuilder(material, weapon.getWeaponName(), weapon.getWeaponLore());
        org.bukkit.enchantments.Enchantment enchantment = Arrays.stream(weapon.getWeaponMaterials()).collect(Collectors.toList()).contains(Material.BOW) ? org.bukkit.enchantments.Enchantment.ARROW_DAMAGE : org.bukkit.enchantments.Enchantment.DAMAGE_ALL;
        itemBuilder.addEnchantment(enchantment, 5);
        itemBuilder.addEnchantment(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
        cosmicData.setString("weaponType", this.getID());
        nbtItem.setString("weaponType", this.getID());
        return nbtItem.getItem();
    }

    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String color = getColorAsString();
        String enchantedString = "&f&ki&r"+color+"✧&f&ki&r &f&lPremade " + this.getDisplayName() + " Piece &f&l&nGenerator&r &f&ki&r"+color+"✧&f&ki&r";
        String regularString = "&f&ki&r"+color+"✧&f&ki&r " + this.getDisplayName() + " Piece &f&l&nGenerator&r &f&ki&r"+color+"✧&f&ki&r";
        String name = enchanted ? enchantedString : regularString;
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the " + this.getDisplayName().replace("&l", "").toLowerCase(Locale.ROOT) + " &7set collection",
                "");
        itemBuilder.addLoreLine("&f&l * 1x " + this.getBoots().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getLeggings().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getChestplate().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getHelmet().getItemMeta().getDisplayName());
        if(this instanceof Weapon) itemBuilder.addLoreLine("&f&l * 1x " + ((Weapon)this).getWeaponName());

        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "armorSetLootbox");
        nbtItem.setString("armorSetLootboxType", getID());
        nbtItem.setBoolean("enchanted", enchanted);
        nbtItem.setBoolean("random", random);
        player.getInventory().addItem(nbtItem.getItem());
    }

    public void givePlayerArmorSetBundle(Player player, boolean enchanted, boolean random) {
        String color = this.getDisplayName().split("&l")[0];
        String enchantedString = "&f&ki&r"+color+"☣&f&ki&r &f&lPremade " + this.getDisplayName() + " Godset &f&ki&r"+color+"☣&f&ki&r";
        String regularString = "&f&ki&r"+color+"☣&f&ki&r " + this.getDisplayName() + " Set Bundle &f&ki&r"+color+"☣&f&ki&r";
        String name = enchanted ? enchantedString : regularString;
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_PORTAL_FRAME, name,
                "&7Right-Click this bundle of treasures",
                "&7to receive ALL of the following rewards",
                "").setGlowing();
        itemBuilder.addLoreLine("&f&l * 1x " + this.getBoots().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getLeggings().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getChestplate().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getHelmet().getItemMeta().getDisplayName());

        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "armorSetBundle");
        nbtItem.setString("armorSetBundleType", getID());
        nbtItem.setBoolean("enchanted", enchanted);
        nbtItem.setBoolean("random", random);
        player.getInventory().addItem(nbtItem.getItem());
    }
}
