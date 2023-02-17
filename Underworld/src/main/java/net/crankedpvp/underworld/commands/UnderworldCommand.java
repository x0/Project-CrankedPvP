package net.crankedpvp.underworld.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.eventmanager.struct.UnderworldEvent;
import net.crankedpvp.underworld.inventories.players.UnderworldUI;
import net.crankedpvp.underworld.struct.items.TreasureItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

@Command("underworld")
@Alias({"uw", "underw", "worldunder", "expedition", "expeditions"})
public class UnderworldCommand extends CommandBase {

    private static DecimalFormat format = new DecimalFormat("##.00");

    private final UnderworldPlugin plugin;
    public UnderworldCommand(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        UnderworldUI underworldUI = new UnderworldUI(player);
        underworldUI.getUnderworldInventory().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(final CommandSender sender) {
        sender.sendMessage(CC.translate("&aReloading the shit... be patient..."));
        this.plugin.getConfigManager().reloadFiles();
        this.plugin.getUnderworldGearManager().reloadPricesAndTypes();
        sender.sendMessage(CC.translate("&aReloaded"));
    }

    @SubCommand("treasurebag")
    @Permission("cranked.admin")
    public void treasureBagCommand(final Player sender, @Completion("#players") final Player player, @Completion("#range:1-6") @Optional Integer tier) {
        if(tier == null) tier = 1;
        TreasureItemBuilder treasureItemBuilder = new TreasureItemBuilder(tier);
        player.getInventory().addItem(treasureItemBuilder.build());
        sender.sendMessage(CC.translate("&aGiven treasure bag to " + player.getName()));
        player.sendMessage(CC.translate("&aReceived treasure bag from " + sender.getName()));
    }

    @SubCommand("event")
    @Permission("cranked.admin")
    public void eventCommand(final CommandSender commandSender, @Completion("#enum") final EventType eventType, @Optional Double multiplier) {
        if(multiplier == null) multiplier = 1.01;
        UnderworldEvent underworldEvent = new UnderworldEvent(eventType, multiplier);
        underworldEvent.start();
        this.plugin.getEventManager().sendNewEventMessage(underworldEvent, new ArrayList<>(Bukkit.getOnlinePlayers()), commandSender.getName());
    }

    @SubCommand("deleteevent")
    @Permission("cranked.admin")
    public void deleteEventCommand(final CommandSender commandSender, @Completion("#enum") final EventType eventType) {
        for(UnderworldEvent activeEvent : this.plugin.getEventManager().getActiveEvents()) {
            if(activeEvent.getEventType() == eventType) this.plugin.getEventManager().removeEvent(activeEvent);
        }
    }

    @SubCommand("events")
    public void eventsCommand(final CommandSender commandSender) {
        if(commandSender instanceof Player) {
            this.plugin.getEventManager().sendAllEventsMessage(Collections.singletonList((Player) commandSender));
            return;
        }
        this.plugin.getEventManager().sendAllEventsMessage(new ArrayList<>(Bukkit.getOnlinePlayers()));
    }
}
