package net.crankedpvp.duels.struct;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import org.bukkit.Location;

@Getter @AllArgsConstructor @Setter
public class DuelArena implements NewKeyToSave<String> {

    private String arenaName;
    private Location spawnPointOne;
    private Location spawnPointTwo;
    private boolean active;

    public DuelArena(String arenaName, Location spawnPointOne, Location spawnPointTwo) {
        this.arenaName = arenaName;
        this.spawnPointOne = spawnPointOne;
        this.spawnPointTwo = spawnPointTwo;
        this.active = false;
    }

    @Override
    public String getKey() {
        return this.arenaName;
    }

    @Override
    public void setKey(String name) {
        this.arenaName = name;
    }
}
