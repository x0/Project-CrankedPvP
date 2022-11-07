package net.crankedpvp.wildpvp.combattag;


import net.crankedpvp.combatlog.CombatTagAPI;
import org.bukkit.entity.Player;

public class CombatTagManager {
    public boolean isTagged(Player player) {
        return CombatTagAPI.isInCombat(player);
    }

    public void removeTag(Player player) {
        CombatTagAPI.removePlayerFromCombat(player);
    }

    public void giveTag(Player player) {
        CombatTagAPI.putPlayerInCombat(player);
    }
}
