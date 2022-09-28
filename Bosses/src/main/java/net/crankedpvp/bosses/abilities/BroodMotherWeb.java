package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BroodMotherWeb extends BossAbility {

    @Override
    public String getName() {
        return "Brood Mother Web";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity bossEntity, Player player) {

        bossEntity.getNearbyEntities(6D, 6D, 6D).stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(loopPlayer -> {
                    List<Location> locations = new ArrayList<>();
                    for(Location location : Arrays.asList(player.getLocation(), player.getEyeLocation())) if(trySetupWebBlock(location)) locations.add(location);
                    BossPlugin.getInstance().getServer().getScheduler().runTaskLater(BossPlugin.getInstance(), () -> {
                        for(Location location : locations) tryRemoveWebBlock(location);
                    }, 3 * 20L);
                });
    }

    private void tryRemoveWebBlock(Location location) {
        if(location.getBlock().getType() == Material.WEB)
            location.getBlock().setType(Material.AIR);
    }

    private boolean trySetupWebBlock(Location location) {
        if(location.getBlock().getType() == Material.AIR) {
            location.getBlock().setType(Material.WEB);
            return true;
        }
        return false;
    }

    @Override
    public int getCooldownLength() {
        return 10;
    }

    @Override
    public double procChance() {
        return 5;
    }
}
