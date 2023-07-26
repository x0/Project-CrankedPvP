package net.crankedpvp.crankedarmor.armorsets.cranked;

import io.netty.util.internal.ThreadLocalRandom;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.old.GamblerAbilityCooldown;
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

import java.util.ArrayList;
import java.util.List;

public class JuggernautArmorSet extends ArmorSet implements Weapon, Heroic {

    private final List<Player> juggernautAbilityPlayers = new ArrayList<>();

    @ConfigValue
    private long abilityDuration = 7;

    @ConfigValue
    private double abilityChance = 2.5;

    @ConfigValue
    private int abilityCooldown = 60;

    private final double damagePercentIncreaseToPlayers = 5;

    private final double damagePercentDecreaseFromPlayers = 30;


    @Override
    public String getName() {
        return "JUGGERNAUT";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &6&lJuggernaut's Helmet &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &6&lJuggernaut's Bullet-Proof Vest &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &6&lJuggernaut's Metal Legs &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &6&lJuggernaut's Stompers &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            double damageAddition = juggernautAbilityPlayers.contains(attacker) ? this.damagePercentIncreaseToPlayers + 30 : this.damagePercentIncreaseToPlayers;
            super.getDamageHandler().increaseDamage(damageAddition, event, "JuggernautSet");
            if (ThreadLocalRandom.current().nextDouble(100) < abilityChance) {
                procJuggernautEffect(attacker);
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            double damageAddition = juggernautAbilityPlayers.contains(attacker) ? this.damagePercentDecreaseFromPlayers - 20 : this.damagePercentDecreaseFromPlayers;
            super.getDamageHandler().reduceDamage(damageAddition, event, "JuggernautSet");
        }
    }

    public void procJuggernautEffect(Player player) {
        if (CooldownUtils.isCooldownActive(player, "juggernautAbility")) {
            return;
        }

        CooldownUtils.registerCooldown(player, new GamblerAbilityCooldown("juggernautAbility", abilityCooldown));
        this.juggernautAbilityPlayers.add(player);
        player.sendMessage(CC.translate("&6&lJuggernaut &8➥ &6Your juggernaut armor begins to malfunction..."));
        CrankedArmor.getInstance().getServer().getScheduler().runTaskLater(CrankedArmor.getInstance(), () -> {
            this.juggernautAbilityPlayers.remove(player);
            player.sendMessage(CC.translate("&6&lJuggernaut &8➥ &cYour juggernaut armor reinstates itself"));
        }, this.abilityDuration * 20L);
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&6&lJUGGERNAUT SET BONUS"));
        message.add(CC.translate("&f • &6+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage"));
        message.add(CC.translate("&f • &6-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage"));
        message.add(CC.translate("&f • &6Malfunction Ability"));
        message.add(CC.translate("   &7&o(+20% Incoming Damage, +30% Outgoing Damage)"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oNobody can stop the juggernaut."));
        lore.add(CC.translate("&7&oIt's heavily armored and prepared to"));
        lore.add(CC.translate("&7&ofight. Are you strong enough to take it on?"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lJUGGERNAUT SET BONUS"));
        lore.add(CC.translate("&f • &6+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage"));
        lore.add(CC.translate("&f • &6-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage"));
        lore.add(CC.translate("&f • &6Malfunction Ability"));
        lore.add(CC.translate("&7(&oRequires all 4 juggernaut set items.&7)"));
        return lore;
    }

    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&6&lJuggernaut&d&l)" : "&f&lArmor Lootbox (&6&lJuggernaut&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &6juggernaut &7set collection",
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

    @Override
    public Material getDisplayMaterial() {
        return Material.CHAINMAIL_CHESTPLATE;
    }

    @Override
    public String getDisplayName() {
        return "&6&lJuggernaut";
    }


    /*
    @Override
    public String getWeaponName() {
        return "&8✧ &6&lJuggernaut Bayonet &8✧";
    }


     */
    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oNobody can stop the juggernaut."));
        lore.add(CC.translate("&7&oIt's heavily armored and prepared to"));
        lore.add(CC.translate("&7&ofight. Are you strong enough to take it on?"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&6&lJUGGERNAUT WEAPON BONUS"));
        lore.add(CC.translate("&f • &6+10% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 juggernaut set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD, Material.DIAMOND_AXE };
    }

     */

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "JuggernautWeapon");
        }

    }


    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(235, 129, 0);
    }
}
