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
            player.sendMessage(CC.GoldB + "Top Factions (" + CC.WhiteB + page + CC.Gold + "/" + CC.WhiteB + "5" + CC.Gold + ")");
            int pos = 1;
            int from = (page - 1) * 9;
            int to = (page - 1) * 9 + 9;
            Map<Integer, FactionData> data = this.factionsTopManager.getTopFactions(from, to);
            for (int x = from; x < to; x++) {
                if (data.containsKey(x)) {
                    FactionData faction = data.get(x);
                    TextComponent msg = new TextComponent(CC.GoldB + pos + ". " + CC.Gold + faction.getFaction().getTag() + CC.Gold + " - " + CC.WhiteB + "$" + NumberUtils.formatMoney(faction.getSpawnerValue()));
                    String builder = CC.GoldB + CC.Underline + faction.getFaction().getTag() + "\n\n" +
                            CC.White + "Member Wealth: " + CC.Gold + "$" + NumberUtils.formatMoney(faction.getMemberValue()) + "\n" +
                            CC.White + "Spawner Value: " + CC.Gold + "$" + NumberUtils.formatMoney(faction.getSpawnerValue()) + "\n" +
                            CC.White + "Spawners: " + CC.Gold + faction.getSpawnerCount() + "\n" +
                            CC.White + "Stacked Spawners: " + CC.Gold + faction
                            .getStackedSpawnerCount() +
                            "\n" +
                            CC.White + "Richest Member:\n" +
                            " " + CC.Gold + faction.getRichestPlayer() + ": $" + NumberUtils.formatMoney(faction.getRichestPlayerBalance());
                    msg.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (new ComponentBuilder(builder)).create()));
                    player.sendMessage(msg);
                    pos++;
                }
            }
            player.sendMessage("");

        }
    }
}
