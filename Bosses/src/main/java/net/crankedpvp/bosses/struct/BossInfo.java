package net.crankedpvp.bosses.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@AllArgsConstructor
public class BossInfo {

    @Getter
    private final Boss boss;
    @Getter
    private final LivingEntity livingEntity;
    private final HashMap<UUID, Double> damageDealtToBossByPlayers = new HashMap<>();

    public void updatePlayerDamage(Player player, double damage) {
        this.damageDealtToBossByPlayers.put(player.getUniqueId(), damage + this.getDamageDealtByPlayer(player));
    }

    public double getDamageDealtByPlayer(Player player) {
        return this.damageDealtToBossByPlayers.getOrDefault(player.getUniqueId(), 0.0);
    }

    public List<Player> getTop3HighestDamage() {
        return this.damageDealtToBossByPlayers.entrySet().stream()
                .sorted(Map.Entry.<UUID, Double>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Bukkit::getPlayer)
                .collect(Collectors.toList());
    }

    public Player getHighestDamage() {
        return this.damageDealtToBossByPlayers.entrySet().stream()
                .sorted(Map.Entry.<UUID, Double>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .map(Bukkit::getPlayer)
                .findFirst()
                .orElse(null)
                ;
    }
}
