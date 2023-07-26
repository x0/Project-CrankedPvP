package net.crankedpvp.crankedarmor.armorsets.cranked;

import io.netty.util.internal.ThreadLocalRandom;
import net.crankedpvp.crankedarmor.cooldowns.old.LucidAbilityCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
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
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LucidArmorSet extends ArmorSet implements Weapon, Heroic {

    @ConfigValue
    private long abilityDuration = 3;

    @ConfigValue
    private double abilityChance = 2.5;

    @ConfigValue
    private int abilityCooldown = 120;

    private final double damagePercentIncreaseToPlayers = 15;

    private final double damagePercentDecreaseFromPlayers = 15;

    @Override
    public String getName() {
        return "LUCID";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &5&lLucid Eyes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &5&lLucid Bloody Chain &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &5&lLucid Skirt &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &5&lLucid Slippers &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&5&lLUCID SET BONUS"));
        message.add(CC.translate("&f • &5+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        message.add(CC.translate("&f • &5-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        message.add(CC.translate("&f • &5Blinding Ability."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oLucid dreaming is dreaming but"));
        lore.add(CC.translate("&7&oyou being aware that you're doing it."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&5&lLUCID SET BONUS"));
        lore.add(CC.translate("&f • &5+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        lore.add(CC.translate("&f • &5-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        lore.add(CC.translate("&f • &5Blinding Ability."));
        lore.add(CC.translate("&7(&oRequires all 4 lucid set items.&7)"));
        return lore;
    }

    public void procLucidAbility(Player player) {
        if (CooldownUtils.isCooldownActive(player, "lucidAbility")) {
            return;
        }

        CooldownUtils.registerCooldown(player, new LucidAbilityCooldown("lucidAbility", abilityCooldown));
        player.sendMessage(CC.translate("&5&lLucid &8➥ &5Your body fades from existence..."));
        List<Player> players = player.getNearbyEntities(50D, 50D, 50D)
                        .stream().filter(entity -> entity instanceof Player)
                        .map(entity -> (Player)entity)
                        .collect(Collectors.toList());
        players.forEach(loopPlayer -> loopPlayer.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 5, 1, false, false)));
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "LucidSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "LucidSet");
            if (ThreadLocalRandom.current().nextDouble(100) < abilityChance) {
                procLucidAbility(attacked);
            }
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.MAGMA_CREAM;
    }

    @Override
    public String getDisplayName() {
        return "&5&lLucid";
    }

    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&5&lLucid&d&l)" : "&f&lArmor Lootbox (&5&lLucid&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &5lucid &7set collection",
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
        return "&8✧ &5&lLucid Dagger &8✧";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oLucid dreaming is dreaming but"));
        lore.add(CC.translate("&7&oyou being aware that you're doing it."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&5&lLUCID WEAPON BONUS"));
        lore.add(CC.translate("&f • &5+10% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 lucid set items.&7)"));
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
            super.getDamageHandler().increaseDamage(10, event, "LucidWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(151, 33, 255);
    }


}
