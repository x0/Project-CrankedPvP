package net.crankedpvp.crankedutils.utils;

import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.IEssentials;
import com.earth2me.essentials.User;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class EssentialsUtils {
    @Getter
    public static Essentials essentials = (Essentials) Bukkit.getServer().getPluginManager().getPlugin("Essentials");
    @Getter
    public static IEssentials iEssentials = (IEssentials) Bukkit.getServer().getPluginManager().getPlugin("Essentials");

    public static void clearTeleportRequests(Player p) {
        if (essentials != null) {
            try {
                User u = essentials.getUser(p);
                if (u.getTeleport() != null) {
                    u.requestTeleport(u, true);
                    Bukkit.getLogger().info("[Arkkit (Trade)] Cleared Teleport Request for " + p.getName());
                }
            } catch (Exception var3) {
                var3.printStackTrace();
            }
        }

    }

    public static boolean isVanished(Player player) {
        if (essentials != null) {
            try {
                User u = essentials.getUser(player);
                return u.isVanished();
            } catch (Exception var3) {
                var3.printStackTrace();
            }
        }
        return false;
    }
}
