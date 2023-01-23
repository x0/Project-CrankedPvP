// =============================================== //
// Recompile disabled. Please run Recaf with a JDK //
// =============================================== //

// Decompiled with: CFR 0.152
// Class Version: 8
package net.crankedpvp.rps.listeners;

import com.google.common.collect.Maps;
import net.crankedpvp.rps.RPSPlugin;
import net.crankedpvp.rps.players.PlayerData;
import net.crankedpvp.rps.players.wages.InventoryEnum;
import net.crankedpvp.rps.players.wages.RPS;
import net.crankedpvp.rps.utilities.MessagesX;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class ChooseEvents
        implements Listener {
    private final RPSPlugin core;
    public static HashMap<File, BufferedWriter> writers = new HashMap();

    public ChooseEvents(RPSPlugin core) {
        this.core = core;
    }

    public BufferedWriter getBufferedWriter(File f) {
        try {
            if (writers.containsKey(f)) {
                return writers.get(f);
            }
            BufferedWriter returns = new BufferedWriter(new FileWriter(f, true));
            writers.put(f, returns);
            return returns;
        }
        catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void logToFile(File f, String message) {
        try {
            if (!f.exists()) {
                f.getParentFile().mkdirs();
                f.createNewFile();
            }
            BufferedWriter br = this.getBufferedWriter(f);
            br.write(message);
            br.flush();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @EventHandler
    private void onClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) {
            return;
        }
        Player player = (Player) e.getWhoClicked();
        PlayerData data = this.core.getPlayerDataManager().getData(player);
        Inventory inv = e.getInventory();
        if (data.getInventoryEnum() != InventoryEnum.RPS_CHOOSE_GUI || !inv.equals(data.getInventory())) {
            return;
        }
        e.setCancelled(true);
        switch (e.getRawSlot()) {
            case 2: {
                data.setChooseRps(RPS.ROCK);
                break;
            }
            case 4: {
                data.setChooseRps(RPS.PAPER);
                break;
            }
            case 6: {
                data.setChooseRps(RPS.SCISSORS);
            }
        }
        if (data.getChooseRps() == null) {
            return;
        }
        PlayerData other = data.getChoosePlayer();
        PlayerData winner = this.core.getWageManager().getWinner(other, data);
        HashMap<String, String> map = Maps.newHashMap();
        other.setWageRps(null);
        data.setChooseRps(null);
        double worth = other.getMoney();
        map.put("%money%", NumberFormat.getNumberInstance(Locale.US).format(worth * 2.0));
        other.setMoney(-1L);
        data.setChoosePlayer(null);
        player.closeInventory();
        this.core.getPlayerDataManager().update();
        Set<Player> stream = this.core.getPlayerDataManager().getPlayerData().values().stream().filter(streamData -> streamData.isSendMessage() && streamData.getPlayer().isOnline()).map(streamData -> streamData.getPlayer().getPlayer()).collect(Collectors.toSet());
        if (winner == null) {
            this.core.getVault().getEconomy().depositPlayer(other.getPlayer(), worth);
            map.put("%player_one%", player.getName());
            map.put("%player_two%", other.getName());
            stream.forEach(streamPlayer -> MessagesX.NO_WINNER.msg(streamPlayer, map, false));
            return;
        }
        if (winner == other) {
            other.addWin();
            data.addLose();
            this.core.getVault().getEconomy().depositPlayer(other.getPlayer(), worth * 2.0);
            this.core.getVault().getEconomy().withdrawPlayer(data.getPlayer(), worth);
            map.put("%winner%", winner.getName());
            map.put("%loser%", data.getName());
        } else {
            data.addWin();
            other.addLose();
            this.core.getVault().getEconomy().depositPlayer(data.getPlayer(), worth);
            map.put("%winner%", data.getName());
            map.put("%loser%", other.getName());
        }
        stream.forEach(streamPlayer -> MessagesX.WINNER.msg(streamPlayer, map, false));
    }
}
 