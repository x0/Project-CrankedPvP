package net.crankedpvp.grindingsword.enchants;

import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.struct.Enchant;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class KeyGrind extends Enchant {
    public KeyGrind() {
        super("key_grind", 15, Material.TRIPWIRE_HOOK, "&d&lKey Grind", new String[]{"&7Gain keys from killing hostile", "&7mobs with this grinding sword"}, 13,
                new int[]{50, 100, 150, 200, 250, 300, 400, 500, 750, 1000, 1250, 1500, 1750, 2000, 2500});
    }

    @Override
    public void runStackedMobDeathEvent(StackedMobDeathEvent event, int level) {
        Player player = (Player) event.getDamager();

        if((Math.random() * 1000) > (level * 16) * 3) return;
        if(level < 8) {
            CacheStorage.getCacheStorage().getPlayerCache(player).addKey(CrateKeyType.COMMON_KEY);
        }

        if(level < 3) return;
        if((Math.random() * 1000) > (level * 11) * 3) return;
        CacheStorage.getCacheStorage().getPlayerCache(player).addKey(CrateKeyType.RARE_KEY);


        if(level < 8) return;
        if((Math.random() * 1000) > (level * 6) * 3) return;
        CacheStorage.getCacheStorage().getPlayerCache(player).addKey(CrateKeyType.LEGENDARY_KEY);
    }

    // * 3 FOR BETA

}
