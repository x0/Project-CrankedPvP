package net.crankedpvp.tournaments.objects;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter @Setter @AllArgsConstructor
public class TournamentMatch {

    private TournamentTeam teamOne;
    private TournamentTeam teamTwo;
    private Arena arena;
    private int teamOneLives;
    private int teamTwoLives;

}
