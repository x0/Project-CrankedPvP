package net.crankedpvp.underworld.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.item.GlobalBoosterBuilder;
import net.crankedpvp.underworld.eventmanager.item.PersonalBoosterBuilder;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.eventmanager.struct.GlobalUnderworldEvent;
import net.crankedpvp.underworld.inventories.players.UnderworldUI;
import net.crankedpvp.underworld.struct.items.TreasureItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
        this.plugin.updateUnderworldWarpLocations();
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
        GlobalUnderworldEvent underworldEvent = new GlobalUnderworldEvent(eventType, multiplier);
        underworldEvent.start();
        this.plugin.getGlobalEventManager().sendNewEventMessage(underworldEvent, new ArrayList<>(Bukkit.getOnlinePlayers()), commandSender.getName());
    }

    @SubCommand("gbooster")
    @Permission("cranked.admin")
    @WrongUsage("&c/uw gbooster <player> <event> <multiplier> [duration]")
    public void gboosterCommand(final CommandSender commandSender, @Completion("#players") final Player player, @Completion("#enum") final EventType eventType, final Double multiplier, @Optional String duration) {
        if(duration == null) duration = "1h";
        int secondsOfDuration = this.convertToSeconds(duration);
        GlobalBoosterBuilder globalBoosterBuilder = new GlobalBoosterBuilder(player, eventType, multiplier, secondsOfDuration);
        player.getInventory().addItem(globalBoosterBuilder.build());
    }

    @SubCommand("pbooster")
    @Permission("cranked.admin")
    @WrongUsage("&c/uw pbooster <player> <event> <multiplier> [duration]")
    public void pboosterCommand(final CommandSender commandSender, @Completion("#players") final Player player, @Completion("#enum") final EventType eventType, final Double multiplier, @Optional String duration) {
        if(duration == null) duration = "1h";
        int secondsOfDuration = this.convertToSeconds(duration);
        PersonalBoosterBuilder personalBoosterBuilder = new PersonalBoosterBuilder(player, eventType, multiplier, secondsOfDuration);
        player.getInventory().addItem(personalBoosterBuilder.build());
    }

    @SubCommand("deleteevent")
    @Permission("cranked.admin")
    public void deleteEventCommand(final CommandSender commandSender, @Completion("#enum") final EventType eventType) {
        List<GlobalUnderworldEvent> eventsToRemove = new ArrayList<>();
        for(GlobalUnderworldEvent activeEvent : this.plugin.getGlobalEventManager().getActiveEvents()) {
            if(activeEvent.getEventType() == eventType) eventsToRemove.add(activeEvent);
        }
        for(GlobalUnderworldEvent underworldEvent : eventsToRemove) {
            this.plugin.getGlobalEventManager().removeEvent(underworldEvent);
        }
    }

    @SubCommand("events")
    public void eventsCommand(final CommandSender commandSender) {
        if(commandSender instanceof Player) {
            Player sender = (Player)commandSender;
            this.plugin.getGlobalEventManager().sendAllEventsMessage(Collections.singletonList(sender));
            if(this.plugin.getPlayerEventManager().hasAnyEventActive(sender)) {
                this.plugin.getPlayerEventManager().remindActiveEvents(sender);
            }
            return;
        }

        List<Player> players = new ArrayList<>(Bukkit.getOnlinePlayers());
        this.plugin.getGlobalEventManager().sendAllEventsMessage(players);

        for(Player player : players) {
            if(this.plugin.getPlayerEventManager().hasAnyEventActive(player)) {
                this.plugin.getPlayerEventManager().remindActiveEvents(player);
            }
        }
    }


    private int convertToSeconds(String duration) {
        int seconds = 0;

        int value = Integer.parseInt(duration.substring(0, duration.length() - 1)); // Extract numeric value
        char unit = duration.charAt(duration.length() - 1); // Extract unit character

        switch (unit) {
            case 's':
                seconds = value;
                break;
            case 'm':
                seconds = value * 60;
                break;
            case 'h':
                seconds = value * 3600;
                break;
            case 'd':
                seconds = value * 86400;
                break;
            default:
                System.out.println("Invalid unit.");
        }

        return seconds;
    }
}
