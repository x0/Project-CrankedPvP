package net.crankedpvp.grindingsword.enchants;

import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.struct.Enchant;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class KeyGrind extends Enchant {
    public KeyGrind() {
        super("key_grind", 10, Material.TRIPWIRE_HOOK, "&d&lKey Grind", new String[]{"&7Gain keys from killing hostile", "&7mobs with this grinding sword"}, 13,
                new int[]{50, 100, 150, 200, 250, 300, 400, 500, 750, 1000});
    }

    @Override
    public void runStackedMobDeathEvent(StackedMobDeathEvent event, int level) {
        Player player = (Player) event.getDamager();

        if(Math.random() > ((double) (level / 100))) return;
        if(level < 8) CacheStorage.getCacheStorage().getPlayerCache(player).addKey(CrateKeyType.COMMON_KEY);

        if(level < 4) return;
        if(Math.random() > ((double) (level / 500))) return;
        CacheStorage.getCacheStorage().getPlayerCache(player).addKey(CrateKeyType.RARE_KEY);


        if(Math.random() > ((double) (level / 1500))) return;
        if(level < 8) return;
        CacheStorage.getCacheStorage().getPlayerCache(player).addKey(CrateKeyType.LEGENDARY_KEY);
    }

}
