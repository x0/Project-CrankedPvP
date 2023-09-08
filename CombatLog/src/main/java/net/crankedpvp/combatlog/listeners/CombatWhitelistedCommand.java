package net.crankedpvp.combatlog.listeners;

import java.util.List;

import net.crankedpvp.combatlog.CombatTagAPI;
import net.crankedpvp.combatlog.language.Language;
import net.crankedpvp.combatlog.tasks.CombatTimer;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.apache.commons.codec.language.bm.Lang;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class CombatWhitelistedCommand implements Listener {

    @EventHandler (priority = EventPriority.LOWEST)
    public void onCommandInCombat(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();

        if(!CombatTagAPI.isInCombat(event.getPlayer())) return;

        //if (!CombatTimer.playersInCombat.containsKey(player)) return;

        if (player.hasPermission("cranked.admin")) {
            Language.BYPASSING_COMMAND_BLACKLIST.send(player);
            return;
        }

        //if (!WorldGuardUtils.canPvPInRegion(player)) return;

        String command = event.getMessage().replace("/", "");
        List<String> whitelistedCommands = Language.COMBAT_WHITELISTED_COMMANDS.getValuesAsList();
        List<String> blacklistedCommands = Language.COMBAT_BLACKLISTED_COMMANDS.getValuesAsList();

        if (blacklistedCommands.stream().anyMatch(command::equals)) {
            event.setCancelled(true);
            Language.BLACKLISTED_COMMAND.send(player);
            return;
        }

        if (whitelistedCommands.stream().anyMatch(command::startsWith)) return;

        event.setCancelled(true);
        Language.BLACKLISTED_COMMAND.send(player);
    }

}