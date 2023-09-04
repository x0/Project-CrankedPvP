package net.crankedpvp.pvptop;

import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.pvptop.data.FactionData;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class PvPTopAPI {

    public static final String PREFIX = "&b&lPoints &8" + Arrow.arrow() + " &7";

    public static FactionData getFactionData(Faction faction) {
        return PvPTopPlugin.getInstance().getPvpTopManager().getOrCreate(faction);
    }

    public static FactionData getFactionData(String factionId) {
        return PvPTopPlugin.getInstance().getPvpTopManager().getOrCreate(Factions.getInstance().getFactionById(factionId));
    }

    public static FactionData getFactionData(Player player) {
        return PvPTopPlugin.getInstance().getPvpTopManager().getOrCreate(FactionUtils.getFaction(player));
    }
}
