package net.crankedpvp.spawners.listeners;

import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.pets.ExperiencePet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import net.crankedpvp.spawners.language.Language;
import net.crankedpvp.spawners.utils.ConfigManager;
import net.crankedpvp.spawners.utils.MobStackerUtils;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Creature;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class EntityStackerListener implements Listener {


    private final MobStackerUtils mobStackerUtils;
    private final SpawnerPlugin plugin;

    private final Map<UUID, Long> blazeCooldown;
    private final Map<UUID, Double> playerMoneyMap;

    public EntityStackerListener(SpawnerPlugin plugin) {
        this.plugin = plugin;
        this.mobStackerUtils = plugin.getMobStackerUtils();
        this.blazeCooldown = new HashMap<>();
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(plugin, this.blazeCooldown::clear, 10, 5 * 20 * 60);
        this.playerMoneyMap = new HashMap<>();
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(plugin, ()-> {
            for (Map.Entry<UUID, Double> entry : playerMoneyMap.entrySet()) {
                UUID uuid = entry.getKey();
                double amount = entry.getValue();
                if (Bukkit.getPlayer(uuid) != null) {
                    EconomyUtils.depositBalance(Bukkit.getPlayer(uuid), amount);
                    Bukkit.getPlayer(uuid).sendMessage(CC.translate(Language.GRINDING_MONEY_GIVE.getMessage().replace("%amount%", Double.toString(amount))));
                }
            }
            playerMoneyMap.clear();
        }, 60L, 15*20L);
    }



    @EventHandler
    public void onStackedEntityDeath(StackedMobDeathEvent e) throws Exception {
        Entity entity = e.getEntity();
        if (e.getDamager() instanceof Player) {


            if (!mobStackerUtils.isStackedMob(entity)) return;

            if (e.getEntity().getLastDamageCause() != null) {
                if (e.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FALL) return;
                if (e.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FIRE) return;
                if (e.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FIRE_TICK) return;
            }
            double exp = e.getExp(entity.getType());

            int amount = mobStackerUtils.getStackSize(entity) -1;
            mobStackerUtils.setStackSize(entity, amount);

            Player p = (Player) e.getDamager();

            addMoney(p, e.getMoney(entity.getType()));

            if (CrankedMasksAPI.hasMaskEquipped(p, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("tinker"))) {
                exp*=1.5;
            }

            if (((ExperiencePet)CrankedPets.getInstance().getPetRegister().getPetFromID("experience")).getPlayersUsingExpPet().contains(p.getUniqueId())) {
                exp*=((ExperiencePet)CrankedPets.getInstance().getPetRegister().getPetFromID("experience")).getExpMultiplier();
            }
            XPUtils.addExperience(p, (int) exp);
        }


    }


    @EventHandler
    public void onMobDeath(EntityDamageByEntityEvent e) {
        if (!(e.getEntity() instanceof Creature)) return;

        if (e.getEntity().getLastDamageCause() != null) {
            if (e.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FALL) return;
            if (e.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FIRE) return;
            if (e.getEntity().getLastDamageCause().getCause() == EntityDamageEvent.DamageCause.FIRE_TICK) return;
        }

        Creature entity = (Creature) e.getEntity();
        if (!mobStackerUtils.isStackedMob(entity)) {
            return;
        }

        if (this.blazeCooldown.containsKey(e.getEntity().getUniqueId())) {
            if (System.currentTimeMillis() < this.blazeCooldown.get(e.getEntity().getUniqueId()) + (long) 83) {
                e.setCancelled(true);
                return;
            }

        }
        this.blazeCooldown.put(e.getEntity().getUniqueId(), System.currentTimeMillis());


        StackedMobDeathEvent stackedMobDeathEvent = new StackedMobDeathEvent(entity, e.getDamager());
        try {
            Bukkit.getPluginManager().callEvent(stackedMobDeathEvent);
        } catch (Exception ignored) {

        }
        entity.setHealth(entity.getMaxHealth());
        e.setCancelled(true);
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
