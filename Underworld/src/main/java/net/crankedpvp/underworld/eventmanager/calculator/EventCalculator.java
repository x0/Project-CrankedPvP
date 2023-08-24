package net.crankedpvp.underworld.eventmanager.calculator;

import lombok.Getter;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.manager.GlobalEventManager;
import net.crankedpvp.underworld.eventmanager.manager.PlayerEventManager;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import org.bukkit.entity.Player;

public class EventCalculator {

    @Getter
    private static EventCalculator instance;

    private final GlobalEventManager globalEventManager;
    private final PlayerEventManager playerEventManager;

    public EventCalculator(UnderworldPlugin plugin) {
        instance = this;
        this.globalEventManager = plugin.getGlobalEventManager();
        this.playerEventManager = plugin.getPlayerEventManager();
    }

    public double getExtraDamageFor(Player player) {
        return globalEventManager.getMultiplier(EventType.MOB_DAMAGE) * playerEventManager.getMultiplier(player, EventType.MOB_DAMAGE);
    }

    public double getExtraEssenceFor(Player player) {
        return globalEventManager.getMultiplier(EventType.ESSENCE) * playerEventManager.getMultiplier(player, EventType.ESSENCE);
    }

    public double getExtraChestLootFor(Player player) {
        return globalEventManager.getMultiplier(EventType.CHEST_LOOT) * playerEventManager.getMultiplier(player, EventType.CHEST_LOOT);
    }

    public double getExtraEXPFor(Player player) {
        return globalEventManager.getMultiplier(EventType.UNDERWORLD_EXP) * playerEventManager.getMultiplier(player, EventType.UNDERWORLD_EXP);
    }
}
