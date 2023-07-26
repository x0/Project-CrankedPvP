package net.crankedpvp.crankedarmor.armorsets.cranked;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.old.LucidAbilityCooldown;
import net.crankedpvp.crankedarmor.listeners.SpectreSetListener;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SpectreArmorSet extends ArmorSet implements Weapon, Heroic {
    public List<UUID> immuneList;

    public SpectreArmorSet() {
        CrankedArmor.getInstance().getServer().getPluginManager().registerEvents(new SpectreSetListener(), CrankedArmor.getInstance());
        this.immuneList = new ArrayList<>();
    }

    private final double damagePercentIncreaseToPlayers = 12.5;
    private final double damagePercentDecreaseFromPlayers = 12.5;

    @ConfigValue
    private double spectreAbilityChancePercent = 2.5;

    @ConfigValue
    private int spectreAbilityDurationInSeconds = 3;

    @Override
    public String getName() {
        return "SPECTRE";
    }

    @Override
    public String getDisplayName() {
        return "&d&lSpectre";
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.WATCH;
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &d&lSpectre Crown &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &d&lSpectre Shirt &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &d&lSpectre Shorts &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &d&lSpectre Flash Boots &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&d&lSPECTRE SET BONUS"));
        message.add(CC.translate("&f • &d+" + this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        message.add(CC.translate("&f • &d-" + this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        message.add(CC.translate("&f • &dSpectre Vanishing Ability."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oA license to kill also"));
        lore.add(CC.translate("&7&omeans a license Not to kill."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&d&lSPECTRE SET BONUS"));
        lore.add(CC.translate("&f • &d+" + this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        lore.add(CC.translate("&f • &d-" + this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        lore.add(CC.translate("&f • &dSpectre Vanishing Ability."));
        lore.add(CC.translate("&7(&oRequires all 4 spectre set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "SpectreSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "SpectreSet");

            if (CooldownUtils.isCooldownActive(attacked, "spectreAbility")) {
                return;
            }

            if (Math.random() < this.spectreAbilityChancePercent) {
                CooldownUtils.registerCooldown(attacked, new LucidAbilityCooldown("spectreAbility", 60));
                procSpectreAbility(attacked);
            }
        }
    }


    public void procSpectreAbility(Player player) {
        player.sendMessage(CC.translate("&d&l* SPECTRE VANISHING ABILITY [&7" + this.spectreAbilityDurationInSeconds + "s&d&l] *"));
        player.sendMessage(CC.translate("&7&o(Immune to all incoming damage)"));

        player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 20 * this.spectreAbilityDurationInSeconds, 2,false));
        this.immuneList.add(player.getUniqueId());

        Bukkit.getScheduler().runTaskLaterAsynchronously(CrankedArmor.getInstance(), ()-> {
            this.immuneList.remove(player.getUniqueId());
        },spectreAbilityDurationInSeconds * 20L);

    }


    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&d&lSpectre&d&l)" : "&f&lArmor Lootbox (&d&lSpectre&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &dspectre &7set collection",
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

     */

    /*
    @Override
    public String getWeaponName() {
        return "&8✧ &d&lSpectre Scythe &8✧";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oA license to kill also"));
        lore.add(CC.translate("&7&omeans a license Not to kill."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&d&lSPECTRE WEAPON BONUS"));
        lore.add(CC.translate("&f • &d+10% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 spectre set items.&7)"));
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
            super.getDamageHandler().increaseDamage(10, event, "SpectreWeapon");
        }

    }


    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(84, 238, 255);
    }
}
