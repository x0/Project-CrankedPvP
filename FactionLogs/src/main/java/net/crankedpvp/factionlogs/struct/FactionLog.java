package net.crankedpvp.factionlogs.struct;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import net.crankedpvp.factionlogs.enums.LogType;

@RequiredArgsConstructor
@Getter

public abstract class FactionLog implements Comparable<FactionLog> {
    private final LogType logtype;
    @Setter
    private Long time = System.currentTimeMillis();

    public abstract String serialize();

    @Override
    public int compareTo(FactionLog e) {
        return this.getTime().compareTo(e.getTime());
    }

}
