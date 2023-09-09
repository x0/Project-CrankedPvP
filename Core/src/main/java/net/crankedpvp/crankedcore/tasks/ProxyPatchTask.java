package net.crankedpvp.crankedcore.tasks;

import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.event.server.ServerCommandEvent;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ProxyPatchTask extends BukkitRunnable {

    private int count = 0;

    @Getter
    private List<String> playerNames;

    public ProxyPatchTask() {
        this.playerNames = Arrays.asList(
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
                "RIPMONARCHY",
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
                "aretist",
                "bracken",
                "brackert",
                "dogtamer",
                "balader",
                "koining",
                "plezz",
                "doglover1",
                "apesh1t",

                "sistertoucher",
                "ravagedpvp",
                "slennn",
                "qrack",
                "tantra",
                "cloutexe",
                "MWKD",
                "Punco",
                "NeeeGuh",
                "juicyass",
                "mwkd",
                "meong",
                "fatest",
                "fpsproblems",
                "thebetterpvper",
                "ohzesmypet",

                "americol",
                "brillo",
                "isnipe",
                "Spirtax",
                "Got_Strafed",
                "_OUO",
                "FindMyDad",
                "Heartality",
                "OwenerkoSK",
                "WhippingCream69",
                "Poneyboy",
                "jefferywest",
                "rankcolors",
                "xlukos",
                "folkz",
                "folkz_",
                "josh_420",


                /*
                "revclts",
                "xeyshh",
                "_Caramelii",
                "ASUSRTX2080Ti",
                "SussyShare",
                "TxFo",
                "Mzhy",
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
                "Coucher",
                "TheWatcherr",
                "Relohd",
                "tomarto",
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
                "WhyYouReadThis",
                "Fuddruckers",
                "huric4ne",
                "revclts",
                "breadmoists",
                "IMakeSkins",

                 */
                "PhaserPaul",
                "7kya",
                "Kosted",
                "scoa",
                "waiferthin",
                "DarthVaderJonah",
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
                "Blezzed",
                "doglover123",
                "Slurrs",
                ""


        );
        Collections.shuffle(this.playerNames);
    }

    @Override
    public void run() {
        if(this.count >= this.playerNames.size()-1) this.count = 0;
        String playerName = this.playerNames.get(this.count);
        count++;
        if(Bukkit.getPlayer(playerName) != null) return;
        ServerCommandEvent serverCommandEvent = new ServerCommandEvent(Bukkit.getConsoleSender(), "spoof add " + playerName);
        serverCommandEvent.callEvent();
        //new ServerCommandEvent(Bukkit.getConsoleSender(), "spoof add " + playerName);

    }

    public void end() {
        this.cancel();
        for(String playerName : this.playerNames) {
            if(Bukkit.getPlayer(playerName) == null) continue; // continue if player exists :p
            ServerCommandEvent serverCommandEvent = new ServerCommandEvent(Bukkit.getConsoleSender(), "spoof remove " + playerName);
            serverCommandEvent.callEvent();
        }
    }


}
