package net.crankedpvp.staritems.commands;

import com.comphenix.protocol.PacketType;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.staritems.listeners.GoldenKnifeListener;
import org.bukkit.entity.Player;

import java.util.UUID;

@Command("goldenknifedeathinventoryview")
public class GoldenKnifeInventoryViewCommand extends CommandBase {

    @Default
    public void openInventory(final Player sender, String uuid) {
        UUID playerUUID = UUID.fromString(uuid);
        if(!GoldenKnifeListener.inventories.containsKey(playerUUID)) return;
        GoldenKnifeListener.inventories.get(playerUUID).getGui().open(sender);
    }

}
