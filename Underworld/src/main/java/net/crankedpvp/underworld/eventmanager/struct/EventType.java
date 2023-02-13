package net.crankedpvp.underworld.eventmanager.struct;

import lombok.Getter;
import net.crankedpvp.underworld.UnderworldPlugin;

@Getter
public enum EventType {
    MOB_DAMAGE("Extra Mob Damage", 2.5D),
    CHEST_LOOT("Extra Chest Loot", 1.75),
    ESSENCE("Essence Multiplier", 1.5),
    UNDERWORLD_EXP("Underworld EXP Multiplier", 1.5)
    ;

    private final String name;
    private final double maxMultiplier;
    EventType(String name, double maxMultiplier) {
        this.name = name;
        this.maxMultiplier = maxMultiplier;
    }
}
