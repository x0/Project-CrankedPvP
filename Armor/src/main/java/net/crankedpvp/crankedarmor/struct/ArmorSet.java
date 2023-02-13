package net.crankedpvp.crankedarmor.struct;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.armorsets.KothArmorSet;
import net.crankedpvp.crankedarmor.cooldown.ArmorSetCooldownCache;
import net.crankedpvp.crankedenchants.struct.cache.cooldowns.EnchantCooldownCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.HookUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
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

    public void givePlayerHeroifiedArmorSet(Player player) {
        getSetItemsWithData().forEach(itemStack -> player.getInventory().addItem(CrankedArmorAPI.heroifyArmor(itemStack, this)));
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
        if(this instanceof KothArmorSet) return "&f";
        return this.getDisplayName().split("&l")[0];
    }

    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add(CC.translate("&3&lSets &8➥ &7You have &aequipped &7the " + getDisplayName() + " &7armorset!"));
        return message;
    }

    public String getNameWithColor() {
        return this.getColorAsString() + StringUtils.getProperCase(this.getName());
    }

    public ItemStack buildHeroicArmorUpgrade(int chance) {
        if(!(this instanceof Heroic)) {
            CrankedArmor.getInstance().getServer().getLogger().info(this.getName() + " is not heroicable");
            return null;
        }

        ItemBuilder itemBuilder = new ItemBuilder(Material.INK_SACK, 1, (short) 12);
        itemBuilder.setName("&b&lHeroic (&3&lArmor&b&l) Upgrade");
        itemBuilder.setLore(
                "&fHold the power of heroic armor,",
                "&fSlaying enemies without any issue.",
                "",
                "&eAbilities:",
                "&f • Upgrade diamond armor to heroic",
                "",
                "&7&oAttach this item to any armor",
                "&7&oto give it a visual override!",
                "",
                "&7To attach, place this item on armor",
                "&7Once applied, it cannot be removed!"
        );
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "heroicArmorUpgrade");
        //nbtItem.setString("heroicType", this.getID());
        return nbtItem.getItem();
    }

    public ItemStack buildHeroicWeaponUpgrade(int chance) {
        if(!(this instanceof Heroic)) {
            CrankedArmor.getInstance().getServer().getLogger().info(this.getName() + " is not heroicable");
            return null;
        }

        ItemBuilder itemBuilder = new ItemBuilder(Material.INK_SACK, 1, (short) 1);
        itemBuilder.setName("&c&lHeroic (&4&lWeapon&c&l) Upgrade");
        itemBuilder.setLore(
                "&fHold the power of a heroic weapon,",
                "&fSlaying enemies without any issue.",
                "",
                "&eAbilities:",
                "&f • Upgrade a weapon to a heroic one",
                "",
                "&7&oAttach this item to any weapon",
                "&7&oto give it a visual override!",
                "",
                "&7To attach, place this item on a weapon",
                "&7Once applied, it cannot be removed!"
        );
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "heroicWeaponUpgrade");
        //nbtItem.setString("heroicType", this.getID());
        return nbtItem.getItem();
    }

    public ItemStack buildHeroicHookUpgrade(int chance) {
        if(!(this instanceof Heroic)) {
            CrankedArmor.getInstance().getServer().getLogger().info(this.getName() + " is not heroicable");
            return null;
        }

        ItemBuilder itemBuilder = new ItemBuilder(Material.INK_SACK, 1, (short) 14);
        itemBuilder.setName("&6&lHeroic (&e&lGold Hook&6&l) Upgrade");
        itemBuilder.setLore(
                "&fHold the power of a heroic hook,",
                "&fSlaying enemies without any issue.",
                "",
                "&eAbilities:",
                "&f • Upgrade a hook to a heroic one",
                "",
                "&7&oAttach this item to any hook",
                "&7&oto give it a visual override!",
                "",
                "&7To attach, place this item on a hook",
                "&7Once applied, it cannot be removed!"
        );
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "heroicHookUpgrade");
        //nbtItem.setString("heroicType", this.getID());
        return nbtItem.getItem();
    }

    public ItemStack tryBuildSword() {
        if(!(this instanceof Weapon))return null;
        if(!(this instanceof Sword)) return null;
        Weapon weapon = (Weapon) this;
        Sword sword = (Sword) this;
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_SWORD, sword.getSwordName(), weapon.getWeaponLore());
        itemBuilder.addEnchantment(Enchantment.DAMAGE_ALL, 5);
        itemBuilder.addEnchantment(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
        cosmicData.setString("weaponType", this.getID());
        nbtItem.setString("weaponType", this.getID());
        return nbtItem.getItem();
    }

    public ItemStack tryBuildAxe() {
        if(!(this instanceof Weapon))return null;
        if(!(this instanceof Axe)) return null;
        Weapon weapon = (Weapon) this;
        Axe axe = (Axe) this;
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_AXE, axe.getAxeName(), weapon.getWeaponLore());
        itemBuilder.addEnchantment(Enchantment.DAMAGE_ALL, 5);
        itemBuilder.addEnchantment(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
        cosmicData.setString("weaponType", this.getID());
        nbtItem.setString("weaponType", this.getID());
        return nbtItem.getItem();
    }

    public ItemStack tryBuildHook() {
        if(!(this instanceof Weapon))return null;
        Weapon weapon = (Weapon) this;

        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_HOE, "&8» " + this.getColorAsString() + "&lThe Diamond Hook &8«", weapon.getWeaponLore());
        itemBuilder.addEnchantment(Enchantment.DAMAGE_ALL, 5);
        itemBuilder.addEnchantment(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
        cosmicData.setString("weaponType", this.getID());
        nbtItem.setString("weaponType", this.getID());
        return HookUtils.applyHookData(nbtItem.getItem());
    }

    public ItemStack tryBuildBow() {
        if(!(this instanceof Weapon))return null;
        if(!(this instanceof Bow)) return null;
        Weapon weapon = (Weapon) this;
        Bow bow = (Bow) this;
        ItemBuilder itemBuilder = new ItemBuilder(Material.BOW, bow.getBowName(), weapon.getWeaponLore());
        itemBuilder.addEnchantment(Enchantment.ARROW_INFINITE, 1);
        itemBuilder.addEnchantment(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        itemBuilder.addEnchantment(Enchantment.ARROW_DAMAGE, 5);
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
        if(this instanceof Weapon) {
            if(this instanceof Sword) itemBuilder.addLoreLine("&f&l * 1x " + ((Sword)this).getSwordName());
            if(this instanceof Axe) itemBuilder.addLoreLine("&f&l * 1x " + ((Axe)this).getAxeName());
            if(this instanceof Bow) itemBuilder.addLoreLine("&f&l * 1x " + ((Bow)this).getBowName());
        }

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

    public void registerCooldown(Player player, int cooldown) {
        CachedPlayer cacheManager = CacheManager.getInstance().getCachedPlayer(player);
        cacheManager.registerCache(new ArmorSetCooldownCache(this, cooldown));

    }

    public boolean isOnCooldown(Player player) {
        CachedPlayer cacheManager = CacheManager.getInstance().getCachedPlayer(player);
        if (!cacheManager.hasCache("armor_cooldown_" + this.getID())) return false;
        return ((ArmorSetCooldownCache) cacheManager.getCache("armor_cooldown_" + this.getID())).isActive();
    }
}
