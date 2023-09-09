package net.crankedpvp.crankedarmor.armorsets.current;

import com.google.common.collect.Lists;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.old.ReaperAbilityCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class ReaperArmorSet extends ArmorSet implements Weapon, Sword, Heroic, Weighable {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 25;
    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 20;


    @ConfigValue
    private double hellTrapDamagePercentIncreaseToPlayers = 20;
    @ConfigValue
    private double hellTrapAbilityDurationInSeconds = 7;
    @ConfigValue
    private double hellTrapFreezeDurationInSeconds = 3;
    @ConfigValue
    private double hellTrapAbilityChance = 2.5;
    @ConfigValue
    private String hellTrapDamageMessage = "&4&l[HELL TRAP] +25% DAMAGE";

    @ConfigValue
    private final int hellTrapCooldown = 60;
    private final List<HellTrapAbility> trapList = Lists.newArrayList();


    @Override
    public String getName() {
        return "REAPER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&4&lReaper Red Eyes"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&4&lReaper Vest"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&4&lReaper Pants of Cuts"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&4&lReaper Dark Timbs"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DEPTH_STRIDER, 3)

                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&4&lReaper Effects"));
        message.add(CC.translate("&4 • &fDeal +35% damage to enemies"));
        message.add(CC.translate("&4 • &fEnemies deal 35% less damage to you"));
        message.add(CC.translate("&4 • &fReaper Hell Trap Ability."));
        message.add(CC.translate("&4 • &fChance to bypass armored"));
        message.add(CC.translate("&4 • &fExtra hearts from iron golem pet"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oWe don't beat the reaper by"));
        lore.add(CC.translate("&7&oliving longer, we beat the reaper"));
        lore.add(CC.translate("&7&oby living well and living fully."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lReaper Effects"));
        lore.add(CC.translate("&4 • &fDeal +35% damage to enemies"));
        lore.add(CC.translate("&4 • &fEnemies deal 35% less damage to you"));
        lore.add(CC.translate("&4 • &fReaper Hell Trap Ability."));
        lore.add(CC.translate("&4 • &fChance to bypass armored"));
        lore.add(CC.translate("&4 • &fExtra hearts from iron golem pet"));
        //lore.add(CC.translate("&7(&oRequires all 4 reaper set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "ReaperSet");

            Player victim = (Player) attacked;
            for(HellTrapAbility hellTrapAbility : this.trapList) {
                if(!checkDistance(victim, hellTrapAbility)) continue;
                super.getDamageHandler().increaseDamage(this.hellTrapDamagePercentIncreaseToPlayers, event, "Reaper Helltrap Damage");
                attacker.sendMessage(CC.translate(this.hellTrapDamageMessage));
            }
            if(event.isCancelled() || event.getFinalDamage() <= 0) return;
            if (ThreadLocalRandom.current().nextInt(101) < hellTrapAbilityChance) {
                if (!PVPUtils.canPVP(attacker, (LivingEntity) attacked)) return;

                if (CooldownUtils.isCooldownActive(attacker, "reaperAbility")) {
                    return;
                }
                CooldownUtils.registerCooldown(attacker, new ReaperAbilityCooldown("reaperAbility", hellTrapCooldown));
                new HellTrapAbility(attacker);
            }
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "ReaperSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.BLAZE_POWDER;
    }

    @Override
    public String getDisplayName() {
        return "&4&lReaper";
    }

    @Override
    public String getSwordName() {
        return "&4&lReaper's Sickle";
    }

    @Override
    public int getWeight() {
        return 6;
    }

    private boolean checkDistance(Player player, HellTrapAbility hellTrapAbility) {
        return !(player.getLocation().distance(hellTrapAbility.location) > 7);
    }


    public class HellTrapAbility {

        private final Location location;
        private final List<Material> hellBlockTypes = Lists.newArrayList(Material.NETHERRACK, Material.NETHER_BRICK);
        private Player player;
        private int minX;
        private int minY;
        private int minZ;

        private int maxX;
        private int maxY;
        private int maxZ;

        public HellTrapAbility(Player player) {
            this.player = player;
            this.location = player.getLocation();
            this.setBlocks();
            trapList.add(this);
        }

        public boolean isInTrap(Player player) {
            Location loc = player.getLocation();
            int x = loc.getBlockX();
            int z = loc.getBlockZ();
            return (x <= maxX && x >= minX) && (z <= maxZ && z >= minZ);
        }

        public void setBlocks() {
            Location loc = player.getLocation();
            minX = loc.getBlockX() - 5;
            minY = loc.getBlockY() - 2;
            minZ = loc.getBlockZ() - 5;
            maxX = loc.getBlockX() + 5;
            maxY = loc.getBlockY() + 1;
            maxZ = loc.getBlockZ() + 5;

            List<Player> playerList = PVPUtils.getNearbyPlayers(player, 12);
            List<Block> blockList = Lists.newArrayList();

            for (int x = minX; x <= maxX; x++) {
                for (int y = minY; y < maxY; y++) {
                    for (int z = minZ; z <= maxZ; z++) {
                        Block block = loc.getWorld().getBlockAt(x, y, z);
                        if (!block.getType().isSolid() || block.getType() == Material.AIR || block.getLocation().clone().add(0, 1, 0).getBlock().getType() != Material.AIR) {
                            continue;
                        }
                        blockList.add(block);
                    }
                }
            }

            for (Player player : playerList) {
                if (isInTrap(player) && player != this.player) {
                    player.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, (int) (hellTrapAbilityDurationInSeconds * 20), 2, true));
                    player.setWalkSpeed(0.0F);
                }
                blockList.forEach(block -> {
                    Material randMat = getRandomType();
                    player.sendBlockChange(block.getLocation(), randMat, (byte) 0);
                    if (randMat == Material.NETHERRACK) {
                        player.sendBlockChange(block.getRelative(BlockFace.UP).getLocation(), Material.FIRE, (byte) 0);
                    }
                });
                player.playSound(player.getLocation(), Sound.ENDERDRAGON_GROWL, 10, 10);
                player.sendMessage("");
                player.sendMessage(CC.translate(StringUtils.getCenteredMessage("&4&l** HELL TRAP ABILITY [&7" + this.player.getName() + "&4&l] **")));
                player.sendMessage(CC.translate("&7&o(Players in the hell trap will take +" + hellTrapDamagePercentIncreaseToPlayers + "% damage from enemies in reaper set.)"));
                player.sendMessage("");
            }

            Bukkit.getScheduler().runTaskLater(CrankedArmor.getInstance(), () -> playerList.forEach(eachPlayer -> eachPlayer.setWalkSpeed(0.2F)), (long) hellTrapFreezeDurationInSeconds * 20L);

            Bukkit.getScheduler().runTaskLater(CrankedArmor.getInstance(), ()-> {
                blockList.forEach(block -> {
                    block.getState().update();
                    block.getRelative(BlockFace.UP).getState().update();
                });
                playerList.clear();
                blockList.clear();
                delete();
            },(long) (hellTrapAbilityDurationInSeconds * 20));
        }

        public void delete() {
            player = null;
            trapList.remove(this);
        }

        public Material getRandomType() {
            return hellBlockTypes.get(new Random().nextInt(hellBlockTypes.size()));
        }


    }


    /*
    @Override
    public void givePlayerArmorSetLootbox(Player player, boolean enchanted, boolean random) {
        String name = enchanted ? "&d&lEnchanted Lootbox (&4&lReaper&d&l)" : "&f&lArmor Lootbox (&4&lReaper&f&l)";
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, name, "&7Right-Click this armor set lootbox",
                "&7to receive a random armor piece",
                "&7from the &4reaper &7set collection",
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
        return "&8✧ &4&lReaper's Sickle";
    }

     */

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oWe don't beat the reaper by"));
        lore.add(CC.translate("&7&oliving longer, we beat the reaper"));
        lore.add(CC.translate("&7&oby living well and living fully."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lReaper Effects"));
        lore.add(CC.translate("&4 • &fDeal +15% damage to enemies"));
        //lore.add(CC.translate("&7(&oRequires all 4 reaper set items.&7)"));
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
            super.getDamageHandler().increaseDamage(15, event, "ReaperWeapon");
        }

    }

    @Override
    public org.bukkit.Color getColor() {
        return org.bukkit.Color.fromRGB(199, 0, 0);
    }
}

