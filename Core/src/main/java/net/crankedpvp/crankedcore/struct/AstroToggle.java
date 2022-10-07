package net.crankedpvp.crankedcore.struct;

import com.massivecraft.factions.FPlayer;
import lombok.Getter;
import me.neznamy.tab.api.TabAPI;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.itemfilter.ItemFilterPlugin;
import net.crankedpvp.itemfilter.data.FilterUser;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

@Getter
public enum AstroToggle {
    MSG("Private Messages", "/msgtoggle"),
    ITEM_FILTER("Item Filter", "/filter toggle"),
    FACTION_LAND_TITLE("Faction Land Title", "/togglefactionland"),
    LOOTTABLE_MESSAGE("LootFilter Message", "/lootfilter togglemessage"),
    COMBATTAG_TIMER("CombatTag Timer", "/combattagtimer"),
    KILL_LAND_TITLE("Kill Title", "/togglekilltitle"),
    SCOREBOARD("Scoreboard", "/sb")

    ;

    private final String displayName;
    private final String command;

    public boolean getToggle(Player player) {
        //IS ENABLED

        if (this == MSG) {
            return !EssentialsUtils.getEssentials().getUser(player).isIgnoreMsg();
        }

        if (this == ITEM_FILTER) {
            FilterUser filter = ItemFilterPlugin.getInstance().getFilterManager().getFilterUser(player.getUniqueId());
            return filter.isEnabled();
        }




        if (this == FACTION_LAND_TITLE) {
            return CrankedCore.getInstance().getCrankedUserManager().getFromCache(player.getUniqueId().toString()).isFactionLandTitleEnabled();
        }

        if (this == KILL_LAND_TITLE) {
            return CrankedCore.getInstance().getCrankedUserManager().getFromCache(player.getUniqueId().toString()).isKillTitleEnabled();
        }

        if (this == COMBATTAG_TIMER) {
            return CrankedCore.getInstance().getCrankedUserManager().getFromCache(player.getUniqueId().toString()).isCombatTagTimerEnabled();
        }

        if (this == LOOTTABLE_MESSAGE) {
            return CrankedCore.getInstance().getCrankedUserManager().getFromCache(player.getUniqueId().toString()).isLootTableMessageEnabled();
        }

        if (this == SCOREBOARD) {
            return TabAPI.getInstance().getScoreboardManager().hasScoreboardVisible(TabAPI.getInstance().getPlayer(player.getUniqueId()));
        }


        return false;
    }

    AstroToggle(String displayName, String command) {
        this.displayName = displayName;
        this.command = command;
    }


}



