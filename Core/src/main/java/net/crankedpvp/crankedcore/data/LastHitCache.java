package net.crankedpvp.crankedcore.data;


import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class LastHitCache {

    public static Map<Player, Player> lastHitMapVictimAttacker = new HashMap<>();
}
