// =============================================== //
// Recompile disabled. Please run Recaf with a JDK //
// =============================================== //

// Decompiled with: CFR 0.152
// Class Version: 8
package net.crankedpvp.rps.players;

import com.google.common.collect.Maps;
import net.crankedpvp.rps.RPSPlugin;
import net.crankedpvp.rps.players.wages.InventoryEnum;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;

public class PlayerDataManager implements Listener {
    private final Map<String, PlayerData> map = Maps.newHashMap();
    private final RPSPlugin core;

    public Map<String, PlayerData> getPlayerData() {
        return this.map;
    }

    public PlayerDataManager(RPSPlugin core) {
        this.core = core;
    }

    public PlayerData getData(Player target) {
        return this.getData(target.getName());
    }

    public PlayerData getData(String name) {
        if (!this.map.containsKey(name)) {
            try {
                return this.loadPlayer(name, Bukkit.getOfflinePlayer(name).getUniqueId());
            } catch (NullPointerException ignored) {
                this.core.getLogger().log(Level.WARNING, "Player: " + name + " was unable to be loaded into memory");
            }
            throw new RuntimeException("The player: " + name + " is not registered in memory.");
        }
        return this.map.get(name);
    }

    public PlayerData loadPlayer(String name, UUID uuid) {
        if (this.isRegistered(name)) {
            return this.map.get(name);
        }
        PlayerData data = new PlayerData(this.core, name, uuid);
        this.map.put(name, data);
        return data;
    }

    public void purge(String name) {
        this.map.remove(name);
    }

    public Optional<PlayerData> getDataIgnoreCase(String key) {
        return this.map.entrySet().stream().filter(entry -> entry.getKey().equalsIgnoreCase(key)).findAny().map(Map.Entry::getValue);
    }

    public boolean isRegistered(String name) {
        return name != null && this.map.containsKey(name);
    }

    public double getBalance(OfflinePlayer player) {
        return this.core.getVault().getEconomy().getBalance(player);
    }

    public void update() {
        Bukkit.getOnlinePlayers().forEach(this::update);
    }

    public void update(Player target) {
        PlayerData data = this.getData(target);
        InventoryEnum invEnum = data.getInventoryEnum();
        if (invEnum == InventoryEnum.NONE || invEnum == InventoryEnum.TOP_STATS_GUI) {
            return;
        }
        if (invEnum == InventoryEnum.RPS_GUI) {
            this.core.getRpsUtilities().openRps(target);
            return;
        }
        if (data.getChoosePlayer() == null || data.getChoosePlayer().getMoney() == -1L) {
            this.core.getRpsUtilities().openRps(target);
        }
    }

    public void loadTo() {
        FileConfiguration playerBase = this.core.getPlayerBase().getFile();
        this.map.forEach((key, data) -> {
            playerBase.set("Players." + key + ".wins", data.getWins());
            playerBase.set("Players." + key + ".losses", data.getLosses());
            playerBase.set("Players." + key + ".uuid", data.getPlayer().getUniqueId().toString());
        });
        this.core.getPlayerBase().saveFile();
    }

    public void loadFrom() {
        FileConfiguration playerBase = this.core.getPlayerBase().getFile();
        this.core.getPlayerBase().getFile().getConfigurationSection("Players").getKeys(false).forEach(name -> {
            if (!playerBase.isSet("Players." + name + ".uuid")) {
                playerBase.set("Players." + name, null);
                this.core.getPlayerBase().saveFile();
                return;
            }
            UUID uuid = UUID.fromString(playerBase.getString("Players." + name + ".uuid"));
            PlayerData data = this.loadPlayer(name, uuid);
            int wins = playerBase.getInt("Players." + name + ".wins");
            int losses = playerBase.getInt("Players." + name + ".losses");
            data.setWins(wins);
            data.setLosses(losses);
        });
    }

    @EventHandler
    private void onJoin(PlayerJoinEvent e) {
        this.loadPlayer(e.getPlayer().getName(), e.getPlayer().getUniqueId());
    }
}
 