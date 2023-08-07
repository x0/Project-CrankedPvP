package net.crankedpvp.grindingsword.enchants;

import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.struct.Enchant;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class ShardGrind extends Enchant {
    public ShardGrind() {
        super("shard_grind", 10, Material.PRISMARINE_SHARD, "&b&lShard Grind", new String[]{"&7Gain shards from killing hostile", "&7mobs with this grinding sword"}, 15,
                new int[]{0, 75, 125, 165, 200, 250, 325, 425, 550, 750});
    }

    @Override
    public void runStackedMobDeathEvent(StackedMobDeathEvent event, int level) {
        Player player = (Player) event.getDamager();

        if((Math.random() * 1000) > (2 * ((level+1) * 30))) return;
        CacheStorage.getCacheStorage().getPlayerCache(player).addShards(1);
    }

    // * 2 FOR BETA

}
