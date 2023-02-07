package net.crankedpvp.crankedcore.tasks;

import java.util.*;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class ProxyPatchTask extends BukkitRunnable {

    private int count = 0;

    private List<String> playerNames = Arrays.asList(
            "Haru_s",
            "Xx_Madr1",
            "Charo",
            "jestq",
            "Aywi",
            "1eyn",
            "Clafory",
            "babiw",
            "Eniva",
            "Hushpuppyzac",
            "niaT_T",
            "Keybinded",
            "Encapsulated",
            "Fuddruckers",
            "huric4ne",
            "revclts",
            "sohv",
            "breadmoists",
            "IMakeSkins",
            "PhaserPaul",
            "7kya",
            "Kosted",
            "scoa",
            "waiferthin",
            "DarthVaderJonah",
            "poisonz",
            "revclts",
            "xeyshh",
            "_Caramelii",
            "CosmiKazie",
            "Aloriie",
            "Hurrache",
            "oAnxiety",
            "Bearz_z",
            "xxpz",
            "Clyne",
            "iRafaNove",
            "bbito",
            "intercaetera",
            "babiw",
            "WhyYouReadThis",
            "Blocklist",
            "dumme0504",
            "Aestheitc",
            "babiw",
            "Clafory",
            "CraLey",
            "1eyn",
            "hwurt",
            "Eniva",
            "tomazzzekt",
            "PeteParker",
            "iDqxha_",
            "Dehu",
            "toxci",
            "FULLSENDVINCENT",
            "MissEurope",
            "SebTheRandomOne",
            "babiw",
            "snve",
            "Miilyh__",
            "Genesong",
            "Th3K1ng_",
            "ChristmasJonas",
            "GiackyB",
            "wod1s",
            "WhyYouReadThis"
    );

    public ProxyPatchTask() {
        Collections.shuffle(this.playerNames);
    }

    @Override
    public void run() {
        if(this.count >= this.playerNames.size()-1) this.count = 0;
        String playerName = this.playerNames.get(this.count);
        if(Bukkit.getPlayer(playerName) != null) return;
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "spoof add " + playerName);

    }

    public void end() {
        this.cancel();
        for(String playerName : this.playerNames) {
            if(Bukkit.getPlayer(playerName) == null) continue; // continue if player exists :p
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "spoof remove " + playerName);
        }
    }


}
