package net.crankedpvp.pvptop;

import com.massivecraft.factions.Faction;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class PvPTopAPI {

    public static final String PREFIX = "&b&lPoints &8" + Arrow.arrow() + " &7";

    public static void addPoints(Faction faction, int amount) {
        if(!faction.isNormal()) return;
        PvPTopPlugin.getInstance().getPvpTopManager().addOrCreate(faction, amount);
    }

    public static void removePoints(Faction faction, int amount) {
        if(!faction.isNormal()) return;
        PvPTopPlugin.getInstance().getPvpTopManager().removeOrCreate(faction, amount);
    }

    public static void addPoints(Faction faction, int amount, String reason) {
        if(!faction.isNormal()) return;
        PvPTopPlugin.getInstance().getPvpTopManager().addOrCreate(faction, amount);
        String plural = amount > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PREFIX + "Your faction has gained &a" + amount + " &7faction " + plural + " due to " + reason));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
        }
    }

    public static void removePoints(Faction faction, int amount, String reason) {
        if(!faction.isNormal()) return;
        PvPTopPlugin.getInstance().getPvpTopManager().removeOrCreate(faction, amount);
        String plural = amount > 1 ? "points" : "point";
        for(Player onlinePlayer : faction.getOnlinePlayers()) {
            onlinePlayer.sendMessage(CC.translate(PREFIX + "Your faction has lost &c" + amount + " &7faction " + plural + " due to " + reason));
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.LAVA_POP, 1.0f, 1.0f);
        }
    }

    /*
    public static void addPoints(Faction faction) {
        UpdateFactionPointsEvent updateFactionPointsEvent = new UpdateFactionPointsEvent(faction, 1, 1);
        updateFactionPointsEvent.callEvent();
    }

     */
}
