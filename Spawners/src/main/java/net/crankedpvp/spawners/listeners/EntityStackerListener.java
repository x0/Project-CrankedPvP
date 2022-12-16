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
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.shards.ShardsAPI;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import net.crankedpvp.spawners.language.Language;
import net.crankedpvp.spawners.utils.MobStackerUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Creature;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class EntityStackerListener implements Listener {

    private final DecimalFormat decimalFormat = new DecimalFormat("#,###.#");


    private final MobStackerUtils mobStackerUtils;
    private final SpawnerPlugin plugin;

    private final Map<UUID, Long> blazeCooldown;
    private final Map<UUID, Double> playerMoneyMap;
    private final Map<UUID, Integer> playerExpMap;
    private final Map<UUID, Map<CrateKeyType, Integer>> playerKeyMap;

    public EntityStackerListener(SpawnerPlugin plugin) {
        this.plugin = plugin;
        this.mobStackerUtils = plugin.getMobStackerUtils();
        this.blazeCooldown = new HashMap<>();
        this.playerKeyMap = new HashMap<>();
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(plugin, this.blazeCooldown::clear, 10, 5 * 20 * 60);
        this.playerMoneyMap = new HashMap<>();
        this.playerExpMap = new HashMap<>();
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(plugin, () -> {
            for (Map.Entry<UUID, Double> entry : playerMoneyMap.entrySet()) {
                UUID uuid = entry.getKey();
                double amount = entry.getValue();
                if (Bukkit.getPlayer(uuid) != null) {
                    EconomyUtils.depositBalance(Bukkit.getPlayer(uuid), amount);
                    Bukkit.getPlayer(uuid).sendMessage(CC.translate(Language.GRINDING_MONEY_GIVE.getMessage().replace("%amount%", decimalFormat.format(amount))));
                }
            }
            playerMoneyMap.clear();

            for (Map.Entry<UUID, Map<CrateKeyType, Integer>> entry : playerKeyMap.entrySet()) {
                UUID uuid = entry.getKey();
                for (CrateKeyType crateKeyType : entry.getValue().keySet()) {
                    int amount = entry.getValue().get(crateKeyType);

                    Player player = Bukkit.getPlayer(uuid);
                    if (player != null) {
                        CrankedCrateKeysAPI.givePlayerKeys(player, crateKeyType, amount);
                        player.sendMessage(CC.translate("&6&lGrinding &8➥ &7You have received &f" + amount + "x " + crateKeyType.getName() + " &7key(s) while grinding."));
                    }
                }
            }
            playerKeyMap.clear();

            for (Map.Entry<UUID, Integer> entry : playerExpMap.entrySet()) {
                UUID uuid = entry.getKey();
                int amount = entry.getValue();
                Player player = Bukkit.getPlayer(uuid);
                if (Bukkit.getPlayer(uuid) != null) {
                    XPUtils.addExperience(player, amount);
                    player.sendMessage(CC.translate("&6&lGrinding &8➥ &7You have received &d" + amount + " &7EXP while grinding."));
                }
            }
            playerExpMap.clear();


        }, 60L, 15 * 20L);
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

            int exp = (int) event.getExp(entity.getType());
            Player p = (Player) event.getDamager();

            ArmorSet goblinSet = CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID("goblin");


            int amount = 1;
            if (CrankedArmorAPI.getCurrentArmorSet(p) != null && CrankedArmorAPI.getCurrentArmorSet(p) == goblinSet) {
                if (Math.random() <= 0.075)
                    amount++;
            }
            mobStackerUtils.setStackSize(entity, mobStackerUtils.getStackSize(entity) - amount);


            for (int i = 0; i < amount; i++) {

                addMoney(p, event.getMoney(entity.getType()));
                attemptGiveKey(p);
                attemptGiveShard(p);

                if (CrankedMasksAPI.hasMaskEquipped(p, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("tinker"))) {
                    exp *= 1.5;
                }

                if (Objects.equals(CrankedArmorAPI.getCurrentArmorSet(p), goblinSet)) {
                    exp *= 2;
                }

                if (((ExperiencePet) CrankedPets.getInstance().getPetRegister().getPetFromID("experience")).getPlayersUsingExpPet().contains(p.getUniqueId())) {
                    exp *= ((ExperiencePet) CrankedPets.getInstance().getPetRegister().getPetFromID("experience")).getExpMultiplier();
                }
                addExp(p, exp);
            }
            plugin.addPlayerToAfkGrinding(p);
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

    private final double shardPercentChance = 0.2;

    private void attemptGiveShard(Player p) {
        if (Math.random() * 100 > this.shardPercentChance) return;

        int amount = new Random().nextInt(3);
        ShardsAPI.addShards(p, amount);
        p.sendMessage(CC.translate("&b&lShards &8➥ &7You have received &b" + amount + " &7shard(s) while grinding"));
    }


    private void attemptGiveKey(Player player) {
        if (player.getItemInHand() == null || player.getItemInHand().getType() == Material.AIR) return;
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(player.getItemInHand());
        double level = enchantedItemBuilder.hasEnchantment("keygrind") ? (1 + (enchantedItemBuilder.getEnchantmentLevel("keygrind"))) : 1;
        if (Objects.equals(CrankedArmorAPI.getCurrentArmorSet(player), CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID("goblin")))
            level = level + 5;

        ArmorSet armorSet = CrankedArmorAPI.getArmorSetFromWeaponInHand(player);
        if (armorSet != null && Objects.equals(armorSet, CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID("goblin")))
            level = level + 5;

        double chance = (Math.random() * 100);
        if (chance > 99.6) {
            addKey(player, CrateKeyType.RARE_KEY);
            return;
            /*
            CrankedCrateKeysAPI.givePlayerKeys(player, CrateKeyType.RARE_KEY, 1);
            player.playSound(player.getLocation(), Sound.ITEM_PICKUP, 1.0F, 1.0F);
             */
        }
        if (chance > 98.5) {
            addKey(player, CrateKeyType.COMMON_KEY);
            return;
            /*
            CrankedCrateKeysAPI.givePlayerKeys(player, CrateKeyType.COMMON_KEY, 1);
            player.playSound(player.getLocation(), Sound.ITEM_PICKUP, 1.0F, 1.0F);

             */
        }

        if (level <= 1) return;
        if (level < ThreadLocalRandom.current().nextInt(10000)) {
            addKey(player, CrateKeyType.LEGENDARY_KEY);
            /*
            CrankedCrateKeysAPI.givePlayerKeys(player, CrateKeyType.LEGENDARY_KEY, 1);
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 1.0F, 1.0F);
            player.sendMessage(CC.translate("&6&lGrinding &8➥ &7You have received a &6Legendary &7key while grinding"));
             */
        }
    }

    private void addKey(Player player, CrateKeyType keyType) {
        UUID uuid = player.getUniqueId();
        if (this.playerKeyMap.containsKey(uuid)) {
            if (this.playerKeyMap.get(uuid).containsKey(keyType)) {
                int amount = this.playerKeyMap.get(uuid).get(keyType);
                this.playerKeyMap.get(uuid).put(keyType, amount);
            }
            this.playerKeyMap.get(uuid).put(keyType, 1);
        }
        Map<CrateKeyType, Integer> keyMap = new HashMap<>();
        keyMap.put(keyType, 1);
        this.playerKeyMap.put(uuid, keyMap);
    }

    public void addExp(Player player, int exp) {
        UUID uuid = player.getUniqueId();
        if (this.playerExpMap.containsKey(uuid)) {
            int current = this.playerExpMap.get(uuid);
            this.playerExpMap.put(uuid, current + exp);
        } else {
            this.playerExpMap.put(uuid, exp);
        }
    }

    public void addMoney(Player player, double money) {
        UUID uuid = player.getUniqueId();
        if (this.playerMoneyMap.containsKey(uuid)) {
            double current = this.playerMoneyMap.get(uuid);
            this.playerMoneyMap.put(uuid, current + money);
        } else {
            this.playerMoneyMap.put(uuid, money);
        }
    }


}
