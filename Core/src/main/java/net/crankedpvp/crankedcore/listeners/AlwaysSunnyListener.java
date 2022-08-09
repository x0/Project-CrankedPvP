package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.CrankedCore;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.weather.WeatherChangeEvent;

public class AlwaysSunnyListener implements Listener {
    public AlwaysSunnyListener() {
        Bukkit.getScheduler().scheduleSyncRepeatingTask(CrankedCore.getInstance(), ()-> {
            for (World w : Bukkit.getServer().getWorlds()) {
                w.setTime(0L);
            }
        },0, 10000L);
    }

    @EventHandler
    public void DisableWeather(WeatherChangeEvent event) {
        event.setCancelled(event.toWeatherState());
    }
}
