package net.crankedpvp.tournaments.objects;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class TournamentPlayer {

    private UUID playerUUID;
    private boolean dead;


    private double damageReceived;
    private double damageSent;
    private int hitsReceived;
    private int hitsSent;

    public TournamentPlayer(UUID uuid) {
        this.playerUUID = uuid;
        this.dead = false;

        this.damageReceived = 0;
        this.damageSent = 0;
        this.hitsReceived = 0;
        this.hitsSent = 0;
    }

    public double getAverageDamage() {
        return damageSent / hitsSent;
    }
}
