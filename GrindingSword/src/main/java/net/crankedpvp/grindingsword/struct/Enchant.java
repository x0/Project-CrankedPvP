package net.crankedpvp.grindingsword.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import org.bukkit.Material;
import org.bukkit.event.Listener;

@Getter
@AllArgsConstructor
public abstract class Enchant implements Listener {

    private final String id;
    private final int maxLevel;
    private final Material guiMaterial;
    private final String guiName;
    private final String[] guiLore;
    private final int guiPosition;
    private final int[] prices;

    public abstract void runStackedMobDeathEvent(StackedMobDeathEvent event, int level);

}
