package net.crankedpvp.crankedarmor.armorsets;

import com.google.common.collect.Lists;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.cooldowns.ReaperAbilityCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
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
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ReaperArmorSet extends ArmorSet implements Weapon {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 20;
    @ConfigValue
    private double damagePercentIncreaseBehindPlayers = 15;
    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 15;
    @ConfigValue
    private double hellTrapDamagePercentIncreaseToPlayers = 20;
    @ConfigValue
    private double hellTrapAbilityDurationInSeconds = 7;
    @ConfigValue
    private double hellTrapAbilityChance = 2.5;

    @ConfigValue
    private int hellTrapCooldown = 60;
    private List<HellTrapAbility> trapList = Lists.newArrayList();


    @Override
    public String getName() {
        return "REAPER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &4&lReaper Red Eyes &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &4&lReaper Vest &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &4&lReaper Pants of Cuts &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &4&lReaper Dark Timbs &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&4&lREAPER SET BONUS"));
        message.add(CC.translate("&8 ● &4+20% Outgoing Damage."));
        message.add(CC.translate("&8 ● &4-15% Incoming Damage."));
        message.add(CC.translate("&8 ● &4+10% Outgoing Damage Behind your enemy."));
        message.add(CC.translate("&8 ● &4Reaper Hell Trap Ability."));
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
        lore.add(CC.translate("&4&lREAPER SET BONUS"));
        lore.add(CC.translate("&8 ● &4+20% Outgoing Damage."));
        lore.add(CC.translate("&8 ● &4-15% Incoming Damage."));
        lore.add(CC.translate("&8 ● &4+10% Outgoing Damage Behind your enemy."));
        lore.add(CC.translate("&8 ● &4Reaper Hell Trap Ability."));
        lore.add(CC.translate("&7(&oRequires all 4 reaper set items.&7)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            if (isPlayerBehind(attacker, attacked)) {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseBehindPlayers, event, "ReaperSetBehind");
            } else {
                super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "ReaperSet");
            }
            if (Math.random() < hellTrapAbilityChance/100) {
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

    public boolean isPlayerBehind(Player player, Entity theEntity) {
        Location playerLoc = player.getLocation();
        Location targetLoc = theEntity.getLocation();
        double pvecy = -Math.sin(Math.toRadians(playerLoc.getPitch()));
        double pvecx = -Math.cos(Math.toRadians(playerLoc.getPitch())) * Math.sin(Math.toRadians(playerLoc.getYaw()));
        double pvecz = Math.cos(Math.toRadians(playerLoc.getPitch())) * Math.cos(Math.toRadians(playerLoc.getYaw()));
        double tvecy = -Math.sin(Math.toRadians(targetLoc.getPitch()));
        double tvecx = -Math.cos(Math.toRadians(targetLoc.getPitch())) * Math.sin(Math.toRadians(targetLoc.getYaw()));
        double tvecz = Math.cos(Math.toRadians(targetLoc.getPitch())) * Math.cos(Math.toRadians(targetLoc.getYaw()));
        double dot = tvecx * pvecx + tvecy * pvecy + tvecz * pvecz;
        return dot > 0.6;
    }


    public class HellTrapAbility {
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

            List<Player> playerList = PVPUtils.getNearbyPlayers(player, 30);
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


    @Override
    public String getWeaponName() {
        return "&4&lReaper's Sickle";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oWe don't beat the reaper by"));
        lore.add(CC.translate("&7&oliving longer, we beat the reaper"));
        lore.add(CC.translate("&7&oby living well and living fully."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&4&lREAPER WEAPON BONUS"));
        lore.add(CC.translate("&8 ● &4+15% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 reaper set items.&7)"));
        return lore;
    }

    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD, Material.DIAMOND_AXE };
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(15, event, "ReaperWeapon");
        }

    }
}

