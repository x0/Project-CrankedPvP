package net.crankedpvp.crankedarmor.armorsets.cranked;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class LuciferArmorSet extends ArmorSet implements Weapon, Heroic {

    private final double damagePercentIncreaseToPlayers = 30;
    private final double damagePercentDecreaseFromPlayers = 30;

    @Override
    public String getName() {
        return "LUCIFER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &4&lL&c&lu&4&lc&c&li&4&lf&c&le&4&lr &c&lH&4&lo&c&lr&4&ln&c&ls &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &4&lL&c&lu&4&lc&c&li&4&lf&c&le&4&lr &c&lW&4&li&c&ln&4&lg&c&ls &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &4&lL&c&lu&4&lc&c&li&4&lf&c&le&4&lr &c&lC&4&lh&c&la&4&lp&c&ls &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &4&lL&c&lu&4&lc&c&li&4&lf&c&le&4&lr &4&lT&c&lr&4&le&c&la&4&ld&c&ls &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    //TODO effect

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&4&lL&c&lU&4&lC&c&lI&4&lF&c&lE&4&lR &c&lSET BONUS"));
        message.add(CC.translate("&f • &4+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        message.add(CC.translate("&f • &4-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        message.add(CC.translate("&f • &4Permanent Speed IV Effect"));
        message.add(CC.translate("&f • &4Immune to natures wrath"));
        message.add(CC.translate("&f • &4Immune to headless ability"));
        message.add(CC.translate("&f • &4Bearing Torch Ability"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oCareful. Too much tequila can bring the"));
        lore.add(CC.translate("&7&odevil out of anyone. But, I will make"));
        lore.add(CC.translate("&7&oyou a believer, of course.."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lL&c&lU&4&lC&c&lI&4&lF&c&lE&4&lR &c&lS&4&lE&c&lT &4&lB&c&lO&4&lN&c&lU&4&lS"));
        lore.add(CC.translate("&f • &4+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        lore.add(CC.translate("&f • &4-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        lore.add(CC.translate("&f • &4Permanent Speed IV Effect"));
        lore.add(CC.translate("&f • &4Immune to natures wrath"));
        lore.add(CC.translate("&f • &4Immune to headless ability"));
        lore.add(CC.translate("&f • &4Bearing Torch Ability"));
        return lore;
    }



    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "LuciferSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "LuciferSet");
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "LuciferSet");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "LuciferSet");

    }

    @Override
    public Material getDisplayMaterial() {
        return Material.ENCHANTMENT_TABLE;
    }

    @Override
    public String getDisplayName() {
        return "&4&lL&c&lu&4&lc&c&li&4&lf&c&le&4&lr";
    }

    /*

    @Override
    public String getWeaponName() {
        return "&8✧ &4&lL&c&lu&4&lc&c&li&4&lf&c&le&4&lr Scythe &8✧";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oCareful. Too much tequila can bring the"));
        lore.add(CC.translate("&7&odevil out of anyone. But, I will make"));
        lore.add(CC.translate("&7&oyou a believer, of course.."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lL&c&lU&4&lC&c&lI&4&lF&c&lE&4&lR &c&lS&4&lE&c&lT &4&lW&c&lE&4&lA&c&lP&4&lO&c&lN &4&lB&c&lO&4&lN&c&lU&4&lS"));
        lore.add(CC.translate("&f • &4+15% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 lucifer set items.&7)"));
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
            super.getDamageHandler().increaseDamage(15, event, "LuciferWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(201, 0, 0);
    }
}
