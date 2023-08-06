package net.crankedpvp.crankedarmor.armorsets.cranked;

import io.netty.util.internal.ThreadLocalRandom;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.old.DracoAbilityCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.interfaces.Weighable;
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

import java.util.ArrayList;
import java.util.List;

public class DracoArmorSet extends ArmorSet implements Weapon, Sword, Heroic, Weighable {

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
                .setName(CC.translate("&c&lDraco Horns"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&c&lDraco Chest of Fire"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&c&lDraco Pants of Hell"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&c&lDraco Flamey Boots"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    //TODO effect

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&c&lDraco Effects"));
        message.add(CC.translate("&c • &fDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies"));
        message.add(CC.translate("&c • &fEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you."));
        message.add(CC.translate("&c • &f+25% Critical Damage Modifier"));
        message.add(CC.translate("&c • &fDraco's Web Stickler"));
        message.add(CC.translate("&c • &fBlock phoenix ability"));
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
        lore.add(CC.translate("&c&lDraco Effects"));
        lore.add(CC.translate("&c • &fDeal +" + (int) this.damagePercentIncreaseToPlayers + "% damage to enemies"));
        lore.add(CC.translate("&c • &fEnemies deal " + (int) this.damagePercentDecreaseFromPlayers + "% less damage to you."));
        lore.add(CC.translate("&c • &f+25% Critical Damage Modifier"));
        lore.add(CC.translate("&c • &fDraco's Web Stickler"));
        lore.add(CC.translate("&c • &fBlock phoenix ability"));
        //lore.add(CC.translate("&7(&oRequires all 4 draco set items.&7)"));
        return lore;
    }

    public void procDracoAbility(Player performer, Player target) {
        if (CooldownUtils.isCooldownActive(performer,"dracoAbility")) {
            return;
        }

        CooldownUtils.registerCooldown(performer, new DracoAbilityCooldown("dracoAbility", abilityCooldown));
        Location location = target.getLocation();
        //target.setVelocity(new Vector(0, 0.8, 0));

        //Block topBlock = location.clone().add(0, 2, 0).getBlock();
        Block underBlock = location.clone().getBlock();

        //Material topBlockType = topBlock.getType();
        Material underBlockType = underBlock.getType();

        boolean setAtLeastOne = false;

/*        if (topBlockType == Material.AIR) {
            topBlock.setType(Material.WEB);
            setAtLeastOne = true;
        }*/

        if (underBlockType == Material.AIR) {
            underBlock.setType(Material.WEB);
            setAtLeastOne = true;
        }



        target.damage(ThreadLocalRandom.current().nextDouble(abilityDamageMinHP, abilityDamageMaxHP), performer);
        PotionEffectUtils.addPotionEffect(target, PotionEffectType.BLINDNESS,5, "DracoAbility", (int) abilityDuration);

        if (setAtLeastOne) {
            Bukkit.getScheduler().runTaskLater(CrankedArmor.getInstance(), () -> {
/*                if (topBlock.getType() == Material.WEB) {
                    topBlock.setType(Material.AIR);
                }*/

                if (underBlock.getType() == Material.WEB) {
                    underBlock.setType(Material.AIR);
                }


            }, abilityDuration * 20);

        }
    }


    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            if (PVPUtils.isCritical(attacker)) {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers * 1.25, event, "DracoSetCritical");
            } else {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "DracoSet");
            }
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
    public String getWeaponName() {
        return "&8✧ &c&lDraco Cutlass &8✧";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oMost of the time, you have to make"));
        lore.add(CC.translate("&7&oa choice. At a certain point of the man"));
        lore.add(CC.translate("&7&oyou want to be and that's so hard."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&c&lDraco Effects"));
        lore.add(CC.translate("&c • &fDeal +15% damage to enemies"));
        //lore.add(CC.translate("&7(&oRequires all 4 draco set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD, Material.DIAMOND_AXE};
    }

     */

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(15, event, "DracoWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(255, 64, 64);
    }

    @Override
    public String getSwordName() {
        return "&c&lDraco Cutlass";
    }

    @Override
    public int getWeight() {
        return 9;
    }
}
