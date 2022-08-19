package net.crankedpvp.bosses.struct;

import lombok.AllArgsConstructor;
import net.crankedpvp.bosses.bosses.TierOneDemon;
import org.bukkit.Location;

@AllArgsConstructor
public enum BossType {
    TIERONEDEMON(TierOneDemon.class),
    ;

    private final Class<? extends Boss> bossClass;

    public Boss createInstance(final Location location) {
        try {
            return this.bossClass.getDeclaredConstructor(Location.class, BossType.class).newInstance(location, this);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
