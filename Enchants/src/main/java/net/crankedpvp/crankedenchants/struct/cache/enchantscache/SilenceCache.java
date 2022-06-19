package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedutils.utils.cache.Cache;
import lombok.Getter;
import lombok.Setter;

public class SilenceCache extends Cache {

    @Getter @Setter
    private boolean silenced;

    public SilenceCache() {
        super("silence_effect");
        this.silenced = false;
    }
}
