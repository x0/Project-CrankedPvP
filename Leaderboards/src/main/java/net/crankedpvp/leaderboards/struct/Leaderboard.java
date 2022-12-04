package net.crankedpvp.leaderboards.struct;

import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.event.Listener;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

@Getter
public class Leaderboard implements Listener {

    private final String name;
    private final String primaryColor;
    private final String secondaryColor;
    private final Material material;
    private final Map<UUID, Double> leaderboardRankings;

    public Leaderboard(String name, String primaryColor, String secondaryColor, Material material) {
        this.leaderboardRankings = new HashMap<>();
        this.name = name;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        this.material = material;
    }

    public String getID() { return this.getName().toLowerCase(Locale.ROOT).replace(" ", ""); }


}
