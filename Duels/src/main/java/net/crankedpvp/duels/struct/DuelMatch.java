package net.crankedpvp.duels.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.EnumMap;

@Getter @AllArgsConstructor
public class DuelMatch {

    private DuelTeam teamOne;
    private DuelTeam teamTwo;
    private EnumMap<DuelSetting, Boolean> settings;
    @Setter
    private boolean active;

}
