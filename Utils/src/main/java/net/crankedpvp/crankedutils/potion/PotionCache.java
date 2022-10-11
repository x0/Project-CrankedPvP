package net.crankedpvp.crankedutils.potion;

import lombok.Getter;
import org.bukkit.potion.PotionEffectType;

@Getter
public class PotionCache {
    private int level;
    private int duration;
    private PotionEffectType type;
    private String id;

    public PotionCache(int level, int duration, PotionEffectType type, String id) {
        this.level = level;
        this.duration = duration;
        this.type = type;
        this.id = id;
    }

    public boolean isPermanent() {
        return this.duration == Integer.MAX_VALUE;
    }

}
