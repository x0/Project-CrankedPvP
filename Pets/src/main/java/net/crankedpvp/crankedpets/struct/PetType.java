package net.crankedpvp.crankedpets.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public enum PetType {
    //COMMON("&7Common", (short) 8),
    RARE("&bRare", (short) 3),
    MYTHIC("&eMythic", (short) 4),
    //SEASON("&cSeason", (short) 14),
    CURSED("&4Cursed", (short) 14)
    ;


    private final String name;
    private final short data;
}
