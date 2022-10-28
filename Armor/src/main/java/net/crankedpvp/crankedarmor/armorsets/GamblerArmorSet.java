package net.crankedpvp.crankedarmor.armorsets;

import de.tr7zw.nbtapi.NBTItem;
import io.netty.util.internal.ThreadLocalRandom;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.GamblerAbilityCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class GamblerArmorSet extends ArmorSet implements Weapon {

    private final List<Player> gambleAbilityPlayers = new ArrayList<>();

    @ConfigValue
    private final long abilityDuration = 7;

    @ConfigValue
    private final double abilityChance = 2.5;

    @ConfigValue
    private final int abilityCooldown = 60;

    @ConfigValue
    private final double damagePercentIncreaseToPlayers = 50;

    @ConfigValue
    private final double damagePercentIncreaseFromPlayers = 50;


    @Override
    public String getName() {
        return "GAMBLER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &d&lGambler's Poker Hat &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &d&lGamblers Waistcoat &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &d&lGamblers Lucky Undies &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &d&lGamblers Black Leather Shoes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            double damageAddition = gambleAbilityPlayers.contains(attacker) ? this.damagePercentIncreaseToPlayers + 10 : this.damagePercentIncreaseToPlayers;
            super.getDamageHandler().increaseDamage(damageAddition, event, "GamblerSet");
            if (ThreadLocalRandom.current().nextDouble(100) < abilityChance) {
                procGamblerEffect(attacker);
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            double damageAddition = gambleAbilityPlayers.contains(attacker) ? this.damagePercentIncreaseFromPlayers + 10 : this.damagePercentIncreaseFromPlayers;
            super.getDamageHandler().increaseDamage(damageAddition, event, "GamblerSet");
        }
    }

    public void procGamblerEffect(Player player) {
        if (CooldownUtils.isCooldownActive(player, "gamblerAbility")) {
            return;
        }

        CooldownUtils.registerCooldown(player, new GamblerAbilityCooldown("gamblerAbility", abilityCooldown));
        this.gambleAbilityPlayers.add(player);
        player.sendMessage(CC.translate("&d&lGambler &8➥ &dYou dive deeper into gambling..."));
        CrankedArmor.getInstance().getServer().getScheduler().runTaskLater(CrankedArmor.getInstance(), () -> {
            this.gambleAbilityPlayers.remove(player);
            player.sendMessage(CC.translate("&d&lGambler &8➥ &cYour gambler ability has worn off"));
        }, this.abilityDuration * 20L);
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&d&lGAMBLERS SET BONUS"));
        message.add(CC.translate("&8 ● &d+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage"));
        message.add(CC.translate("&8 ● &d+" + (int) this.damagePercentIncreaseFromPlayers + "% Incoming Damage"));
        message.add(CC.translate("&8 ● &dGamblers Ability"));
        message.add(CC.translate("   &7&o(+10% Outgoing Damage, +10% Incoming Damage)"));
        //message.add(CC.translate("   &7&o+10% Incoming Damage"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oOnly a true gambler will equip this"));
        lore.add(CC.translate("&7&oarmor set. Are you willing to deal crazy"));
        lore.add(CC.translate("&7&odamage at the expense of receiving the same?"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&d&lGAMBLERS SET BONUS"));
        lore.add(CC.translate("&8 ● &d+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage"));
        lore.add(CC.translate("&8 ● &d+" + (int) this.damagePercentIncreaseFromPlayers + "% Incoming Damage"));
        lore.add(CC.translate("&8 ● &dGamblers Ability"));
        //lore.add(CC.translate("    &7&o+10% Outgoing Damage"));
        //lore.add(CC.translate("    &7&o+10% Incoming Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 gambler set items.&7)"));
        return lore;
    }

    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&d&lGambler&d&l)" : "&f&lArmor Lootbox (&d&lGambler&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &dgambler &7set collection",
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
        return Material.DIAMOND;
    }

    @Override
    public String getDisplayName() {
        return "&d&lGambler";
    }


    @Override
    public String getWeaponName() {
        return "&d&lGambler Machete";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oOnly a true gambler will equip this"));
        lore.add(CC.translate("&7&oarmor set. Are you willing to deal crazy"));
        lore.add(CC.translate("&7&odamage at the expense of receiving the same?"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&d&lGAMBLER WEAPON BONUS"));
        lore.add(CC.translate("&8 ● &d+20% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 gambler set items.&7)"));
        return lore;
    }

    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD, Material.DIAMOND_AXE };
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(20, event, "GamblerWeapon");
        }

    }

}
