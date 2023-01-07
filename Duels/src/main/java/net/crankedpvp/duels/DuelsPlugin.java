package net.crankedpvp.duels;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.collect.struct.CollectType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.duels.commands.DuelCommand;
import net.crankedpvp.duels.listeners.DamageListener;
import net.crankedpvp.duels.listeners.PlayerDeathListener;
import net.crankedpvp.duels.listeners.PlayerDisconnectListener;
import net.crankedpvp.duels.listeners.PlayerListener;
import net.crankedpvp.duels.struct.*;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
import java.util.Objects;

public class DuelsPlugin extends JavaPlugin {

    @Getter
    private static DuelsPlugin instance;

    @Getter
    private DuelManager duelManager;

    @Getter
    private ArenaRegister arenaRegister;

    @Getter
    private DuelPlayerHandler duelPlayerHandler;

    @Override
    public void onEnable() {
        instance = this;
        this.duelManager = new DuelManager(this);
        this.arenaRegister = new ArenaRegister(this);
        this.arenaRegister.loadAll();

        this.duelPlayerHandler = new DuelPlayerHandler(this);
        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new DuelCommand(this));

        registerListeners();
    }

    @Override
    public void onDisable() {
        this.arenaRegister.saveAll();
        this.getLogger().info("Removing players from active duel matches...");
        for(DuelMatch duelMatch : this.duelManager.getDuelMatches()) {
            if(duelMatch.getDuelStatus() != DuelStatus.ACTIVE) continue;
            this.getLogger().info("Arena: " + duelMatch.getDuelArena().getArenaName() + " Removing " + duelMatch.getAllPlayers().size() + " players");
            for(DuelPlayer duelPlayer : duelMatch.getAllDuelPlayers()) {
                if(!duelPlayer.isDead()) {
                    InventoryUtils.clearInventory(duelPlayer.getPlayer());
                }
                duelPlayer.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                duelPlayer.getPlayer().sendMessage(CC.translate("&cYour duel match has been forcefully "));
                List<ItemStack> items = DuelsAPI.getItemsFromPlayer(Objects.requireNonNull(duelPlayer));
                if(items.size() == 0) return;
                CollectPlugin.getInstance().getCollectManager().getOrCreate(duelPlayer.getPlayerUUID().toString()).add(new CollectCategory(CollectType.DUEL, items.toArray(new ItemStack[items.size() - 1]), CC.RedB + "Your duel items", System.currentTimeMillis()));
            }
        }
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new PlayerDeathListener(this), this);
        pluginManager.registerEvents(new PlayerDisconnectListener(this), this);
        pluginManager.registerEvents(new DamageListener(this), this);
        pluginManager.registerEvents(new PlayerListener(), this);
    }

}
