package net.crankedpvp.grindingsword.enchants;

import net.crankedpvp.crankedutils.utils.LuckpermUtils;
import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.struct.Enchant;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class Inquisitive extends Enchant {
    public Inquisitive() {
        super("inquisitive", 25, Material.EXP_BOTTLE, "&6&lInquisitive", new String[]{"&7Gain more EXP from killing hostile", "&7mobs with this grinding sword"}, 11,
                new int[]{50, 100, 150, 200, 250, 300, 400, 500, 750, 1000, 1500, 2500, 3500, 5000, 7500, 10000, 12500, 15000, 17500, 20000, 22500, 25000, 28500, 31000, 34500});
    }

    @Override
    public void runStackedMobDeathEvent(StackedMobDeathEvent event, int level) {
        double expDropped = event.getExp(event.getEntity().getType());
        Player player = (Player) event.getDamager();
        double multiplier = LuckpermUtils.getRanks(player).contains("satan") ? 1.5 : 1.0;
        CacheStorage.getCacheStorage().getPlayerCache(player).addExp(multiplier * (int) (((expDropped * (1+(0.1 * level))) * (1 + Math.random()))) );
    }
}
