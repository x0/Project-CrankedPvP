package net.crankedpvp.spawners.listeners;


import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import net.coreprotect.CoreProtect;
import net.coreprotect.CoreProtectAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EntityUtils;
import net.crankedpvp.customexplosions.listeners.CreeperListener;
import net.crankedpvp.customexplosions.struct.CreeperTypes;
import net.crankedpvp.factionlogs.struct.impl.SpawnerBreak;
import net.crankedpvp.factionlogs.utils.FactionsLogsAPI;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.spawners.SpawnerData;
import net.crankedpvp.spawners.events.SpawnerBreakEvent;
import net.crankedpvp.spawners.items.ItemSpawner;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityExplodeEvent;

import java.util.List;

public class SpawnerBreakListener implements Listener {

    private final CoreProtectAPI coreProtectAPI;

    public SpawnerBreakListener() {
        this.coreProtectAPI = CoreProtect.getInstance().getAPI();

    }


    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        double chance = event.getEntity() instanceof TNTPrimed ? 0.20 : event.getEntity() instanceof Creeper ? 0.30 : 0;
        if (chance <= 0) {
            return;
        }
        if (!(event.getEntity() instanceof Creeper) && !(event.getEntity() instanceof TNTPrimed)) {
            return;
        }

        if(event.getEntity() instanceof Creeper) {
            Creeper c = (Creeper) event.getEntity();
            if(CreeperListener.creepers.containsKey(c.getUniqueId())) {
                CreeperTypes egg_type = CreeperListener.creepers.get(c.getUniqueId());
                if(egg_type == CreeperTypes.LUCKY) {
                    chance = 0.5;
                }
                if(egg_type == CreeperTypes.RAID) {
                    chance = 1;
                }

            }
        }

        List<Block> blocks = event.blockList();
        for (int i = blocks.size() - 1; i >= 0; i--) {
            Block block = blocks.get(i);
            if (block.getType() == Material.MOB_SPAWNER) {
                SpawnerData data = SpawnerPlugin.getInstance().getSpawnerManager().getSpawnerData(block.getLocation());
                if (data != null) {
                    EntityType type = data.getEntityType();
                    int amount = data.getSpawnerAmount();
                    World world = block.getWorld();
                    Location location = block.getLocation();
                    int spawnerAmount = 0;
                    for(int pos = 0; pos < amount; pos++) {
                        if(chance > Math.random()) {
                            spawnerAmount++;
                        }
                    }
                    if (spawnerAmount > 0) {
                        world.dropItem(location, ItemSpawner.getItem(type, spawnerAmount));
                    }
                    data.setSpawnerAmount(0);
                    SpawnerPlugin.getInstance().getSpawnerManager().removeFromCache(data);

                    SpawnerBreakEvent spawnerBreakEvent = new SpawnerBreakEvent(block.getLocation());
                    Bukkit.getPluginManager().callEvent(spawnerBreakEvent);


/*                    if (CollectorManager.DELEGATE.isCollectorContained(block.getLocation())) {
                        net.crankedpvp.collectors.collector.Collector collector = CollectorManager.DELEGATE.getCollector(block.getLocation());
                        collector.clearSpawners();
                        collector.scanSpawners(collector.getLocation());
                    }*/
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onMine(BlockBreakEvent event) {
        if (event.getBlock().getType() == Material.MOB_SPAWNER) {
            Block block = event.getBlock();
            SpawnerData data = SpawnerPlugin.getInstance().getSpawnerManager().getSpawnerData(block.getLocation());
            if (data != null) {
                this.coreProtectAPI.logRemoval(event.getPlayer().getName(), block.getLocation(), block.getType(), block.getData());

                EntityType type = data.getEntityType();
                int amount = data.getSpawnerAmount();
                data.setSpawnerAmount(0);
                block.getWorld().dropItem(block.getLocation(), ItemSpawner.getItem(type, amount));
                event.getPlayer().sendMessage(CC.translate("&c&l- &c&n" + amount + "&c " + EntityUtils.getEntityName(type) + " Spawner(s)"));
                SpawnerPlugin.getInstance().getSpawnerManager().removeFromCache(data);
                block.setType(Material.AIR);
                event.setCancelled(true);

                SpawnerBreakEvent spawnerBreakEvent = new SpawnerBreakEvent(block.getLocation());
                Bukkit.getPluginManager().callEvent(spawnerBreakEvent);

/*                if (CollectorManager.DELEGATE.isCollectorContained(event.getBlock().getLocation())) {
                    Collector collector = CollectorManager.DELEGATE.getCollector(event.getBlock().getLocation());
                    collector.clearSpawners();
                    collector.scanSpawners(collector.getLocation());
                }*/
                FPlayer fPlayer = FPlayers.getInstance().getByPlayer(event.getPlayer());
                if (!fPlayer.getFaction().isWilderness()) {
                    FactionsLogsAPI.log(fPlayer.getFaction().getId(), new SpawnerBreak(amount, event.getBlock().getLocation(), type, fPlayer.getPlayer().getUniqueId()));
                }
            }
        }
    }
}
