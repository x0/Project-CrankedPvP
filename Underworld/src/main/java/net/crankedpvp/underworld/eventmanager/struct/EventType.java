package net.crankedpvp.underworld.eventmanager.struct;

import lombok.Getter;
import net.crankedpvp.underworld.UnderworldPlugin;

@Getter
public enum EventType {
    MOB_DAMAGE("Extra Mob Damage"),
    CHEST_LOOT("Extra Chest Loot"),
    ESSENCE("Essence Multiplier"),
    UNDERWORLD_EXP("Underworld EXP Multiplier")
    ;

    private final String name;
    EventType(String name) {
        this.name = name;
    }

    public boolean isDuplicate() {
        for(UnderworldEvent activeEvent : UnderworldPlugin.getInstance().getEventManager().activeEvents) {
            if(activeEvent.getEventType().equals(this)) return true;
        }
        return false;
    }
}
