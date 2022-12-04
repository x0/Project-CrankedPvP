package net.crankedpvp.voyages.struct.player;

import lombok.Getter;
import lombok.SneakyThrows;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerInventoryContents;
import org.bukkit.entity.Player;

import java.util.UUID;

@Getter
public class VoyagePlayer {

    private final Player player;

    public VoyagePlayer(final Player player) {
        this.player = player;
    }

    public void sendMessage(String text) {
        this.player.sendMessage(CC.translate(text));
    }

    public UUID getUUID() {
        return this.player.getUniqueId();
    }

}
