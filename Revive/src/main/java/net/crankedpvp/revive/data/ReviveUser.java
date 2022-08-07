package net.crankedpvp.revive.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class ReviveUser implements KeyToSave {
    private UUID uuid;
    private final List<ReviveLog> reviveLogs;

    public ReviveUser(UUID uuid) {
        this.uuid = uuid;
        reviveLogs = new ArrayList<>();
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
    }

    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String key) {
        this.uuid = UUID.fromString(key);
    }
}
