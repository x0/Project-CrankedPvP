package net.crankedpvp.crankedarmor.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Map;

@Command("debugarmor")
public class DebugArmorSetCommand extends CommandBase {
    @Default()
    @Permission("cranked.admin")
    public void defaultCommand(Player sender, @Optional @Completion("#players") Player player) {
        if (player == null) {
            checkArmor(sender, sender);
        } else {
            checkArmor(player, sender);
        }
    }

    public void checkArmor(Player toCheck, Player sender) {
        CachedPlayer armorSetPlayer = CrankedUtils.getInstance().getCacheManager().getCachedPlayer((Player) toCheck);
        ArmorSetCache cache = (ArmorSetCache) ((ArmorSetCache) (armorSetPlayer.hasCache("armor_set") ? armorSetPlayer.getCache("armor_set") : armorSetPlayer.registerCache(new ArmorSetCache((Player) toCheck))));
        sender.sendMessage(CC.translate("&aChecking armorsets for: " + toCheck.getName()));
        if (cache.getCurrentArmorSet() != null) {
            sender.sendMessage(CC.translate("&aCurrent ArmorSet: &f" + cache.getCurrentArmorSet().getName()));
        } else {
            sender.sendMessage(CC.translate("&aCurrent ArmorSet: &fnone"));

        }
        sender.sendMessage(CC.translate("&dArmorSets Equipped: &f"));
        for (Map.Entry<ArmorSet, Integer> entry : cache.getArmorSets().entrySet()) {
            sender.sendMessage(CC.translate("&d * &f" + entry.getKey().getName() + " &8: &7" + entry.getValue()));
        }
        sender.sendMessage("");
    }
}
