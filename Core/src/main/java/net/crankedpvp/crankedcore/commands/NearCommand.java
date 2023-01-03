package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.SortUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Command("near")
public class NearCommand extends CommandBase {

    private final CrankedCore plugin;

    public NearCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final CommandSender commandSender) {
        if (!(commandSender instanceof Player)) return;
        Player sender = (Player) commandSender;

        Map<Player, Double> nearbyPlayers = new HashMap<>();
        sender.getNearbyEntities(200, 200, 200)
                .stream()
                .filter(entity -> entity instanceof Player)
                .filter(entity -> !CrankedMasksAPI.hasMaskEquipped((Player) entity, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("ghost")))
                .filter(entity -> !entity.hasMetadata("NPC"))
                .map(entity -> (Player) entity)
                .filter(player -> !EssentialsUtils.getEssentials().getUser(player).isVanished())
                .forEach(nearbyPlayer -> nearbyPlayers.put(nearbyPlayer, sender.getLocation().distance(nearbyPlayer.getLocation())));

        Map<Player, Double> effectiveFinalNearbyPlayers = SortUtils.sort(nearbyPlayers);
        if (effectiveFinalNearbyPlayers.size() > 30) {
            Language.NEAR_TOO_MANY_PLAYERS.send(commandSender);
            return;
        }

        List<String> playersAndDistances = effectiveFinalNearbyPlayers
                .entrySet()
                .stream()
                .map(this::getStringByRadius)
                .collect(Collectors.toList());

        Collections.reverse(playersAndDistances);

        String nearbyString = String.join(", ", playersAndDistances);
        commandSender.sendMessage(CC.translate("&c&l(!)&c Nearby Players: " + nearbyString));

    }

    private String getStringByRadius(Map.Entry<Player, Double> entry) {
        String name = "&e" + entry.getKey().getName();
        String color = "&f";
        if (entry.getValue() < 150) color = "&e";
        if (entry.getValue() < 100) color = "&c";
        if (entry.getValue() < 50) color = "&4";
        String distance = "&f(" + color + NumberUtils.formatNum(entry.getValue()) + "m&f)";
        return name + distance;
    }
}
