package net.crankedpvp.christmas.managers;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

@Getter
@Setter
public class ChristmasPlayer implements KeyToSave {
    private String ip;
    private UUID uuid;
    private boolean hasPurchased;

    public ChristmasPlayer(UUID uuid, String ip) {
        this.uuid = uuid;
        this.ip  = ip;
        this.hasPurchased = false;
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
    }

    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String s) {
        this.uuid = UUID.fromString(s);
    }
}
