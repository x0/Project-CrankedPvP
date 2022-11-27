package net.crankedpvp.crankedpets.struct;

import org.bukkit.entity.Player;

public interface PassivePet {
    void passiveAbility(Player player);
    void disablePassiveAbility(Player player);

}
