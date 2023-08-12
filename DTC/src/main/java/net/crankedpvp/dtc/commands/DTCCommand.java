package net.crankedpvp.dtc.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.dtc.DTCPlugin;
import net.crankedpvp.dtc.struct.DTCManager;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;


@Command("destroythecore")
@Alias("dtc")
public class DTCCommand extends CommandBase {

    private DTCPlugin plugin;
    public DTCCommand(DTCPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        this.plugin.getDtcInventory().getUI().open(player);
    }

    @SubCommand("save")
    @Permission("cranked.admin")
    public void saveCommand(final CommandSender commandSender) {
        final long current = System.currentTimeMillis();
        this.plugin.saveLocationsToConfig();
        commandSender.sendMessage(CC.translate(DTCManager.prefix + "&7Saved DTC location data in &n" + (System.currentTimeMillis() - current) + "ms"));
        SoundUtils.tryPlaySuccessSound(commandSender);
    }

    @SubCommand("edit")
    @Alias("editor")
    @Permission("cranked.admin")
    public void editCommand(final CommandSender commandSender) {
        if(!(commandSender instanceof Player)) {
            commandSender.sendMessage(CC.translate("&cOnly players can execute this command"));
            return;
        }

        Player player = ((Player)commandSender);
        if(InventoryUtils.hasAvailableSlot(player)) {
            final ItemBuilder itemBuilder = new ItemBuilder(Material.CHEST, "&b&lDTC &8- &fLocation Setter",
                    "&7Place this chest down at the",
                    "&7locations that you want the",
                    "&7dtc events to spawn at");
            final ItemStack itemStack = CustomItemUtils.setCrankedCustomItem(itemBuilder.colorize().build(), "dtcLocationSetter");
            player.getInventory().addItem(itemStack);
            player.sendMessage(CC.translate(DTCManager.prefix + "&7Received a destroy the core location setter"));
            SoundUtils.tryPlaySuccessSound(player);
        }
    }

    @SubCommand("start")
    @Alias({"forcestart", "begin"})
    @Permission("cranked.admin")
    public void startCommand(final CommandSender commandSender) {
        Location location = this.plugin.getDtcManager().startEvent();
        if(location == null) return;
        commandSender.sendMessage(CC.translate(DTCManager.prefix + "&7Successfully started a DTC event at: " + LocationUtils.locationToFancy(location)));
        SoundUtils.tryPlaySuccessSound(commandSender);
    }

    @SubCommand("end")
    @Alias("forceend")
    @Permission("cranked.admin")
    public void endCommand(final CommandSender commandSender) {
        this.plugin.getDtcManager().endEvent();
        commandSender.sendMessage(CC.translate(DTCManager.prefix + "&7Successfully ended the current DTC event"));
        SoundUtils.tryPlaySuccessSound(commandSender);
    }


    @SubCommand("summoner")
    @Permission("cranked.admin")
    public void summonerCommand(final CommandSender commandSender, @Optional @Completion("#players") Player player) {
        if(player == null) player = (Player)commandSender;
        ItemBuilder itemBuilder = new ItemBuilder(Material.TORCH, "&f&ki&r&e✦&f&ki&r &6&lCore Summoner &f&ki&e✦&f&ki&r",
                "&7Right-Click this summoner to",
                "&7forcefully begin a dtc event",
                "",
                "&7The event will not start if",
                "&7another dtc event is ongoing");
        itemBuilder.setGlowing();
        PlayerUtils.giveOrDropProtectedItem(player, CustomItemUtils.setCrankedCustomItem(itemBuilder.colorize().build(), "dtcSummoner"), 15);
    }

}
