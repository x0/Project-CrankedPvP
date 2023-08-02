package net.crankedpvp.crankedarmor.mage;

import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

public abstract class MageEffect implements Listener {

    public abstract String getName();
    public abstract int getClickedDuration();
    public abstract int getCooldown();

    public abstract void runEffectWhenClicked(Player player);
}
