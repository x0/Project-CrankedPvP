package net.crankedpvp.crankedcore.hotfix;

import org.bukkit.Bukkit;
import org.bukkit.event.server.ServerCommandEvent;

public class CitizensReload {

    public static void reloadCitizens() {
        ServerCommandEvent serverCommandEvent = new ServerCommandEvent(Bukkit.getConsoleSender(), "citizens reload");
        serverCommandEvent.callEvent();
        ServerCommandEvent serverCommandEvent2 = new ServerCommandEvent(Bukkit.getConsoleSender(), "citizens reload");
        serverCommandEvent2.callEvent();
    }
}
