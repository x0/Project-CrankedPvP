package net.crankedpvp.voyages.struct;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerInventoryContents;
import org.bukkit.entity.Player;

import java.util.UUID;

@Getter
public class VoyagePlayer {

    private final Player player;
    private final PlayerInventoryContents playerInventoryContents;

    public VoyagePlayer(final Player player) {
        this.player = player;
        this.playerInventoryContents = new PlayerInventoryContents(player.getInventory().getContents().clone(), player.getInventory().getArmorContents().clone());
    }

    public void sendMessage(String text) {
        this.player.sendMessage(CC.translate(text));
    }

    public UUID getUUID() {
        return this.player.getUniqueId();
    }
}
