package net.astropvp.loottable.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.StringUtils;

@AllArgsConstructor
@Getter
public enum LootRarity {
    COMMON(25 ),
    UNCOMMON(20),
    RARE(10),
    SUPER_RARE(5),
    GODLY(1),
    SUPERIOR(0.25),
    ;
    private final double chance;

    public String getFancy() {
        return StringUtils.getProperCase(this.name());
    }
}
