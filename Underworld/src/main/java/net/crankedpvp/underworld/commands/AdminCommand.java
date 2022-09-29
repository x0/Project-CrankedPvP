package net.crankedpvp.underworld.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.inventories.players.UnderworldLevelsUI;
import net.crankedpvp.underworld.inventories.wavespawner.WaveSpawnerSettingsUI;
import net.crankedpvp.underworld.items.WaveSpawnerItem;
import net.crankedpvp.underworld.struct.levels.*;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerManager;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.Set;

@Command("cu")
public class AdminCommand extends CommandBase {

    private final WaveSpawnerManager waveSpawnerManager;
    private final UnderworldLevelManager underworldLevelManager;
    private final UnderworldPlayerManager underworldPlayerManager;

    public AdminCommand(UnderworldPlugin plugin) {
        this.waveSpawnerManager = plugin.getWaveSpawnerManager();
        this.underworldLevelManager = plugin.getUnderworldLevelManager();
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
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

    @SubCommand("ilevel")
    public void onLevelItemCreateCommand(Player player, Integer level) {
        if (ItemUtils.isAirOrNull(player.getItemInHand())) {
            player.sendMessage(CC.Red + "You need an item in your hand to execute this command");
            return;
        }

        this.underworldLevelManager.getFromCache(level).getReward().addItemOnClaim(player.getItemInHand());
    }

    @SubCommand("clevel")
    public void onLevelCommandCreateCommand(Player player, Integer level, String command, String name) {
        command = command.replace("-", " ");
        name = name.replace("-", " ");

        this.underworldLevelManager.getFromCache(level).getReward().addCommandOnClaim(command, name);
    }

    @SubCommand("level")
    public void onLevelGuiOpenCommand(Player player) {
        UnderworldLevelsUI underworldLevelsUI = new UnderworldLevelsUI(player);
        underworldLevelsUI.getLevelsUI().open(player);
    }

    @SubCommand("setlevel")
    public void onSetLevelCommand(Player player, Integer level) {
        UnderworldPlayer underworldPlayer = this.underworldPlayerManager.getFromCache(player.getUniqueId());
        underworldPlayer.setLevel(level);
    }

    @SubCommand("debug")
    public void debug(Player player) {
        Location location = player.getTargetBlock((Set<Material>) null, 5).getLocation();
        if (!this.waveSpawnerManager.containsKey(location)) return;

        WaveSpawner waveSpawner = this.waveSpawnerManager.getFromCache(location);

        System.out.println(waveSpawner);
    }

}
