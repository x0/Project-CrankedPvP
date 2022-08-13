package net.crankedpvp.gambling.crash.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Getter @AllArgsConstructor
public class CrashGraph implements Serializable {

    private UUID playerUUID;
    @Setter
    private List<CrashGame> crashGames;

}
