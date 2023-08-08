package net.crankedpvp.crankedcore.struct.netherpvp;

import com.google.common.collect.ImmutableList;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.utils.ConfigManager;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class NetherPvPQueueManager {

    private final List<Player> pvpQueue;
    private final CrankedCore plugin;
    private final ConfigManager configManager;
    private final Pair<Player, Player> playersInPvpArena;

    public NetherPvPQueueManager(CrankedCore plugin) {
        this.plugin = plugin;
        this.configManager = this.plugin.getConfigManager();
        this.playersInPvpArena = new Pair<>(null, null);
        this.pvpQueue = new ArrayList<>();
    }

    public void addPlayerToPvpQueue(Player player) {
        this.pvpQueue.add(player);
    }

    public void removePlayerFromPvpQueue(Player player) {
        this.pvpQueue.remove(player);
    }

    public List<Player> getPlayersFromPvpQueue() {
        return ImmutableList.copyOf(this.pvpQueue);
    }

    public boolean isPlayerInArena(Player player) {
        return this.playersInPvpArena.contains(player);
    }

    @Nullable
    public Player getOposingPlayer(Player player) {
        if (this.playersInPvpArena.getLeft() == player) return this.playersInPvpArena.getRight();
        if (this.playersInPvpArena.getRight() == player) return this.playersInPvpArena.getLeft();
        return null;
    }

    public boolean isArenaEmpty() {
        return this.playersInPvpArena.isEmpty();
    }

    public void endMatch(Player winner, Player loser) {
        this.playersInPvpArena.clear();
        FileConfiguration config = this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS);
        ConfigurationSection configurationSection = config.getConfigurationSection("nether-pvp");
        Location winnerTpLocation = LocationSerializerDeserializer.deserialize(configurationSection.getString("winner-tp-location"));
        System.out.println(winnerTpLocation.toString());
        System.out.println(winner.getName());
        winner.teleport(winnerTpLocation);
    }

    public void acceptMatch(Player matchCreator, Player matchAccepter) {
        if (WorldGuardUtils.canPvPInRegion(matchAccepter)) {
            matchAccepter.sendMessage("You cannot accept a match while in a pvp enabled region");
            matchCreator.sendMessage("This match cannot start because " + matchAccepter.getName() + " is in a pvp enabled region");
        }
        if (WorldGuardUtils.canPvPInRegion(matchCreator)) {
            matchCreator.sendMessage("You cannot accept a match while in a pvp enabled region");
            matchAccepter.sendMessage("This match cannot start because " + matchCreator.getName() + " is in a pvp enabled region");
        }

        if (!this.isArenaEmpty()) {
            matchAccepter.sendMessage("Arena isn't empty");
            return;
        }

        this.playersInPvpArena.setRight(matchAccepter);
        this.playersInPvpArena.setLeft(matchCreator);

        FileConfiguration config = this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS);
        ConfigurationSection configurationSection = config.getConfigurationSection("nether-pvp");
        Location corner1 = LocationSerializerDeserializer.deserialize(configurationSection.getString("corner1"));
        Location corner2 = LocationSerializerDeserializer.deserialize(configurationSection.getString("corner2"));

        EssentialsUtils.clearTeleportRequests(matchAccepter);
        EssentialsUtils.clearTeleportRequests(matchCreator);

        matchCreator.teleport(corner1);
        matchAccepter.teleport(corner2);

    }
}
