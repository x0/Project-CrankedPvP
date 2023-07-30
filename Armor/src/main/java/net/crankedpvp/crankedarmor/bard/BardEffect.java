package net.crankedpvp.crankedarmor.bard;

import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

import java.util.List;

public abstract class BardEffect implements Listener {

    public abstract String getName();
    public abstract int getEnergyCost();
    public abstract int getHeldDuration();
    public abstract int getClickedDuration();
    public abstract int getCooldown();

    public abstract void runEffectWhenHeld(List<Player> players);

    public abstract void runEffectWhenClicked(Player player);
}
