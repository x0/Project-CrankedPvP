package net.crankedpvp.adminitems.struct;

import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerFishEvent;

public interface Throwable {
    boolean procOnProjectileHitAbility(Player player);

}
