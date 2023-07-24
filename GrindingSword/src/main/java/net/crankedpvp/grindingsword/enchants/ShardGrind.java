package net.crankedpvp.grindingsword.enchants;

import net.crankedpvp.grindingsword.struct.Enchant;
import org.bukkit.Material;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ShardGrind extends Enchant {
    public ShardGrind() {
        super("shard_grind", 10, Material.PRISMARINE_SHARD, "&b&lShard Grind", new String[]{"&7Gain shards from killing hostile", "&7mobs with this grinding sword"}, 5,
                new int[]{50, 100, 150, 200, 250, 300, 400, 500, 750, 1000});
    }

    @Override
    protected void runEntityDamageEvent(EntityDamageByEntityEvent event) {

    }
}
