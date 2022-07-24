package net.crankedpvp.scoreboard;

import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.Factions;
import lombok.Getter;
import me.neznamy.tab.api.TabAPI;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

@Getter
public class CrankedScoreboardPlugin extends JavaPlugin {

    @Getter
    private static CrankedScoreboardPlugin instance;
    private final DateFormat format = new SimpleDateFormat("MM/dd");


    public void onEnable() {
        instance = this;
        registerFactionScoreboard();
    }

    public void onDisable() {
        instance = null;
    }

    public void registerFactionScoreboard() {
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%has-faction%", getMS(10), player -> !FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getFaction().isWilderness());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%kills%", getMS(10), player -> FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getKills());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%deaths%", getMS(10), player -> FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getDeaths());
        TabAPI.getInstance().getPlaceholderManager().registerPlayerPlaceholder("%kdr%", getMS(10), player -> getPlayerKDR((Player) player.getPlayer()));
        TabAPI.getInstance().getPlaceholderManager().registerServerPlaceholder("%date%", getMS(86400), this::getDateSuffix);
    }

    public int getMS(int seconds) {
        return seconds * 1000;
    }

    public String getDateSuffix() {
        return format.format(new Date());
    }

    public double getPlayerKDR(Player player) {
        double kdr;
        double kills = FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getKills();
        double deaths = FPlayers.getInstance().getByPlayer((Player) player.getPlayer()).getDeaths();

        if (deaths == 0) {
            kdr = kills;
        } else {
            kdr = kills / deaths;
        }
        return round(kdr, 2);
    }

    public static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }

}
