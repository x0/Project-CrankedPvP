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

    public final static transient int KOTH_CAPTURE_POINTS = 50;
    public final static transient int WARP_KOTH_CAPTURE_POINTS = 75;
    public final static transient int KILL_POINTS = 1;
    public final static transient int DEATH_POINTS = 1;
    public final static transient int STRONGHOLD_HOLD_POINTS = 15;
    public final static transient int DEADMANS_CHEST_POINTS = 100;
    public final static transient int CITADEL_CAPTURE_POINTS = 1000;
    public final static transient int CERBERUS_KILLED = 150;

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
        String plural = CERBERUS_KILLED > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + CERBERUS_KILLED + " &7faction " + plural + " due to " + "&9&lCerberus Killed"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.cerberusKilled += CERBERUS_KILLED;
    }

    public void addKothCapture() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = KOTH_CAPTURE_POINTS > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + KOTH_CAPTURE_POINTS + " &7faction " + plural + " due to " + "&d&lKoth Capture"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.kothsCaptured += KOTH_CAPTURE_POINTS;
    }

    public void addWarpKothCapture() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = WARP_KOTH_CAPTURE_POINTS > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + WARP_KOTH_CAPTURE_POINTS + " &7faction " + plural + " due to " + "&6&lWarp Koth Capture"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.warpKothsCaptured += WARP_KOTH_CAPTURE_POINTS;
    }

    public void addCitadelCapture() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = CITADEL_CAPTURE_POINTS > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + CITADEL_CAPTURE_POINTS + " &7faction " + plural + " due to " + "&e&lCitadel Capture"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.citadelsCaptured += CITADEL_CAPTURE_POINTS;
    }

    public void addStrongholdHold() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = STRONGHOLD_HOLD_POINTS > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + STRONGHOLD_HOLD_POINTS + " &7faction " + plural + " due to " + "&4&lStronghold Hold"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.strongholdHeld += STRONGHOLD_HOLD_POINTS;
    }

    public void addPlayerKill() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = KILL_POINTS > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + KILL_POINTS + " &7faction " + plural + " due to " + "&a&lEnemy Kill"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.kills += KILL_POINTS;
    }

    public void addPlayerDeath() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = DEATH_POINTS > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has lost &c" + DEATH_POINTS + " &7faction " + plural + " due to " + "&c&lMember Death"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LAVA_POP, 1.0f, 1.0f);
        }
        this.deaths += DEATH_POINTS;
    }

    public void addDeadMansChestCapture() {
        Faction faction = Factions.getInstance().getFactionById(this.factionId);
        String plural = DEADMANS_CHEST_POINTS > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PvPTopAPI.PREFIX + "Your faction has gained &a" + DEADMANS_CHEST_POINTS + " &7faction " + plural + " due to " + "&d&lDead Mans Chest Capture"));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
        this.deadmansChestCaptured += DEADMANS_CHEST_POINTS;
    }

    public int calculateAllPoints() {
        return (kills + kothsCaptured + strongholdHeld + deadmansChestCaptured) - deaths;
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
