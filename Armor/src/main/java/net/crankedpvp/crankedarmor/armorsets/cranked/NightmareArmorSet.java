package net.crankedpvp.crankedarmor.armorsets.cranked;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.managers.HeadlessAbilityManager;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class NightmareArmorSet extends ArmorSet implements Weapon, Sword, Heroic, Weighable {

    private final double damagePercentIncreaseToPlayers = 15;

    private final double damagePercentDecreaseFromPlayers = 15;

    @ConfigValue
    private double headlessAbilityChance = 0.5;

    private final HeadlessAbilityManager headlessAbilityManager = CrankedArmor.getInstance().getHeadlessAbilityManager();



    @Override
    public String getName() {
        return "NIGHTMARE";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8&lNightmare Sleepy Eyes"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8&lNightmare Chest"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8&lNightmare Shorts Eyes"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8&lNightmare Feet Eyes"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&8&lNightmare Effects"));
        message.add(CC.translate("&8 • &fDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies."));
        message.add(CC.translate("&8 • &fEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you"));
        message.add(CC.translate("&8 • &fHeadless Ability."));
        message.add(CC.translate("&8 • &fImmune to ignited holograph damage"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oTeamwork makes the dream work,"));
        lore.add(CC.translate("&7&obut a vision becomes a nightmare when"));
        lore.add(CC.translate("&7&othe leader has a big dream and a bad team."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&8&lNightmare Effects"));
        lore.add(CC.translate("&8 • &fDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies."));
        lore.add(CC.translate("&8 • &fEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you"));
        lore.add(CC.translate("&8 • &fHeadless Ability."));
        lore.add(CC.translate("&8 • &fImmune to ignited holograph damage"));
        //lore.add(CC.translate("&7(&oRequires all 4 nightmare set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "NightmareSet");
            if (ThreadLocalRandom.current().nextInt(101) < headlessAbilityChance) {
                if (!PVPUtils.canPVP(attacker, (LivingEntity) attacked)) return;
                Player victim = (Player) attacked;
                if(CrankedMasksAPI.hasMaskEquipped(victim, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("dream"))) return;
                //if(Objects.equals(CrankedArmorAPI.getCurrentArmorSet(victim), CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID("lucifer"))) return;
                if(this.headlessAbilityManager == null) {
                    System.out.println("ability manager is null");
                    return;
                }
                this.headlessAbilityManager.activateAbility(attacker, (Player) attacked);
            }
        }
    }


    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "NightmareSet");
        }
    }


    @Override
    public Material getDisplayMaterial() {
        return Material.COAL;
    }

    @Override
    public String getDisplayName() {
        return "&8&lNightmare";
    }

    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&8&lNightmare&d&l)" : "&f&lArmor Lootbox (&8&lNightmare&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &8nightmare &7set collection",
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
        return "&8&lNightmare Blade";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oTeamwork makes the dream work,"));
        lore.add(CC.translate("&7&obut a vision becomes a nightmare when"));
        lore.add(CC.translate("&7the leader has a big dream and a bad team."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&8&lNightmare Effects"));
        lore.add(CC.translate("&8 • &fDeal +10% damage to enemies"));
        //lore.add(CC.translate("&7(&oRequires all 4 nightmare set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD };
    }

     */

    @Override
    public String getSwordName() {
        return "&8&lNightmare's Blade";
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, "NightmareWeapon");
        }

    }


    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(43, 43, 43);
    }

    @Override
    public int getWeight() {
        return 5;
    }
}
