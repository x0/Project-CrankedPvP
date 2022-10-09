package net.crankedpvp.dtc.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.dtc.DTCPlugin;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;


@Command("destroythecore")
@Alias("dtc")
public class DTCCommand extends CommandBase {

    private DTCPlugin plugin;
    public DTCCommand(DTCPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final CommandSender commandSender) {

    }

    @SubCommand("save")
    @Permission("cranked.admin")
    public void saveCommand(final CommandSender commandSender) {
        final long current = System.currentTimeMillis();
        this.plugin.saveLocationsToConfig();
        commandSender.sendMessage(CC.translate("&a&l(!) &aSaved DTC location data in &n" + (System.currentTimeMillis() - current) + "ms"));
        SoundUtils.tryPlaySuccessfulSound(commandSender);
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
            player.sendMessage(CC.translate("&a&l(!) &aReceived a DTC location setter"));
            SoundUtils.tryPlaySuccessfulSound(player);
        }
    }

    @SubCommand("start")
    @Alias({"forcestart", "begin"})
    @Permission("cranked.admin")
    public void startCommand(final CommandSender commandSender) {
        final List<Location> locationList = new ArrayList<>(this.plugin.getDtcManager().getLocationList());
        final Location location = locationList.get(ThreadLocalRandom.current().nextInt(locationList.size()));

        if(location.getBlock().getType() == Material.AIR) {

            this.plugin.getDtcManager().setCurrentLocation(location);
            commandSender.sendMessage(CC.translate("&a&l(!) &aSuccessfully started a DTC event at: " + LocationUtils.locationToFancy(location)));
            SoundUtils.tryPlaySuccessfulSound(commandSender);

            this.plugin.getDtcManager().setActive(true);
            this.plugin.getDtcManager().setCurrentLocation(location);
            this.plugin.getDtcManager().setHealth(10);
            location.getBlock().setType(Material.BEACON);

        } else {
            System.out.println("[-] DTC Event force ended due to dtc block obstruction");
        }
    }

    @SubCommand("end")
    @Alias("forceend")
    @Permission("cranked.admin")
    public void endCommand(final CommandSender commandSender) {
        if(this.plugin.getDtcManager().getCurrentLocation() == null) return;
        this.plugin.getDtcManager().setActive(false);
        this.plugin.getDtcManager().setHealth(0);
        this.plugin.getDtcManager().setCurrentLocation(null);
        this.plugin.getDtcManager().getCooldownToHit().clear();

        commandSender.sendMessage(CC.translate("&a&l(!) &aSuccessfully ended the current DTC event"));
        SoundUtils.tryPlaySuccessfulSound(commandSender);
    }

}
