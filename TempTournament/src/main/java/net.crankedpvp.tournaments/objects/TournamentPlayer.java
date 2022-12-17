package net.crankedpvp.tournaments.objects;


import lombok.Getter;
import lombok.Setter;

import net.crankedpvp.storageutils.utils.KeyToSave;
import net.crankedpvp.tournaments.CrankedTournaments;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

@Getter
@Setter
public class TournamentPlayer implements KeyToSave {

    private UUID uuid;
    private int kills;
    private int deaths;
    private int tournamenWins;
    private int tournamenLosses;


    private boolean inTournament;

    private transient final ItemStack helmet;
    private transient final ItemStack chestplate;
    private transient final ItemStack leggings;
    private transient final ItemStack boots;
    private transient final ItemStack sword;


    public TournamentPlayer(UUID uuid) {
        this.uuid = uuid;

        this.inTournament = false;
        this.helmet = getHelmet();
        this.chestplate = getChestplate();
        this.leggings = getLeggings();
        this.boots = getBoots();
        this.sword = getSword();

    }


    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
    }


    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String s) {
        this.uuid = UUID.fromString(s);
    }


    public void leaveTournament() {
        if (inTournament) {
            if (CrankedTournaments.instance.getTournamentManager().getPlayerQueue().contains(this)) {
                CrankedTournaments.instance.getTournamentManager().getPlayerQueue().removeFromQueue(this);
            }
            CrankedTournaments.instance.getTournamentManager().getTournamentParticipants().remove(this);
            this.inTournament = false;
        }
    }

    public void increaseKills() {
        this.kills +=1;
    }

    public void increaseDeaths() {
        this.deaths +=1;
    }

    public void increaseWins() {
        this.tournamenWins +=1;
    }

    public void increaseLosses() {
        this.tournamenLosses +=1;
    }
    public String getKDR() {
        double kdr;
        if (deaths == 0) {
            kdr = kills;
        } else {
            kdr = (double) kills / deaths;
        }
        return String.format("%.1f", kdr);
    }

    public String getWLRatio() {
        double kdr;
        if (tournamenWins == 0) {
            kdr = tournamenWins;
        } else {
            kdr = (double) tournamenWins / tournamenLosses;
        }
        return String.format("%.1f", kdr);
    }




}

