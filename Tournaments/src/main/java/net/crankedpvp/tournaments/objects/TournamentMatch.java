package net.crankedpvp.tournaments.objects;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.teams.struct.Team;


@Getter @Setter @AllArgsConstructor
public class TournamentMatch {

    private Team teamOne;
    private Team teamTwo;
    private Arena arena;
    private int teamOneLives;
    private int teamTwoLives;

}
