package net.crankedpvp.grindingsword.enchants;

import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.struct.Enchant;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class ShardGrind extends Enchant {
    public ShardGrind() {
        super("shard_grind", 10, Material.PRISMARINE_SHARD, "&b&lShard Grind", new String[]{"&7Gain shards from killing hostile", "&7mobs with this grinding sword"}, 15,
                new int[]{50, 100, 150, 200, 250, 300, 400, 500, 750, 1000});
    }

    @Override
    public void runStackedMobDeathEvent(StackedMobDeathEvent event, int level) {
        Player player = (Player) event.getDamager();
        CacheStorage.getCacheStorage().getPlayerCache(player).addShards(level);
    }

}
