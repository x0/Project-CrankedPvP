package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedutils.utils.cache.Cache;
import lombok.Getter;
import lombok.Setter;

public class DiminishCache extends Cache {

    @Getter @Setter
    private double lastDamage;

    public DiminishCache() {
        super("diminish_last_damage");
        this.lastDamage = -1;
    }
}
