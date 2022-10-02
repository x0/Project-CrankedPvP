package net.crankedpvp.envoys.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CosmicDataUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.envoys.EnvoyPlugin;
import net.crankedpvp.envoys.struct.EnvoyManager;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Objects;

@Command("aenvoy")
public class AdminEnvoyCommand extends CommandBase {

    private final EnvoyPlugin plugin;
    public AdminEnvoyCommand(EnvoyPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(CommandSender commandSender) {
        sendHelpMessage(commandSender);
    }

    @SubCommand("setup")
    @Permission("cranked.admin")
    public void setupCommand(final CommandSender commandSender) {
        if(!(commandSender instanceof Player)) {
            commandSender.sendMessage(CC.translate("&cYou must be a player to execute this command"));
            return;
        }

        final Player player = ((Player) commandSender);
        final ItemBuilder itemBuilder = new ItemBuilder(Material.CHEST, "&b&lEnvoy Setup Chest",
                "&7Place this down to set the blocks placed",
                "&7location to a envoy location");
        player.getInventory().addItem(CosmicDataUtils.addStringWithCosmicData(itemBuilder.colorize().build(), "envoySetupChest"));
        player.sendMessage(CC.translate("&aYou have been given a crate to edit crate locations"));
    }

    @SubCommand("forcestart")
    @Permission("cranked.admin")
    public void forceStartCommand(final CommandSender commandSender) {
        if(this.plugin.getEnvoyManager().isActive()) {
            commandSender.sendMessage(CC.translate(EnvoyManager.prefix + "&cThere is already an active envoy event"));
            SoundUtils.tryPlayErrorSound(commandSender);
            return;
        }

        this.plugin.getEnvoyManager().setActive(true);
        this.plugin.getServer().getOnlinePlayers()
                .stream()
                .filter(Objects::nonNull) //TODO filter people with envoy messages enabled
                .forEach(player -> player.sendMessage(CC.translate(EnvoyManager.prefix + "&aAn envoy event has just started")));
        this.plugin.getEnvoyManager().startEnvoyEvent();
    }

    @SubCommand("forceend")
    @Permission("cranked.admin")
    public void forceEndCommand(final CommandSender commandSender) {
        if(!this.plugin.getEnvoyManager().isActive()) {
            commandSender.sendMessage(CC.translate(EnvoyManager.prefix + "&cThere is no ongoing envoy event"));
            SoundUtils.tryPlayErrorSound(commandSender);
            return;
        }

        this.plugin.getEnvoyManager().setActive(false);
        this.plugin.getServer().getOnlinePlayers()
                .stream()
                .filter(Objects::nonNull) //TODO filter people with envoy messages enabled
                .forEach(player -> player.sendMessage(CC.translate(EnvoyManager.prefix + "&cThe envoy event has ended")));
        this.plugin.getEnvoyManager().endEnvoyEvent();
    }



    private void sendHelpMessage(CommandSender commandSender) {
        commandSender.sendMessage("/aenvoy forceend");
        commandSender.sendMessage("/aenvoy forcestart");
        commandSender.sendMessage("/aenvoy setup");
    }
}
