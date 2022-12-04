package net.crankedpvp.crankedarmor.armorsets;

import io.netty.util.internal.ThreadLocalRandom;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.DracoAbilityCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.List;

public class DracoArmorSet extends ArmorSet implements Weapon {

    private final double damagePercentIncreaseToPlayers = 25;
    private final double damagePercentDecreaseFromPlayers = 20;

    @ConfigValue
    private double abilityDamageMinHP = 4;

    @ConfigValue
    private double abilityDamageMaxHP = 10;

    @ConfigValue
    private long abilityDuration = 5;

    @ConfigValue
    private double abilityChance = 2.5;

    @ConfigValue
    private int abilityCooldown = 60;

    @Override
    public String getName() {
        return "DRACO";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &c&lDraco Horns &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &c&lDraco Chest of Fire &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &c&lDraco Pants of Hell &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &c&lDraco Flamey Boots &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    //TODO effect

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&c&lDRACO SET BONUS"));
        message.add(CC.translate("&8 ● &c+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        message.add(CC.translate("&8 ● &c-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        message.add(CC.translate("&8 ● &cDraco's Web Stickler"));
        message.add(CC.translate("&8 ● &cBlock phoenix ability"));
        message.add(CC.translate("&8 ● &cBypass enemy cactus enchant"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oMost of the time, you have to make"));
        lore.add(CC.translate("&7&oa choice. At a certain point of the man"));
        lore.add(CC.translate("&7&oyou want to be and that's so hard."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lDRACO SET BONUS"));
        lore.add(CC.translate("&8 ● &c+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        lore.add(CC.translate("&8 ● &c-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        lore.add(CC.translate("&8 ● &cDraco's Web Stickler"));
        lore.add(CC.translate("&8 ● &cBlock phoenix ability"));
        lore.add(CC.translate("&8 ● &cBypass enemy cactus enchant"));
        lore.add(CC.translate("&7(&oRequires all 4 draco set items.&7)"));
        return lore;
    }

    public void procDracoAbility(Player performer, Player target) {
        if (CooldownUtils.isCooldownActive(performer,"dracoAbility")) {
            return;
        }

        CooldownUtils.registerCooldown(performer, new DracoAbilityCooldown("dracoAbility", abilityCooldown));
        Location location = target.getLocation();
        target.setVelocity(new Vector(0, 0.8, 0));

        Block topBlock = location.clone().add(0, 2, 0).getBlock();
        //Block underBlock = location.clone().add(0, 1, 0).getBlock();

        Material topBlockType = topBlock.getType();
        //Material underBlockType = underBlock.getType();

        boolean setAtLeastOne = false;

        if (topBlockType == Material.AIR) {
            topBlock.setType(Material.WEB);
            setAtLeastOne = true;
        }
        /*
        if (underBlockType == Material.AIR) {
            underBlock.setType(Material.WEB);
            setAtLeastOne = true;
        }

         */

        target.damage(ThreadLocalRandom.current().nextDouble(abilityDamageMinHP, abilityDamageMaxHP), performer);
        PotionEffectUtils.addPotionEffect(target, PotionEffectType.BLINDNESS,5, "DracoAbility", (int) abilityDuration);

        if (setAtLeastOne) {
            Bukkit.getScheduler().runTaskLater(CrankedArmor.getInstance(), () -> {
                if (topBlock.getType() == Material.WEB) {
                    topBlock.setType(Material.AIR);
                }
                /*
                if (underBlock.getType() == Material.WEB) {
                    underBlock.setType(Material.AIR);
                }

                 */
            }, abilityDuration * 20);

        }
    }


    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "DracoSet");
            if (ThreadLocalRandom.current().nextDouble(100) < abilityChance) {
                if (!PVPUtils.canPVP(attacker, (LivingEntity) attacked)) return;
                procDracoAbility(attacker, (Player) attacked);
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "DracoSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.REDSTONE;
    }

    @Override
    public String getDisplayName() {
        return "&c&lDraco";
    }

    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&c&lDraco&d&l)" : "&f&lArmor Lootbox (&c&lDraco&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &cdraco &7set collection",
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
    public String getWeaponName() {
        return "&c&lDraco Cutlass";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oMost of the time, you have to make"));
        lore.add(CC.translate("&7&oa choice. At a certain point of the man"));
        lore.add(CC.translate("&7&oyou want to be and that's so hard."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lDRACO WEAPON BONUS"));
        lore.add(CC.translate("&8 ● &c+15% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 draco set items.&7)"));
        return lore;
    }

    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD, Material.DIAMOND_AXE};
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(15, event, "DracoWeapon");
        }

    }
}
