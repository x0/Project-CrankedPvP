package net.crankedpvp.killcounters.commands;

import de.tr7zw.nbtapi.NBTItem;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.killcounters.KillCounterAPI;
import net.crankedpvp.killcounters.KillCounterPlugin;
import net.crankedpvp.killcounters.file.Language;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;


@Command("killcounter")
@Alias({"astrokillcounter", "savagekillcounter"})
public class KillCounterCommand extends CommandBase {

    private final KillCounterPlugin plugin;
    public KillCounterCommand(KillCounterPlugin plugin) {
        this.plugin = plugin;
    }


    @Default
    @Permission("killcounter.*")
    public void defaultCommand(final CommandSender commandSender) {
        commandSender.sendMessage(CC.translate("&c/killcounter give <player>"));
    }

    @SubCommand("give")
    @Permission("killcounter.*")
    @WrongUsage("&cCranked&fPvP &8| &7Usage: /killcounter give <player>")
    public void giveKillCounter(final CommandSender commandSender, @Completion("#players") Player player) {
        Player sender = (Player) commandSender;
        if(this.plugin.getKillCounterOrbItemStack() == null) return;
        player.getInventory().addItem(this.plugin.getKillCounterOrbItemStack());
        player.sendMessage(CC.translate(Language.KILLCOUNTER_RECEIVED.getValue().replace("%giving%", sender.getName()).replace("%receiving%", player.getName())));
        sender.sendMessage(CC.translate(Language.KILLCOUNTER_GIVEN.getValue().replace("%giving%", sender.getName()).replace("%receiving%", player.getName())));
    }

    @SubCommand("addkills")
    @Permission("killcounter.*")
    @WrongUsage("&cCranked&fPvP &8| &7Usage: /killcounter addkills <amount>")
    public void addKills(final CommandSender commandSender, Integer amount) {
        Player sender = (Player) commandSender;
        ItemStack itemStack = sender.getItemInHand();
        if(itemStack == null) return;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.getBoolean("killCounterApplied")) return;
        if(!nbtItem.hasKey("killCount")) return;
        sender.setItemInHand(KillCounterAPI.incrementKillsOnCounter(sender.getItemInHand(), amount));
        sender.sendMessage(CC.translate(Language.KILLCOUNTER_INCREMENTED.getValue().replace("%amount%", String.valueOf(amount))));
    }

    @SubCommand("removekills")
    @Permission("killcounter.*")
    @WrongUsage("&cCranked&fPvP &8| &7Usage: /killcounter removekills <amount>")
    public void removeKills(final CommandSender commandSender, Integer amount) {
        Player sender = (Player) commandSender;
        ItemStack itemStack = sender.getItemInHand();
        if(itemStack == null) return;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.getBoolean("killCounterApplied")) return;
        if(!nbtItem.hasKey("killCount")) return;
        sender.setItemInHand(KillCounterAPI.removeKillsOnCounter(sender.getItemInHand(), amount));
        sender.sendMessage(CC.translate(Language.KILLCOUNTER_REMOVED.getValue().replace("%amount%", String.valueOf(amount))));
    }

    @SubCommand("deletecounter")
    @Permission("killcounter.*")
    @WrongUsage("&cCranked&fPvP &8| &7Usage: /killcounter deletecounter")
    public void deleteCounter(final CommandSender commandSender) {
        Player sender = (Player) commandSender;
        ItemStack itemStack = sender.getItemInHand();
        if(itemStack == null) return;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.getBoolean("killCounterApplied")) return;
        if(!nbtItem.hasKey("killCount")) return;
        sender.setItemInHand(KillCounterAPI.deleteKillCounterFromItem(sender.getItemInHand()));
        Language.KILLCOUNTER_DELETED.send(sender);
    }

    @SubCommand("reload")
    @Permission("killcounter.*")
    @WrongUsage("&cCranked&fPvP &8| &7Usage: /killcounter reload")
    public void reload(final CommandSender commandSender) {
        Player sender = (Player) commandSender;
        plugin.saveConfig();
        plugin.getFileHandler().load();
        Language.KILLCOUNTER_RELOADED.send(sender);
    }

}
