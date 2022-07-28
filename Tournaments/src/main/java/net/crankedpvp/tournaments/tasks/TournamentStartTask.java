package net.crankedpvp.tournaments.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.Clickable;
import net.crankedpvp.tournaments.CrankedTournaments;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class TournamentStartTask extends BukkitRunnable {

    private final CrankedTournaments plugin;
    private int seconds;

    public TournamentStartTask(CrankedTournaments plugin) {
        this.plugin = plugin;
        if(!plugin.getTournamentManager().isActive()) {
            return;
        }
        this.seconds = 31;
        this.runTaskTimer(plugin, 20L * 2, 20L);
    }

    @Override
    public void run() {
        this.seconds--;
        if(this.seconds == 0) {

            if(plugin.getTournamentManager().getTournamentParticipants().size() == 0) {
                plugin.getTournamentManager().getTournamentParticipants().clear();
                plugin.getTournamentManager().getTeamQueue().clear();
                plugin.getTournamentManager().setActive(false);
                plugin.getTournamentManager().setJoinable(false);
                Bukkit.broadcastMessage(CC.translate("&cThe ongoing tournament event has been forcefully ended"));
                return;
            }

            plugin.getTournamentManager().setupQueue();
            plugin.getTournamentManager().setJoinable(false);

            Bukkit.broadcastMessage("");
            Bukkit.broadcastMessage(CC.translate("&c&lCranked Tournaments &f(" + this.plugin.getTournamentManager().getTournamentType().getFixedString() + " Tournament)"));
            Bukkit.broadcastMessage(CC.translate("&7&oThe tournament event is now starting..."));
            Bukkit.broadcastMessage(CC.translate("&7&oMay the best Astronaut win :D"));
            Bukkit.broadcastMessage("");
            Bukkit.broadcastMessage(CC.translate("&cTournament entry has now &c&nCLOSED"));
            Bukkit.broadcastMessage("");


            this.plugin.getTournamentManager().putNextPlayersInArenas();

            return;
        }

        if(this.seconds == 60 || this.seconds == 30 || this.seconds == 15 || this.seconds == 10 || (this.seconds <= 5 && this.seconds > 0)) {

            for(Player player : Bukkit.getOnlinePlayers()) {
                sendJSONMessage(player);
            }

        }
    }


    private String getFormattedTime(int seconds) {
        int minutes = seconds/60;
        seconds %= 60;
        StringBuilder builder = new StringBuilder();
        if(minutes > 0) {
            builder.append(minutes).append("m, ");
        }
        if(seconds > 0 || seconds == 0) {
            builder.append(seconds).append("s, ");
        }
        return builder.substring(0, builder.toString().lastIndexOf(","));
    }

    private void sendJSONMessage(Player player) {
        player.sendMessage("");
        player.sendMessage(CC.translate("&c&lCranked Tournaments &f(" + this.plugin.getTournamentManager().getTournamentType().getFixedString() + " Tournament)"));
        player.sendMessage(CC.translate("&7&oTournaments are special events where players"));
        player.sendMessage(CC.translate("&7&ofight eachother until only one player remains"));
        player.sendMessage("");
        Clickable clickable = new Clickable("&7Click &nhere&r &7to join the tournament", "&7&oClick to join tournament", "/tournament join");
        clickable.sendToPlayer(player);
        player.sendMessage("");
        player.sendMessage(CC.translate("&cTournament entry will close in &f" + getFormattedTime(this.seconds)));
        player.sendMessage("");
    }
}
