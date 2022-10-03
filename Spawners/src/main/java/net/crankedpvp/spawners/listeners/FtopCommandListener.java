package net.crankedpvp.spawners.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.ftop.FactionData;
import net.crankedpvp.spawners.struct.ftop.FactionsTopManager;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.Map;

public class FtopCommandListener implements Listener {

    private final FactionsTopManager factionsTopManager;

    public FtopCommandListener(SpawnerPlugin plugin) {
        this.factionsTopManager = plugin.getFactionsTopManager();
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onFactionCommand(final PlayerCommandPreprocessEvent event) {
        final String cmd = event.getMessage().toLowerCase();
        Player player = event.getPlayer();
        if (cmd.startsWith("/f top")) {
            event.setCancelled(true);
            int page;
            try {
                page = Integer.parseInt(cmd.replace("/f top ", ""));
                if (page > 5) {
                    page = 5;
                }
            } catch (NumberFormatException e) {
                page = 1;
            }

            player.sendMessage("");
            player.sendMessage(CC.RedB + "Top Factions (" + CC.WhiteB + page + CC.Red + "/" + CC.WhiteB + "5" + CC.RedB + ")");
            int pos = 1;
            int from = (page - 1) * 9;
            int to = (page - 1) * 9 + 9;
            Map<Integer, FactionData> data = this.factionsTopManager.getTopFactions(from, to);
            for (int x = from; x < to; x++) {
                if (data.containsKey(x)) {
                    FactionData faction = data.get(x);
                    TextComponent msg = new TextComponent(CC.RedB + pos + ". " + CC.Red + faction.getFaction().getTag() + CC.Red + " - " + CC.WhiteB + "$" + NumberUtils.formatMoney(faction.getSpawnerValue()));
                    String builder = CC.RedB + CC.Underline + faction.getFaction().getTag() + "\n\n" +
                            CC.White + "Member Wealth: " + CC.Red + "$" + NumberUtils.formatMoney(faction.getMemberValue()) + "\n" +
                            CC.White + "Spawner Value: " + CC.Red + "$" + NumberUtils.formatMoney(faction.getSpawnerValue()) + "\n" +
                            CC.White + "Spawners: " + CC.Red + faction.getSpawnerCount() + "\n" +
                            CC.White + "Stacked Spawners: " + CC.Red + faction
                            .getStackedSpawnerCount() +
                            "\n" +
                            CC.White + "Richest Member:\n" +
                            " " + CC.Red + faction.getRichestPlayer() + ": $" + NumberUtils.formatMoney(faction.getRichestPlayerBalance());
                    msg.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (new ComponentBuilder(builder)).create()));
                    player.sendMessage(msg);
                    pos++;
                }
            }
            player.sendMessage("");

        }
    }
}
