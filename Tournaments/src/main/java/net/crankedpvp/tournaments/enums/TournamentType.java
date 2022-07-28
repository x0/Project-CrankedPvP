package net.crankedpvp.tournaments.enums;

import lombok.Getter;

public enum TournamentType {

    ONE_VS_ONE(1),
    TWO_VS_TWO(2),
    THREE_VS_THREE(3),

    ;

    @Getter
    private final int maxPlayersInTeam;

    TournamentType(int playersInTeam) {
        this.maxPlayersInTeam = playersInTeam;
    }

    public String getFixedString() {
        return getMaxPlayersInTeam() + "v" + getMaxPlayersInTeam();
    }
}
