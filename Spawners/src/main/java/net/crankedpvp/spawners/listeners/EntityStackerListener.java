package net.crankedpvp.spawners.listeners;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.pets.ExperiencePet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import net.crankedpvp.spawners.struct.grinding.GrindingCache;
import net.crankedpvp.spawners.struct.grinding.GrindingManager;
import net.crankedpvp.spawners.utils.ConfigManager;
import net.crankedpvp.spawners.utils.MobStackerUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Creature;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

import java.util.*;

public class EntityStackerListener implements Listener {
    private final MobStackerUtils mobStackerUtils;
    private final SpawnerPlugin plugin;
    private final Map<UUID, Long> blazeCooldown;
    private final GrindingManager grindingManager;

    public EntityStackerListener(SpawnerPlugin plugin) {
        this.plugin = plugin;
        this.mobStackerUtils = plugin.getMobStackerUtils();
        this.blazeCooldown = new HashMap<>();
        this.grindingManager = plugin.getGrindingManager();
        Bukkit.getScheduler().runTaskTimer(plugin, this.blazeCooldown::clear, 10, 5 * 20 * 60);
    }


    @EventHandler
    public void onStackedEntityDeath(StackedMobDeathEvent event) {
        Entity entity = event.getEntity();
        if (event.getDamager() instanceof Player) {


            if (!mobStackerUtils.isStackedMob(entity)) return;

            if (event.getEntity().getLastDamageCause() != null) {
                if (event.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FALL) return;
                if (event.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FIRE) return;
                if (event.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FIRE_TICK)
                    return;
            }

            if (plugin.getWaitingForAfkGrindingVerification().contains(event.getDamager().getUniqueId())) {
                event.setCancelled(true);
                event.getDamager().sendMessage(CC.translate("&c&l(!)&c You cannot interact with blazes until you have solved the captcha, if you think there is an issue, relog and it will resolve it."));
                return;
            }

            Player p = (Player) event.getDamager();
            /*
            ArmorSet fortuneSet = CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID("fortune");
            boolean inFortuneSet = CrankedArmorAPI.getCurrentArmorSet(p) != null && CrankedArmorAPI.getCurrentArmorSet(p) == fortuneSet;

             */
            int amountMobsToKill = 1;
            int keyGrindLevel = 1;
            int exp = (int) event.getExp(entity.getType());
            GrindingCache grindingCache = grindingManager.getGrindingCache(p);

            /*
            if (inFortuneSet && Math.random() < 0.2) {
                amountMobsToKill++;
            }


            if (!ItemUtils.isAirOrNull(p.getItemInHand())) {

                EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(p.getItemInHand());
                keyGrindLevel = enchantedItemBuilder.hasEnchantment("jewels") ? (1 + (enchantedItemBuilder.getEnchantmentLevel("jewels"))) : 1;

                if (enchantedItemBuilder.hasEnchantment("plunder")) {
                    keyGrindLevel++;
                    exp *= 1.25;
                }
                double chefChance = SpawnerPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.PRIMARY).getDouble("chefRewardChance") * 0.01;

                if (enchantedItemBuilder.hasEnchantment("chef") && Math.random() <  chefChance) {
                    try {
                        CrankedLootboxes.getInstance().getLootboxManager().giveLootbox(p, CrankedLootboxes.getInstance().getLootboxRegister().getLootbox("ValentineCube"), 1);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

            }


             */
            if (CrankedMasksAPI.hasMaskEquipped(p, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("tinker"))) {
                exp *= 1.5;
            }



/*
            if (inFortuneSet) {
                exp *= 2;
            }

 */

            if (((ExperiencePet) CrankedPets.getInstance().getPetRegister().getPetFromID("experience")).getPlayersUsingExpPet().contains(p.getUniqueId())) {
                exp *= ((ExperiencePet) CrankedPets.getInstance().getPetRegister().getPetFromID("experience")).getExpMultiplier();
            }

            grindingCache.addMobKilled(amountMobsToKill);
            for (int i = 0; i < amountMobsToKill; i++) {
                grindingCache.addMoney(event.getMoney(entity.getType()));
                grindingCache.addExp(exp);
                handleKeyGiving(p, keyGrindLevel);
                if (Math.random() < 0.02 * Math.max(1, keyGrindLevel / 2)) {
                    grindingCache.addShards(new Random().nextInt((3 - 1) + 1) + 1);
                }
            }

            plugin.addPlayerToAfkGrinding(p);
            mobStackerUtils.setStackSize(entity, mobStackerUtils.getStackSize(entity) - amountMobsToKill);
        }
    }


    @EventHandler
    public void onMobDeath(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Creature)) return;

        if (event.getEntity().getLastDamageCause() != null) {
            if (event.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FALL) return;
            if (event.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FIRE) return;
            if (event.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FIRE_TICK) return;
        }

        Creature entity = (Creature) event.getEntity();
        if (!mobStackerUtils.isStackedMob(entity)) {
            return;
        }

        if (this.blazeCooldown.containsKey(event.getEntity().getUniqueId())) {
            if (System.currentTimeMillis() < this.blazeCooldown.get(event.getEntity().getUniqueId()) + (long) 83) {
                event.setCancelled(true);
                return;
            }
        }
        this.blazeCooldown.put(event.getEntity().getUniqueId(), System.currentTimeMillis());

        StackedMobDeathEvent stackedMobDeathEvent = new StackedMobDeathEvent(entity, event.getDamager());
        try {
            Bukkit.getPluginManager().callEvent(stackedMobDeathEvent);
        } catch (Exception ignored) {
        }
        entity.setHealth(entity.getMaxHealth());
        event.setCancelled(true);
    }


    public void handleKeyGiving(Player player, int keyGrindLevel) {
        double MYTHIC_CHANCE = SpawnerPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.PRIMARY).getDouble("mythicKeyChance") *0.01;
        if (Math.random() < (MYTHIC_CHANCE * Math.max(1, keyGrindLevel / 2))) {
            CrankedCrateKeysAPI.givePlayerKeys(player, CrateKeyType.MYTHIC_KEY, 1);
            return;
        }
        double RAREKEY_CHANCE = SpawnerPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.PRIMARY).getDouble("rareKeyChance") *0.01;
        if (Math.random() < RAREKEY_CHANCE * Math.max(1, keyGrindLevel / 2)) {
            CrankedCrateKeysAPI.givePlayerKeys(player, CrateKeyType.RARE_KEY, 1);
            return;
        }
        double COMMON_CHANCE = SpawnerPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.PRIMARY).getDouble("commonKeyChance") *0.01;
        if (Math.random() < COMMON_CHANCE * Math.max(1, keyGrindLevel / 2)) {
            CrankedCrateKeysAPI.givePlayerKeys(player, CrateKeyType.COMMON_KEY, 1);
        }
    }


}
