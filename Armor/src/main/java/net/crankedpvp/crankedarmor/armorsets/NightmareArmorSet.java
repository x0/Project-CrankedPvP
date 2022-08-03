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

public class NightmareArmorSet extends ArmorSet {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 15;

    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 10;

    @Override
    public String getName() {
        return "NIGHTMARE";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &8&lNightmare Sleepy Eyes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &8&lNightmare Chest &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &8&lNightmare Shorts Eyes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &8&lNightmare Feet Eyes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&8&lNIGHTMARE SET BONUS"));
        message.add(CC.translate("&8 ● &8+15% Outgoing Damage."));
        message.add(CC.translate("&8 ● &8-10% Incoming Damage."));
        message.add(CC.translate("&8 ● &8Headless Ability."));
        message.add(CC.translate("&8 ● &8Chance to revert Negative Effects."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oTeamwork makes the dream work,"));
        lore.add(CC.translate("&7&out a vision becomes a nightmare when"));
        lore.add(CC.translate("&7&the leader has a big dream and a bad team."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&8&lNIGHTMARE SET BONUS"));
        lore.add(CC.translate("&8 ● &8+15% Outgoing Damage."));
        lore.add(CC.translate("&8 ● &8-10% Incoming Damage."));
        lore.add(CC.translate("&8 ● &8Headless Ability."));
        lore.add(CC.translate("&8 ● &8Chance to revert Negative Effects."));
        lore.add(CC.translate("&7(&oRequires all 4 nightmare set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "NightmareSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "NightmareSet");
        }
    }
}
