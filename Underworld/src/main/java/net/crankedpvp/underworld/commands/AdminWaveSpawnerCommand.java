package net.crankedpvp.underworld.commands;

import com.comphenix.protocol.PacketType;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.inventories.wavespawner.WaveSpawnerSettingsUI;
import net.crankedpvp.underworld.struct.items.TreasureItemBuilder;
import net.crankedpvp.underworld.struct.items.WaveSpawnerItem;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerManager;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Set;

@Command("cus")
@Alias({"cws", "uwspawners", "uws"})
public class AdminWaveSpawnerCommand extends CommandBase {

    private final WaveSpawnerManager waveSpawnerManager;

    public AdminWaveSpawnerCommand(UnderworldPlugin plugin) {
        this.waveSpawnerManager = plugin.getWaveSpawnerManager();
    }

    @Default
    public void onCommand(final CommandSender sender) {

    }

    @SubCommand("item")
    @Permission("cranked.admin")
    public void onWaveSpawnerPlacerCommand(final CommandSender sender, @Optional Player player) {
        if (player != null) {
            PlayerUtils.giveOrDropProtectedItem(player, WaveSpawnerItem.getWaveSpawnerItem(), 10);
            return;
        }

        if (sender instanceof Player) {
            PlayerUtils.giveOrDropProtectedItem(((Player) sender), WaveSpawnerItem.getWaveSpawnerItem(), 10);
        }
    }

    @SubCommand("edit")
    @Permission("cranked.admin")
    public void onWaveSpawnerEditCommand(final Player player) {
        Location location = player.getTargetBlock((Set<Material>) null, 5).getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);

        WaveSpawnerSettingsUI waveSpawnerSettingsUI = new WaveSpawnerSettingsUI(player, location, waveSpawner);

        waveSpawnerSettingsUI.getWaveSpawnerInventory().open(player);
    }

    @SubCommand("remove")
    @Permission("cranked.admin")
    public void onWaveSpawnerRemoveCommand(final Player player) {
        Location location = player.getTargetBlock((Set<Material>) null, 5).getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        this.waveSpawnerManager.removeWaveSpawner(location);
    }

    @SubCommand("debug")
    @Permission("cranked.admin")
    public void debug(final Player player) {
        Location location = player.getTargetBlock((Set<Material>) null, 5).getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);

        System.out.println(waveSpawner);
    }

    @SubCommand("treasurebag")
    @Permission("cranked.admin")
    public void treasureBagCommand(final Player sender, final Player player, final Integer tier) {
        TreasureItemBuilder treasureItemBuilder = new TreasureItemBuilder(tier);
        player.getInventory().addItem(treasureItemBuilder.build());
        sender.sendMessage(CC.translate("&aGiven treasure bag to " + player.getName()));
        player.sendMessage(CC.translate("&aReceived treasure bag from " + sender.getName()));
    }
}
