package net.crankedpvp.combatlog.tasks;

import com.google.common.base.Strings;
import net.crankedpvp.combatlog.language.Language;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.ActionBarUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CombatTimer implements Runnable {
    public void run() {
        List<Player> list = new ArrayList<>();
        for (Player player : playersInCombat.keySet()) {
            if (playersInCombat.get(player) >= combatTimer) {
                Language.LEFT_COMBAT.send(player);
                ActionBarUtils actionBarUtils1 = new ActionBarUtils(CC.translate("&b&lCombat &7↣ &8[&aExpired&8]"));
                actionBarUtils1.sendToPlayer(player);
                player.playSound(player.getLocation(), Sound.ENDERDRAGON_WINGS, 3, 5);
                player.setAllowFlight(true);
                list.add(player);
                continue;
            }
            playersInCombat.replace(player, playersInCombat.get(player) + 1);

            if (CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId()).isCombatTagTimerEnabled()) {
                ActionBarUtils actionBarUtils = new ActionBarUtils(CC.translate("&b&lCombat &7⤔ &8[" + getProgressBar((combatTimer - playersInCombat.get(player)), 10, 10) + "&8]"));
                actionBarUtils.sendToPlayer(player);
            }

        }
        for (Player player : list) {
            playersInCombat.remove(player);
        }
    }

    public static HashMap<Player, Integer> playersInCombat = new HashMap<>();

    public int combatTimer = Integer.parseInt(Language.COMBAT_DURATION.getValue());

    public static String getProgressBar(int currentLevel, int maxLevel, int totalSquares) {
        float percent = (float) currentLevel / maxLevel;
        int progressBars = (int) (totalSquares * percent);

        return CC.translate(
                Strings.repeat("&a|", progressBars) +
                        Strings.repeat("&c|", totalSquares - progressBars)
        );
    }
}