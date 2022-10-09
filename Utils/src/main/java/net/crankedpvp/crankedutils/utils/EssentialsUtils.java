package net.crankedpvp.crankedutils.utils;

import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.IEssentials;
import lombok.Getter;
import org.bukkit.Bukkit;

public class EssentialsUtils {
    @Getter
    public static Essentials essentials = (Essentials) Bukkit.getServer().getPluginManager().getPlugin("Essentials");
    @Getter
    public static IEssentials iEssentials = (IEssentials) Bukkit.getServer().getPluginManager().getPlugin("Essentials");
}
