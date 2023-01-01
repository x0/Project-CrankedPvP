package net.crankedpvp.tournaments.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import org.bukkit.Location;

@Getter
@AllArgsConstructor
@Setter
public class TournamentArena implements NewKeyToSave<String> {

    private String arenaName;
    private Location spawnPointOne;
    private Location spawnPointTwo;
    private transient boolean active;

    @Override
    public String getKey() {
        return this.arenaName;
    }

    @Override
    public void setKey(String name) {
        this.arenaName = name;
    }
}