package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.cache.Cache;

public class SoulTrapCache  extends Cache {

    @Getter
    @Setter
    private boolean soulTrapped;

    public SoulTrapCache() {
        super("soul_trap");
        this.soulTrapped = false;
    }
}