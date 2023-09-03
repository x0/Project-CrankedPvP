package net.crankedpvp.pvptop.data;

import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.pvptop.PvPTopAPI;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

@Getter @Setter
public class FactionData implements NewKeyToSave<String> {

    public enum Points {
        KOTH_CAPTURE(50),
        WARP_KOTH_CAPTURE(75),
        KILL(1),
        DEATH(1),
        STRONHOLD_CONTROL(15),
        DEADMANS_CHEST(100),
        CERBERUS_KILLED(150),
        CITADEL_CAPTURE(1000),
        ;

        @Getter
        private final int points;
        Points(int points) {
            this.points = points;
        }
    }

    /*
    public final static transient int KOTH_CAPTURE_POINTS = 50;
    public final static transient int WARP_KOTH_CAPTURE_POINTS = 75;
    public final static transient int KILL_POINTS = 1;
    public final static transient int DEATH_POINTS = 1;
    public final static transient int STRONGHOLD_HOLD_POINTS = 15;
    public final static transient int DEADMANS_CHEST_POINTS = 100;
    public final static transient int CITADEL_CAPTURE_POINTS = 1000;
    public final static transient int CERBERUS_KILLED = 150;


     */
    private String factionId;
    private int kills;
    private int deaths;
    private int kothsCaptured;
    private int warpKothsCaptured;
    private int strongholdHeld;
    private int deadmansChestCaptured;
    private int citadelsCaptured;
    private int cerberusKilled;

    public void addCerberusKilled() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = Points.CERBERUS_KILLED.getPoints() > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + Points.CERBERUS_KILLED.getPoints() + " &7faction " + plural + " due to " + "&9&lCerberus Killed"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.cerberusKilled += 1;
    }

    public void addKothCapture() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = Points.KOTH_CAPTURE.getPoints() > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + Points.KOTH_CAPTURE.getPoints() + " &7faction " + plural + " due to " + "&d&lKoth Capture"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.kothsCaptured += 1;
    }

    public void addWarpKothCapture() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = Points.WARP_KOTH_CAPTURE.getPoints() > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + Points.WARP_KOTH_CAPTURE.getPoints() + " &7faction " + plural + " due to " + "&6&lWarp Koth Capture"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.warpKothsCaptured += 1;
    }

    public void addCitadelCapture() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = Points.CITADEL_CAPTURE.getPoints() > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + Points.CITADEL_CAPTURE.getPoints() + " &7faction " + plural + " due to " + "&e&lCitadel Capture"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.citadelsCaptured += 1;
    }

    public void addStrongholdHold() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = Points.STRONHOLD_CONTROL.getPoints() > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + Points.STRONHOLD_CONTROL.getPoints() + " &7faction " + plural + " due to " + "&4&lStronghold Hold"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.strongholdHeld += 1;
    }

    public void addPlayerKill() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = Points.KILL.getPoints() > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + Points.KILL.getPoints() + " &7faction " + plural + " due to " + "&a&lEnemy Kill"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.kills += 1;
    }

    public void addPlayerDeath() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = Points.DEATH.getPoints() > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has lost &c" + Points.DEATH.getPoints() + " &7faction " + plural + " due to " + "&c&lMember Death"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LAVA_POP, 1.0f, 1.0f);
        }
        this.deaths += 1;
    }

    public void addDeadMansChestCapture() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = Points.DEADMANS_CHEST.getPoints() > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + Points.DEADMANS_CHEST.getPoints() + " &7faction " + plural + " due to " + "&d&lDead Mans Chest Capture"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.deadmansChestCaptured += 1;
    }

    public int calculateAllPoints() {
        return (kills + kothsCaptured + strongholdHeld + deadmansChestCaptured + warpKothsCaptured + cerberusKilled + citadelsCaptured) - deaths;
    }

    public FactionData(String factionId) {
        this.factionId = factionId;
        this.kothsCaptured = 0;
        this.kills = 0;
        this.deaths = 0;
        this.deadmansChestCaptured = 0;
        this.warpKothsCaptured = 0;
        this.cerberusKilled = 0;
        this.citadelsCaptured = 0;
    }

    @Override
    public String getKey() {
        return this.factionId;
    }

    @Override
    public void setKey(String string) {
        this.factionId = string;
    }
}
