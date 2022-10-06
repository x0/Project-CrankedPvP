package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class BroodMotherMinion extends BossAbility implements Listener {

    private List<LivingEntity> minions = new ArrayList<>();

    @Override
    public String getName() {
        return "Brood Mother Minion";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {
        for(int i = 0; i < 3; i++) {
            Location location = bossEntity.getLocation();
            LivingEntity minion = (LivingEntity) bossEntity.getWorld().spawnEntity(location, EntityType.CAVE_SPIDER);
            minion.setRemoveWhenFarAway(true);
            minion.setMaxHealth(100);
            minion.setHealth(100);
            minion.setCanPickupItems(false);
            minion.setCustomNameVisible(true);
            minion.setCustomName(CC.translate("&d&lBrood Minion"));
            minion.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 4));
            minions.add(minion);
        }
    }

    @Override
    public int getCooldownLength() {
        return 15;
    }

    @Override
    public double procChance() {
        return 10;
    }

    @EventHandler
    public void onMinionDeath(EntityDeathEvent event) {
        if(minions.contains(event.getEntity())) event.getDrops().clear();
    }
}
