package net.crankedpvp.crankedcore.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.util.UUID;

@Getter
@Setter
public class CrankedUser implements KeyToSave {
    private ChatColor chatColor;
    private boolean isLootTableMessageEnabled;
    private boolean factionLandTitleEnabled;
    private boolean killTitleEnabled;
    private boolean isCombatTagTimerEnabled;
    private UUID uuid;


    public CrankedUser(UUID uuid) {
        this.chatColor = ChatColor.WHITE;
        this.uuid = uuid;
    }


    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String s) {
        this.uuid = UUID.fromString(s);
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
    }

}
