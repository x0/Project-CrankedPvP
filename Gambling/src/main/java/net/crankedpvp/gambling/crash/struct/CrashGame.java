package net.crankedpvp.gambling.crash.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Getter @AllArgsConstructor
public class CrashGame implements Serializable {
    private UUID crashGameID;
    private List<CrashPlayer> players;
    private double crashX;
}
