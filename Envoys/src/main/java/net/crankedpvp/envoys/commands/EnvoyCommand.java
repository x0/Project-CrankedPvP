package net.crankedpvp.envoys.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.envoys.EnvoyPlugin;
import net.crankedpvp.envoys.inventory.EnvoyInventory;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("envoy")
public class EnvoyCommand extends CommandBase {

    private final EnvoyPlugin plugin;
    public EnvoyCommand(EnvoyPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final CommandSender commandSender) {
        if(commandSender instanceof Player) {
            final Player player = (Player)commandSender;
            final EnvoyInventory envoyInventory = new EnvoyInventory();
            envoyInventory.getUI().open(player);
            player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
        }
    }
}
