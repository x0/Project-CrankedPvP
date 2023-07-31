package net.crankedpvp.factionlogs.commands;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Role;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.factionlogs.gui.FactionLogsGUI;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class FactionLogsCommand implements Listener {

    @EventHandler(priority = EventPriority.LOWEST)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        if (event.getMessage().equalsIgnoreCase("/f logs") || event.getMessage().equalsIgnoreCase("/f log")) {
            event.setMessage("/null");
            event.setCancelled(true);
            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(event.getPlayer());
            if (!fPlayer.hasFaction()) {
                fPlayer.sendMessage(CC.translate("&a&lFactions &8" + Arrow.arrow()  + " &cError&8: &7You need a faction to type this command!"));
                return;
            }

            if (!fPlayer.getRole().isAtLeast(Role.MODERATOR)) {
                fPlayer.sendMessage(CC.translate("&a&lFactions &8" + Arrow.arrow()  + " &cError&8: &7You need to be atleast a mod to type this command!"));
                return;
            }
            FactionLogsGUI factionLogsGUI = new FactionLogsGUI(event.getPlayer(), fPlayer.getFaction());
            factionLogsGUI.getFLogGui().open(event.getPlayer());
            fPlayer.sendMessage(CC.translate("&a&lFactions &8" + Arrow.arrow()  + "&7 Opening the faction logs gui."));

        }
    }
}
