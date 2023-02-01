package net.crankedpvp.crankedpets.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public enum PetType {
    COMMON("&7Common Pet"),
    RARE("&bRare Pet"),
    MYTHIC("&eMythic Pet"),
    SEASON("&cSeason Pet"),
    CURSED("&4Cursed Pet")
    ;


    private final String lore;
}
