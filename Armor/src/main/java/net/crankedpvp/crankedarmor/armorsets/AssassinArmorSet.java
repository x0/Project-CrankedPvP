package net.crankedpvp.crankedarmor.armorsets;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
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
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AssassinArmorSet extends ArmorSet implements Listener, Weapon {

    @Override
    public String getName() {
        return "ASSASSIN";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &3&lAssassin Horns &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &3&lAssassin Shield &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &3&lAssassin Joggers &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &3&lAssassin Spiked Shoes &8✧"))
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

    @EventHandler
    public void onPotionEffectInRogueSet(PotionEffectAddEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        if (CrankedArmorAPI.getCurrentArmorSet(player) != null && Objects.equals(CrankedArmorAPI.getCurrentArmorSet(player), this)) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }
    }

    @Override
    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(15, event, "AssassinSet");
            if(PlayerUtils.isPlayerBehind(attacker, attacked)) {
                super.getDamageHandler().increaseDamage(15, event, "AssassinSetBehind");
            }
        }

    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&3&lASSASSIN SET BONUS"));
        message.add(CC.translate("&8 ● &3+15% Outgoing Damage"));
        message.add(CC.translate("&8 ● &3+15% Outgoing Damage from behind"));
        message.add(CC.translate("&8 ● &3Permanent Speed IV."));
        message.add(CC.translate("&8 ● &3Auto Bless"));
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
        lore.add(CC.translate("&3&lASSASSIN SET BONUS"));
        lore.add(CC.translate("&8 ● &3+15% Outgoing Damage"));
        lore.add(CC.translate("&8 ● &3+15% Outgoing Damage from behind"));
        lore.add(CC.translate("&8 ● &3Permanent Speed IV."));
        lore.add(CC.translate("&8 ● &3Auto Bless"));
        lore.add(CC.translate("&7(&oRequires all 4 assassin set items.&7)"));
        return lore;
    }

    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&3&lAssassin&d&l)" : "&f&lArmor Lootbox (&3&lAssassin&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &3assassin &7set collection",
                "");
        itemBuilder.addLoreLine("&f&l * 1x " + this.getBoots().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getLeggings().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getChestplate().getItemMeta().getDisplayName());
        itemBuilder.addLoreLine("&f&l * 1x " + this.getHelmet().getItemMeta().getDisplayName());

        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "armorSetLootbox");
        nbtItem.setString("armorSetLootboxType", getID());
        nbtItem.setBoolean("enchanted", enchanted);
        nbtItem.setBoolean("random", random);
        player.getInventory().addItem(nbtItem.getItem());
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.GOLD_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&3&lAssassin";
    }

    @Override
    public String getWeaponName() {
        return "&3&lAssassin Scythe";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oFrom the fiery depths of the underworld,"));
        lore.add(CC.translate("&7&oThis armor set shows you when it's time"));
        lore.add(CC.translate("&7&ofor a fresh start."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&3&lASSASSIN WEAPON BONUS"));
        lore.add(CC.translate("&8 ● &3+5% Outgoing Damage"));
        lore.add(CC.translate("&8 ● &3+10% Outgoing Damage from behind"));
        lore.add(CC.translate("&7(&oRequires all 4 assassin set items.&7)"));
        return lore;
    }

    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD };
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(5, event, "AssassinWeapon");
            if(PlayerUtils.isPlayerBehind(attacker, attacked)) {
                super.getDamageHandler().increaseDamage(10, event, "AssassinWeaponBehind");
            }
        }

    }

}
