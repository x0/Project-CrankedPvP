package net.crankedpvp.tournaments.objects;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class TournamentMatch {

    private TournamentPlayer playerOne;
    private TournamentPlayer playerTwo;
    private Arena arena;

}
