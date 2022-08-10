package net.astropvp.loottable.struct;

import net.crankedpvp.crankedutils.utils.StringUtils;

public enum LootTableType {
    KOTH,
    COMMON_KEY,
    UNCOMMON_KEY,
    RARE_KEY,
    MYTHIC_KEY,
    SEASON_KEY,
    ;

    public String getFancy() {
        return StringUtils.getProperCase(this.name());
    }


}
