package net.crankedpvp.crankedmasks.struct;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public abstract class Mask {
    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent e)  {}

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent e) {}

    public void onEquip(Player player) {}

    public void onUnequip(Player player) {}
}
