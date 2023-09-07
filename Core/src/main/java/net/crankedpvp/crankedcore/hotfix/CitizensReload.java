package net.crankedpvp.crankedcore.hotfix;

import net.crankedpvp.crankedcore.CrankedCore;
import org.bukkit.Bukkit;
import org.bukkit.event.server.ServerCommandEvent;

public class CitizensReload {

    public static void reloadCitizens() {
        ServerCommandEvent serverCommandEvent = new ServerCommandEvent(Bukkit.getConsoleSender(), "citizens reload");
        serverCommandEvent.callEvent();
        Bukkit.getScheduler().runTaskLater(CrankedCore.getInstance(), serverCommandEvent::callEvent, 2L);
    }
}
