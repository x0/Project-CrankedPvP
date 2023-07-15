package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.cooldown.PiratePhoenixCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.tasks.PirateFireEffectTask;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class PirateArmorSet extends ArmorSet implements Heroic, Weapon, Sword {

    @ConfigValue
    private  double damagePercentIncreaseToPlayers = 20;


    @Override
    public String getName() {
        return "PIRATE";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8» &c&lPirate Cap &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8» &c&lPirate Coat &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8» &c&lPirate Pantaloons &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8» &c&lPirate Boots &8«"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oOne of the most deadly set for"));
        lore.add(CC.translate("&7&othose who are aggressive damage"));
        lore.add(CC.translate("&7&odealers!"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lEffects:"));
        lore.add(CC.translate("&f • Deal an extra " + (int) this.damagePercentIncreaseToPlayers + "% damage to all enemies."));
        lore.add(CC.translate("&f • Look cool with a neat fire effect."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lAbility:"));
        lore.add(CC.translate("&fWhile wearing this set, you can become"));
        lore.add(CC.translate("&fa Phoenix and go up to full health!"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "LeviathanSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacked.getHealth() - event.getFinalDamage() <= 0) {
            if (CooldownUtils.isCooldownActive(attacked, "piratePhoenix")) {
                attacked.sendMessage(CC.translate("&c&l* PIRATE PHOENIX ON COOLDOWN &7[" + CooldownUtils.getFormattedCooldown(attacked, "piratePhoenix") + "&7] &c&l*"));
                return;
            }
            ArmorSet attackerSet = CrankedArmorAPI.getCurrentArmorSet(attacked);
            if (attackerSet != null && attackerSet.getID().equals("rover") && CrankedArmorAPI.isPlayersWeaponSameAsSet((Player) attacker)) {
                attacked.sendMessage(CC.translate("&f&l* ROVER WEAPON &7[Blocked Phoenix] &f&l*"));

                return;
            }
            CooldownUtils.registerCooldown(attacked, new PiratePhoenixCooldown("piratePhoenix", 600));
            attacked.setHealth(attacked.getMaxHealth());
            attacked.playSound(attacked.getLocation(), Sound.ENDERDRAGON_GROWL, 2, 2);
            attacked.sendMessage("");
            attacked.sendMessage(CC.translate("&c&l* PIRATE PHOENIX &7[10m Cooldown] &c&l*"));
            attacked.sendMessage(CC.translate("&7(( You have healed back to full health! ))"));
            attacked.sendMessage("");
            for (Player other : PVPUtils.getNearbyEnemyPlayersExceptPlayer(attacked, 8)) {
                other.sendMessage(CC.translate("&c&l* PIRATE PHOENIX &7[" + attacked.getName() + "&7] &c&l*"));
            }
        }

    }

    public void onEquip(Player player) {
        PirateFireEffectTask.firePlayers.add(player.getUniqueId());
    }

    public void onUnequip(Player player) {
        PirateFireEffectTask.firePlayers.remove(player.getUniqueId());
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.FLINT_AND_STEEL;
    }

    @Override
    public String getDisplayName() {
        return "&c&lPirate";
    }

    @Override
    public String getSwordName() {
        return "&8» &c&lPirate Scythe &8«";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lPirate Effects:"));
        lore.add(CC.translate("&f • Have a 15% chance to negate Holy White Scrolls."));
        return lore;
    }

    @Override
    public Color getColor() {
        return Color.fromRGB( 253, 42, 38 );
    }
}
