package net.crankedpvp.crankedcore.listeners;

import com.earth2me.essentials.utils.DateUtil;
import io.netty.util.internal.ThreadLocalRandom;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.lang.management.ManagementFactory;
import java.text.DecimalFormat;

public class ServerStatsListener implements Listener {
    public final DecimalFormat df = new DecimalFormat("#.#");

    @EventHandler(priority = EventPriority.LOWEST)
    public void pingCommand(PlayerCommandPreprocessEvent e) {
        Player player = e.getPlayer();
        int ping = getPing(player);
        String tps = df.format(EssentialsUtils.getEssentials().getTimer().getAverageTPS());
        if (e.getMessage().equalsIgnoreCase("/ping") || e.getMessage().equalsIgnoreCase("/tps") || e.getMessage().equalsIgnoreCase("/mem") || e.getMessage().equalsIgnoreCase("/ping") || e.getMessage().equalsIgnoreCase("/lag")) {
            e.setCancelled(true);
            player.sendMessage("");
            player.sendMessage(CC.translate("&c&lCranked&f&lPvP &c&lPerformance"));
            player.sendMessage(CC.translate("&4&l* &cUptime: &f" + DateUtil.formatDateDiff(ManagementFactory.getRuntimeMXBean().getStartTime())));
            player.sendMessage(CC.translate("&4&l* &cServer \"TPS\": &a" + tps));
            player.sendMessage(CC.translate("&4&l* &cPing: &a" + ping + "ms"));
            player.sendMessage("");

        }

    }

    public int getPing(Player player) {
        int ping = ((CraftPlayer) player).getHandle().ping;
        if (ping == 0) {
            ping = ThreadLocalRandom.current().nextInt(90, 150);
        } else if (ping > 80 && ping < 210) {
            ping = ThreadLocalRandom.current().nextInt(40, 80);

        } else if
        (ping > 210) {
            ping = ThreadLocalRandom.current().nextInt(100, 140);
        }
        return ping;
    }

}
