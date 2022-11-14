package net.crankedpvp.toggles.struct;


import lombok.AllArgsConstructor;
import lombok.Getter;
import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.scoreboard.ScoreboardManager;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.itemfilter.ItemFilterPlugin;
import net.crankedpvp.itemfilter.data.FilterUser;
import org.bukkit.entity.Player;

import java.util.function.Predicate;
import java.util.function.Supplier;

@Getter @AllArgsConstructor
public enum Toggle {
    MSG("Private Messages", "msgtoggle"),
    ITEM_FILTER("Item Filter", "ft toggle"),
    FACTION_LAND_TITLE("Faction Land Title", "togglefactionland"),
    LOOTTABLE_MESSAGE("LootFilter Message", "lootfilter togglemessage"),
    COMBATTAG_TIMER("CombatTag Timer", "combattagtimer"),
    KILL_LAND_TITLE("Kill Title", "togglekilltitle"),
    SCOREBOARD("Scoreboard", "sb"),
    CONFIRM_CI("Confirm Inventory Clear", "confirminventoryclear"),
    BOSS_DEATH_MESSAGES("Boss Death Messages", "togglebossdeath")

    ;

    private final String displayName;
    private final String command;

    //TODO: future me (Alan) please fix this shit it hurts my head, just use a Consumer<Player> set toggle and a Predicate<Player> for get Toggle
    public boolean getToggle(Player player) {
        //IS ENABLED
        if (this == MSG) {
            return !EssentialsUtils.getEssentials().getUser(player).isIgnoreMsg();
        }

        if (this == ITEM_FILTER) {
            FilterUser filter = ItemFilterPlugin.getInstance().getFilterManager().getFilterUser(player.getUniqueId());
            return filter.isEnabled();
        }

        if (this == SCOREBOARD) {
            return TabAPI.getInstance().getScoreboardManager().hasScoreboardVisible(TabAPI.getInstance().getPlayer(player.getUniqueId()));
        }

        CrankedUser crankedUser = CrankedCore.getInstance().getCrankedUserManager().getFromCache(player.getUniqueId().toString());

        if (this == FACTION_LAND_TITLE) {
            return crankedUser.isFactionLandTitleEnabled();
        }

        if (this == KILL_LAND_TITLE) {
            return crankedUser.isKillTitleEnabled();
        }

        if (this == COMBATTAG_TIMER) {
            return crankedUser.isCombatTagTimerEnabled();
        }

        if (this == LOOTTABLE_MESSAGE) {
            return crankedUser.isLootTableMessageEnabled();
        }

        if (this == CONFIRM_CI) {
            return crankedUser.isCiConfirmEnabled();
        }

        if (this == BOSS_DEATH_MESSAGES) {
            return crankedUser.isBossDeathMessagesEnabled();
        }

        return false;
    }

    public void setToggle(Player player) {
        if (this == MSG) {
            EssentialsUtils.getEssentials().getUser(player).setIgnoreMsg(!EssentialsUtils.getEssentials().getUser(player).isIgnoreMsg());
        }

        if (this == ITEM_FILTER) {
            FilterUser filter = ItemFilterPlugin.getInstance().getFilterManager().getFilterUser(player.getUniqueId());
            filter.setEnabled(!filter.isEnabled());
        }

        if (this == SCOREBOARD) {
            ScoreboardManager scoreboardManager = TabAPI.getInstance().getScoreboardManager();
            scoreboardManager.setScoreboardVisible(TabAPI.getInstance().getPlayer(player.getUniqueId()), scoreboardManager.hasScoreboardVisible(TabAPI.getInstance().getPlayer(player.getUniqueId())), false);
        }

        CrankedUser crankedUser = CrankedCore.getInstance().getCrankedUserManager().getFromCache(player.getUniqueId().toString());

        if (this == FACTION_LAND_TITLE) {
            crankedUser.setFactionLandTitleEnabled(!crankedUser.isFactionLandTitleEnabled());
        }

        if (this == KILL_LAND_TITLE) {
            crankedUser.setKillTitleEnabled(!crankedUser.isKillTitleEnabled());
        }

        if (this == COMBATTAG_TIMER) {
            crankedUser.setCombatTagTimerEnabled(!crankedUser.isCombatTagTimerEnabled());
        }

        if (this == LOOTTABLE_MESSAGE) {
            crankedUser.setLootTableMessageEnabled(!crankedUser.isLootTableMessageEnabled());
        }

        if (this == CONFIRM_CI) {
            crankedUser.setCiConfirmEnabled(!crankedUser.isCiConfirmEnabled());
        }

        if (this == BOSS_DEATH_MESSAGES) {
            crankedUser.setBossDeathMessagesEnabled(!crankedUser.isBossDeathMessagesEnabled());
        }
    }


}