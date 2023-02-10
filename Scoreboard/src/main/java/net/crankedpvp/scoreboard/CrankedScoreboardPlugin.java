package net.crankedpvp.scoreboard;

import com.massivecraft.factions.FPlayers;
import lombok.Getter;
import me.neznamy.tab.api.TabAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

@Getter
public class CrankedScoreboardPlugin extends JavaPlugin {

    @Getter
    private static CrankedScoreboardPlugin instance;
    private final DateFormat format = new SimpleDateFormat("h:mm:ss aa ❘ M/d/yy");


    public void onEnable() {
        instance = this;
        registerFactionScoreboard();
    }

    public void onDisable() {
        instance = null;
    }

    public void registerFactionScoreboard() {
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%underworld-essence%", getMS(5), player -> NumberUtils.formatNum(UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player.getUniqueId()).getEssence()));
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%underworld-level%", getMS(5), player -> UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player.getUniqueId()).getLevel());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%underworld-tier%", getMS(5), player -> WaveSpawnerUtils.getTierFromLevel(UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player.getUniqueId()).getLevel()).getRomanNumber());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%underworld-tier-color%", getMS(5), player -> WaveSpawnerUtils.getTierFromLevel(UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player.getUniqueId()).getLevel()).getColor());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%underworld-exp%", getMS(5), player -> NumberUtils.formatNum(UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player.getUniqueId()).getExp()));
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%underworld-required-exp%", getMS(5), player -> NumberUtils.formatNum(UnderworldPlugin.getInstance().getUnderworldLevelManager().getFromCache(UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(player.getUniqueId()).getLevel()).getRequiredExp()));


        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%has-faction%", getMS(1), player -> !FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getFaction().isWilderness());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%kills%", getMS(5), player -> FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getKills());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%deaths%", getMS(5), player -> FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getDeaths());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%kdr%", getMS(5), player -> getPlayerKDR((Player) player.getPlayer()));
        TabAPI.getInstance().getPlaceholderManager().registerServerPlaceholder("%date%", getMS(1), this::getDateSuffix);
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%shards%", getMS(1), player -> NumberUtils.formatMoney(ShardsPlugin.getInstance().getShardsManager().getShardsUser(player.getUniqueId()).getBalance()));
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%ftop%", getMS(30), player -> SpawnerPlugin.getInstance().getFactionsTopManager().getFactionTop(FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getFaction()));
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%ping%", getMS(1), player -> PlayerUtils.getSpoofedPing((Player) player.getPlayer()));
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%health-with-absorption%", 50, player -> {
            Player actualPlayer = (Player) player.getPlayer();
            return actualPlayer.getHealth() + ((CraftPlayer)actualPlayer).getHandle().getAbsorptionHearts();
        });

    }

    public int getMS(int seconds) {
        return seconds * 1000;
    }

    public String getDateSuffix() {
        return format.format(new Date());
    }

    public String getPlayerKDR(Player player) {
        double kdr;
        double kills = FPlayers.getInstance().getByPlayer(player.getPlayer()).getKills();
        double deaths = FPlayers.getInstance().getByPlayer(player.getPlayer()).getDeaths();

        if (deaths == 0) {
            kdr = kills;
        } else {
            kdr = kills / deaths;
        }

        if (kdr < 1) {
            return CC.translate("&c" + round(kdr, 2));

        }
        return CC.translate("&a" + round(kdr, 2));

    }

    public static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }

}
