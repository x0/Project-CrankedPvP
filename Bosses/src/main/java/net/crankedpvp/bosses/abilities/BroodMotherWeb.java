package net.crankedpvp.bosses.abilities;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossAbility;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class BroodMotherWeb extends BossAbility {
    @Override
    public String getName() {
        return "Brood Mother Web";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity BossEntity, Player player) {
        List<Location> locations = Arrays.asList(player.getLocation(), player.getEyeLocation());
        for(Location location : locations) if(trySetupWebBlock(location)) tryRemoveWebBlock(location);
    }

    private void tryRemoveWebBlock(Location location) {
        BossPlugin.getInstance().getServer().getScheduler().runTaskLater(BossPlugin.getInstance(), () -> {
            if(location.getBlock().getType() == Material.WEB) location.getBlock().setType(Material.AIR);
        }, 3 * 20L);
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
        return 15;
    }

    @Override
    public double procChance() {
        return 2;
    }
}
