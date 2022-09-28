package net.crankedpvp.underworld.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.inventories.wavespawner.WaveSpawnerSettingsUI;
import net.crankedpvp.underworld.items.WaveSpawnerItem;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerManager;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Set;

@Command("cu")
public class AdminCommand extends CommandBase {

    private final WaveSpawnerManager waveSpawnerManager;

    public AdminCommand(UnderworldPlugin plugin) {
        this.waveSpawnerManager = plugin.getWaveSpawnerManager();
    }

    @Default
    public void onCommand(CommandSender sender) {

    }

    @SubCommand("item")
    public void onWaveSpawnerPlacerCommand(CommandSender sender, @Optional Player player) {
        if (player != null) {
            PlayerUtils.giveOrDropProtectedItem(player, WaveSpawnerItem.getWaveSpawnerItem(), 10);
            return;
        }

        if (sender instanceof Player) {
            PlayerUtils.giveOrDropProtectedItem(((Player) sender), WaveSpawnerItem.getWaveSpawnerItem(), 10);
        }
    }

    @SubCommand("edit")
    public void onWaveSpawnerEditCommand(Player player) {
        Location location = player.getTargetBlock((Set<Material>) null, 5).getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);

        WaveSpawnerSettingsUI waveSpawnerSettingsUI = new WaveSpawnerSettingsUI(player, location, waveSpawner);

        waveSpawnerSettingsUI.getWaveSpawnerInventory().open(player);
    }

    @SubCommand("remove")
    public void onWaveSpawnerRemoveCommand(Player player) {
        Location location = player.getTargetBlock((Set<Material>) null, 5).getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        this.waveSpawnerManager.removeWaveSpawner(location);
    }

    @SubCommand("debug")
    public void debug(Player player) {
        Location location = player.getTargetBlock((Set<Material>) null, 5).getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);

        System.out.println(waveSpawner);
    }

}
