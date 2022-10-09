package net.crankedpvp.crankedcore.listeners;

import com.massivecraft.factions.util.CC;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.managers.CommandBlockerManager;
import org.apache.commons.codec.language.bm.Lang;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class BlockCommandListener implements Listener {

    private final CommandBlockerManager commandBlockerManager;

    public BlockCommandListener() {
        this.commandBlockerManager = CrankedCore.getInstance().getCommandBlockerManager();
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        if (event.isCancelled()) return;
        if (event.getPlayer().hasPermission("cranked.admin")) return;
        if (commandBlockerManager.isBlocked(event.getMessage().replace("/", "").split(" ")[0])) {
            event.getPlayer().sendMessage(CC.translate(Language.BLOCKED_COMMAND.getMessage().replace("%command%", event.getMessage())));
            event.setCancelled(true);
        }
    }
}
