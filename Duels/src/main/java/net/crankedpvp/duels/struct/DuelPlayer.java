package net.crankedpvp.duels.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @AllArgsConstructor @Setter
public class DuelPlayer {

    private UUID playerUUID;
    private boolean dead;
}
