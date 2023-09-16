package net.crankedpvp.combatlog;

import com.lunarclient.bukkitapi.cooldown.LunarClientAPICooldown;
import net.crankedpvp.crankedutils.events.PlayerCombatEnterEvent;
import net.crankedpvp.combatlog.language.Language;
import net.crankedpvp.combatlog.tasks.CombatTimer;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class CombatTagAPI {
    public static void putPlayerInCombat(Player player) {
        if (player == null) return;

        if (player.getAllowFlight()) {
            player.setAllowFlight(false);
        }
        if (player.isFlying()) {
            player.setFlying(false);
        }

        LunarClientAPICooldown.sendCooldown(player, "CombatTag");
        if(!CombatTimer.playersInCombat.containsKey(player)) {
            player.sendMessage(CC.translate(Language.ENTER_COMBAT.getMessage().replace("%duration%", Language.COMBAT_DURATION.getValue())));
            Event event = new PlayerCombatEnterEvent(player);
            Bukkit.getServer().getPluginManager().callEvent(event);
        }
        CombatTimer.playersInCombat.put(player, 0);
    }

    public static void removePlayerFromCombat(Player player) {
        LunarClientAPICooldown.clearCooldown(player, "CombatTag");
        CombatTimer.playersInCombat.remove(player);
        player.sendMessage(CC.translate(Language.LEFT_COMBAT.getMessage().replace("%duration%", Language.COMBAT_DURATION.getValue())));
    }

    public static boolean isInCombat(Player player) {
        return CombatTimer.playersInCombat.containsKey(player) && WorldGuardUtils.canPvPInRegion(player);
    }
}
