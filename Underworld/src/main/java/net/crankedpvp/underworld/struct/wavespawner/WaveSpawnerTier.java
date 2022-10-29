package net.crankedpvp.underworld.struct.wavespawner;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.StringUtils;
import org.bukkit.Material;

@Getter
@AllArgsConstructor
public enum WaveSpawnerTier {

    TIER_I("&7", Material.CHEST),
    TIER_II("&a", Material.TRAPPED_CHEST),
    TIER_III("&b", Material.ENDER_CHEST),
    TIER_IV("&e", Material.ENCHANTMENT_TABLE),
    TIER_V("&c", Material.ENDER_PORTAL_FRAME),
    TIER_VI("&4", Material.BEACON)
    ;

    private final String color;
    private final Material material;

    public String getFormatedName() {
        return StringUtils.toNiceString(this.name().split("_")[0]) + " " + this.getRomanNumber();
    }

    public String getRomanNumber() {
        return this.name().split("_")[1];
    }

    public WaveSpawnerTier next() {
        return values()[(this.ordinal()+1) % values().length];
    }

    public boolean isHigherOrEqualThan(WaveSpawnerTier waveSpawnerTier) {
        return this.ordinal() >= waveSpawnerTier.ordinal();
    }
}
