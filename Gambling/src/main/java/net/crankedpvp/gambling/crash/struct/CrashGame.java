package net.crankedpvp.gambling.crash.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.io.Serializable;
import java.util.List;

@Getter @AllArgsConstructor
public class CrashGame implements Serializable {
    private List<CrashPlayer> players;
    private double crashX;
}
