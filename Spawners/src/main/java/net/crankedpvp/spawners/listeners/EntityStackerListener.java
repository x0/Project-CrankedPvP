package net.crankedpvp.spawners.listeners;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.pets.ExperiencePet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.shards.ShardsAPI;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import net.crankedpvp.spawners.language.Language;
import net.crankedpvp.spawners.utils.MobStackerUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Creature;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

import java.text.DecimalFormat;
import java.util.*;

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
                    Bukkit.getPlayer(uuid).sendMessage("");
                    Bukkit.getPlayer(uuid).sendMessage(CC.translate("&6&lGrinding Stats &7(This will happen every 5s)"));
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
                        player.sendMessage(CC.translate(" &8➥ &7You have received &f" + amount + "x " + crateKeyType.getName() + " &7key(s) while grinding for 5s."));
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
                    player.sendMessage(CC.translate(" &8➥ &7You have received &d" + amount + " &7EXP while grinding for 5s."));
                    Bukkit.getPlayer(uuid).sendMessage("");
                }
            }
            playerExpMap.clear();


        }, 60L, 5 * 20L);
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
            boolean inGoblinSet = false;
            if (CrankedArmorAPI.getCurrentArmorSet(p) != null && CrankedArmorAPI.getCurrentArmorSet(p) == goblinSet) {
                inGoblinSet = true;
            }

            int amountMobsToKill = 1;
            int keyGrindLevel = 1;

            if (inGoblinSet) {
                if (Math.random() <= 0.095)
                    amountMobsToKill++;
            }


            if (!ItemUtils.isAirOrNull(p.getItemInHand())) {
                EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(p.getItemInHand());
                 keyGrindLevel = enchantedItemBuilder.hasEnchantment("keygrind") ? (1 + (enchantedItemBuilder.getEnchantmentLevel("keygrind"))) : 1;
            }



            for (int i = 0; i < amountMobsToKill; i++) {

                if (CrankedMasksAPI.hasMaskEquipped(p, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("tinker"))) {
                    exp *= 1.5;
                }

                if (Objects.equals(CrankedArmorAPI.getCurrentArmorSet(p), goblinSet)) {
                    exp *= 2;
                }

                if (((ExperiencePet) CrankedPets.getInstance().getPetRegister().getPetFromID("experience")).getPlayersUsingExpPet().contains(p.getUniqueId())) {
                    exp *= ((ExperiencePet) CrankedPets.getInstance().getPetRegister().getPetFromID("experience")).getExpMultiplier();
                }
                addMoney(p, event.getMoney(entity.getType()));
                attemptGiveKey(p, keyGrindLevel);
                attemptGiveShard(p, keyGrindLevel);
                addExp(p, exp);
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


    private void attemptGiveShard(Player p, int keyGrindLevel) {


        if (Math.random() < 0.02*Math.max(1, keyGrindLevel/2)) {
            int amount = new Random().nextInt((3 - 1) + 1) + 1;
            ShardsAPI.addShards(p, amount);
            p.sendMessage(CC.translate("&b&lShards &8➥ &7You have received &b" + amount + " &7shard(s) while grinding"));
        }
    }


    private void attemptGiveKey(Player player, int keyGrindLevel) {

        double LEGKEY_CHANCE = 0.0055;
        if (Math.random() < LEGKEY_CHANCE * Math.max(1, keyGrindLevel/2)) {
            addKey(player, CrateKeyType.LEGENDARY_KEY);
            return;
        }

        double RAREKEY_CHANCE = 0.01;
        if (Math.random() < RAREKEY_CHANCE * Math.max(1, keyGrindLevel/2)) {
            addKey(player, CrateKeyType.RARE_KEY);
            return;
        }
        double COMMON_CHANCE = 0.03;
        if (Math.random() < COMMON_CHANCE * Math.max(1, keyGrindLevel/2)) {
            addKey(player, CrateKeyType.COMMON_KEY);
        }
    }

    private void addKey(Player player, CrateKeyType keyType) {
        UUID uuid = player.getUniqueId();
        if (this.playerKeyMap.containsKey(uuid)) {
            if (this.playerKeyMap.get(uuid).containsKey(keyType)) {
                int amount = this.playerKeyMap.get(uuid).get(keyType);
                this.playerKeyMap.get(uuid).put(keyType, amount + 1);
            } else {
                this.playerKeyMap.get(uuid).put(keyType, 1);
            }
        } else {
            Map<CrateKeyType, Integer> keyMap = new HashMap<>();
            keyMap.put(keyType, 1);
            this.playerKeyMap.put(uuid, keyMap);
        }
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
