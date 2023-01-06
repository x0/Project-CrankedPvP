package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.ArrayList;
import java.util.List;

public class WarpAliasListener implements Listener {
    private List<String> ignored;

    public WarpAliasListener() {
        this.ignored = new ArrayList<>();
        ignored.add("koth");
        ignored.add("arcade");
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerPreProcessCommand(PlayerCommandPreprocessEvent e) {
        for (String warp : EssentialsUtils.getEssentials().getWarps().getList()) {
            if (Bukkit.getCommandAliases().containsKey(e.getMessage().replace("/", ""))) {
                return;
            }


            if (!e.getMessage().toLowerCase().equals("/" + warp.toLowerCase())) continue;
            if (ignored.contains(warp.toLowerCase())) continue;
            e.setMessage("/warp " + warp);
        }
    }
}

