package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.SortUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.text.DecimalFormat;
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
        if(!(commandSender instanceof Player)) return;
        Player player = (Player)commandSender;

        Map<Player, Double> nearbyPlayers = new HashMap<>();
        player.getNearbyEntities(200, 200, 200)
                .stream()
                .filter(entity -> entity instanceof Player)
                .map(entity -> (Player)entity)
                .forEach(nearbyPlayer -> nearbyPlayers.put(nearbyPlayer, player.getLocation().distance(nearbyPlayer.getLocation())));

        Map<Player, Double> effectiveFinalNearbyPlayers = SortUtils.sort(nearbyPlayers);
        System.out.println(effectiveFinalNearbyPlayers.size());
        if(effectiveFinalNearbyPlayers.size() > 20) return;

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
        if(entry.getValue() < 150) color = "&e";
        if(entry.getValue() < 100) color = "&c";
        if(entry.getValue() < 50) color = "&4";
        String distance = "&f(" + color + NumberUtils.formatNum(entry.getValue()) + "m&f)";
        return name + distance;
    }
}
