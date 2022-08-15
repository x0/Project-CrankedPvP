package net.crankedpvp.adminitems.struct;

import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerFishEvent;

public interface Fishable {
     boolean procOnFishAbility(Player player, PlayerFishEvent event);

}
