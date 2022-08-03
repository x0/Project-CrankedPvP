package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class SacredArmorSet extends ArmorSet {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 5;

    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 7.5;

    @Override
    public String getName() {
        return "SACRED";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &b&lSacred Grail &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &b&lSacred Chained Torso &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &b&lSacred Jeans &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &b&lSacred Jumpers &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&b&lSACRED SET BONUS"));
        message.add(CC.translate("&8 ● &b+5% Outgoing Damage."));
        message.add(CC.translate("&8 ● &b-7.5% Incoming Damage."));
        message.add(CC.translate("&8 ● &b+5% Outgoing Axe Damage."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add("&7&oYour sacred space is where you");
        lore.add("&7&ocan find yourself again and again.");
        lore.add(CC.translate(""));
        lore.add(CC.translate("&b&lSACRED SET BONUS"));
        lore.add(CC.translate("&8 ● &b+5% Outgoing Damage."));
        lore.add(CC.translate("&8 ● &b-7.5% Incoming Damage."));
        lore.add(CC.translate("&8 ● &b+5% Outgoing Axe Damage."));
        lore.add(CC.translate("&7(&oRequires all 4 sacred set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            if (attacker.getItemInHand() != null && attacker.getItemInHand().getType().name().endsWith("_AXE")) {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers + 5, event, "SacredSetAxe");
            } else {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "SacredSet");
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "SacredSet");
        }
    }
}
