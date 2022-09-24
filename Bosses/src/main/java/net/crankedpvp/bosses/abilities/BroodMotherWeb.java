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

    private List<Location> locations = new ArrayList<>();

    @Override
    public String getName() {
        return "Brood Mother Web";
    }

    @Override
    protected void abilityEffect(Boss boss, LivingEntity BossEntity, Player player) {
        List<Location> locations = Arrays.asList(player.getLocation(), player.getEyeLocation());
        for(Location location : locations) if(trySetupWebBlock(location)) locations.add(location);
        BossPlugin.getInstance().getServer().getScheduler().runTaskLater(BossPlugin.getInstance(), () -> {
            for(Location location : locations) tryRemoveWebBlock(location);
        }, 3 * 20L);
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
        return 15;
    }

    @Override
    public double procChance() {
        return 2;
    }
}
