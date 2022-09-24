package net.crankedpvp.underworld.struct.wavespawner;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.StringUtils;
import org.bukkit.Material;

@Getter
@AllArgsConstructor
public enum WaveSpawnerDifficulty {

    EASY(Material.CHEST),
    NORMAL(Material.ENDER_CHEST),
    HARD(Material.BEACON)
    ;

    private final Material material;

    public String getFormatedName() {
        return StringUtils.toNiceString(this.name());
    }

    public WaveSpawnerDifficulty next() {
        return values()[(this.ordinal()+1) % values().length];
    }
}
