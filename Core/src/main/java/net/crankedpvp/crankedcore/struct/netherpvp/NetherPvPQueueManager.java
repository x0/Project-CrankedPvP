package net.crankedpvp.crankedcore.struct.netherpvp;

import com.google.common.collect.ImmutableList;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.commands.BlessCommand;
import net.crankedpvp.crankedcore.tasks.NetherPvPEndTask;
import net.crankedpvp.crankedcore.utils.ConfigManager;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class NetherPvPQueueManager {

    private NetherPvPEndTask netherPvPEndTask;
    private final List<Player> pvpQueue;
    private final CrankedCore plugin;
    private final ConfigManager configManager;
    private final Pair<Player, Player> playersInPvpArena;

    public NetherPvPQueueManager(CrankedCore plugin) {
        this.plugin = plugin;
        this.configManager = this.plugin.getConfigManager();
        this.playersInPvpArena = new Pair<>(null, null);
        this.pvpQueue = new ArrayList<>();
        this.netherPvPEndTask = null;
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

    public boolean isPlayerInPvPQueue(Player player) {
        return this.pvpQueue.contains(player);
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

    public void resetQueue() {
        this.pvpQueue.clear();
    }

    public void resetArena() {
        this.playersInPvpArena.clear();
    }

    public boolean isArenaEmpty() {
        return this.playersInPvpArena.isEmpty();
    }

    public void endMatch(Player winner, Player loser) {
        this.playersInPvpArena.clear();
        FileConfiguration config = this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS);
        ConfigurationSection configurationSection = config.getConfigurationSection("nether-pvp");
        Location winnerTpLocation = LocationSerializerDeserializer.deserialize(configurationSection.getString("winner-tp-location"));
        if (winner.isOnline()) {
            winner.teleport(winnerTpLocation);
            winner.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You have won a NetherPvP match against: &c" + loser.getName()));
        }
        if (loser.isOnline()) {
            loser.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You have lost a NetherPvP match against: &c" + winner.getName()));
        }
        Bukkit.broadcastMessage((CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + LuckpermUtils.getDisplayName(winner) +  "&7 has defeated " + LuckpermUtils.getDisplayName(loser) + " &7in a NetherPvP Match, L in the chat!")));
        this.netherPvPEndTask.cancel();
    }

    public void cancelMatch() {
        Player firstPlayer = this.playersInPvpArena.getLeft();
        Player secondPlayer = this.playersInPvpArena.getRight();
        this.playersInPvpArena.clear();
        FileConfiguration config = this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS);
        ConfigurationSection configurationSection = config.getConfigurationSection("nether-pvp");
        Location winnerTpLocation = LocationSerializerDeserializer.deserialize(configurationSection.getString("winner-tp-location"));
        if (firstPlayer.isOnline()) {
            firstPlayer.teleport(winnerTpLocation);
            firstPlayer.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 This NetherPvP match has been canceled"));
        }
        if (secondPlayer.isOnline()) {
            secondPlayer.teleport(winnerTpLocation);
            secondPlayer.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 This NetherPvP match has been canceled"));
        }
        this.netherPvPEndTask.cancel();
    }

    public boolean acceptMatch(Player matchCreator, Player matchAccepter) {
        if (WorldGuardUtils.canPvPInRegion(matchAccepter)) {
            matchAccepter.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You cannot accept a match while in a pvp enabled region"));
            matchCreator.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 This match cannot start because " + matchAccepter.getName() + " is in a pvp enabled region"));
            SoundUtils.playErrorSound(matchAccepter);
            SoundUtils.playErrorSound(matchCreator);
            return false;
        }

        if (WorldGuardUtils.canPvPInRegion(matchCreator)) {
            matchCreator.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You cannot accept a match while in a pvp enabled region"));
            matchAccepter.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 This match cannot start because " + matchCreator.getName() + " is in a pvp enabled region"));
            SoundUtils.playErrorSound(matchAccepter);
            SoundUtils.playErrorSound(matchCreator);
            return false;
        }

        if (FactionUtils.isFactionMember(FactionUtils.getFPlayer(matchAccepter).getFaction(), FactionUtils.getFPlayer(matchCreator))) {
            matchAccepter.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You cannot accept a match from someone in your faction"));
            SoundUtils.playErrorSound(matchAccepter);
            return false;
        }

        if (!this.isArenaEmpty()) {
            matchAccepter.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 You cannot accept a match while the arena is full"));
            SoundUtils.playErrorSound(matchAccepter);
            return false;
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

        SoundUtils.playSuccessSound(matchAccepter);
        SoundUtils.playSuccessSound(matchCreator);
        this.netherPvPEndTask = new NetherPvPEndTask();
        this.netherPvPEndTask.runTaskTimer(this.plugin, 0L, 20L);
        matchCreator.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 This NetherPvP match has now started, it will automatically end in 5 mins"));
        matchAccepter.sendMessage(CC.translate("&c&lNetherPvP &8" + Arrow.arrow() + "&7 This NetherPvP match has now started, it will automatically end in 5 mins"));
        PotionEffectUtils.bless(matchAccepter);
        PotionEffectUtils.bless(matchCreator);
        if (this.isPlayerInPvPQueue(matchAccepter)) {
            this.pvpQueue.remove(matchAccepter);
        }

        return true;
    }
}
