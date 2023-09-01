package net.crankedpvp.conquests.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.conquests.ConquestsPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CustomItemUtils;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("conquest")
@Alias({"conquests", "conq", "cq"})
public class ConquestCommand extends CommandBase {

    private final ConquestsPlugin plugin;
    public ConquestCommand(ConquestsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        this.plugin.getConquestInventory().getUI().open(player);
    }

    @SubCommand("start")
    @Permission("cranked.admin")
    public void startCommand(final CommandSender commandSender) {
        this.plugin.getConquestManager().start();
        commandSender.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "You have forcefully started a conquest event"));

        for(Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendMessage("");
            onlinePlayer.sendMessage(CC.translate("&d&lCranked Conquest"));
            onlinePlayer.sendMessage(CC.translate("&fNow Active"));
        }
    }

    @SubCommand("edit")
    @Alias("editor")
    @Permission("cranked.admin")
    public void editCommand(final Player player) {
        if(InventoryUtils.hasAvailableSlot(player)) {
            final ItemBuilder itemBuilder = new ItemBuilder(Material.CHEST, "&d&lConquest Location Setter",
                    "&7Place this chest down at the",
                    "&7locations that you want the",
                    "&7conquest events to spawn at");
            final ItemStack itemStack = CustomItemUtils.setCrankedCustomItem(itemBuilder.colorize().build(), "conquestLocationSetter");
            player.getInventory().addItem(itemStack);
            player.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "&7Received a conquest location setter"));
            SoundUtils.tryPlaySuccessSound(player);
        }
    }

    @SubCommand("stop")
    @Permission("cranked.admin")
    public void stopCommand(final CommandSender commandSender) {
        this.plugin.getConquestManager().stop();
        commandSender.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "You have forcefully stopped the ongoing conquest event"));
    }

    @SubCommand("debug")
    @Permission("cranked.admin")
    public void debugCommand(final CommandSender commandSender) {
        if(this.plugin.getConquestManager().isActive()) {
            this.plugin.getConquestManager().stop();
            commandSender.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "You have forcefully stopped the ongoing conquest event"));
        }
        this.plugin.getConquestManager().debugAndRemoveConquestChests();
        commandSender.sendMessage(CC.translate(ConquestsPlugin.PREFIX + "You have debugged all conquest chests"));
    }

}
