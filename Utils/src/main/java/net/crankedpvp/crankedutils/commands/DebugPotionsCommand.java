package net.crankedpvp.crankedutils.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.potion.CrankedPotionPlayer;
import net.crankedpvp.crankedutils.potion.PotionCache;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Map;

@Command("debugpotions")
@Alias("debugpots")
public class DebugPotionsCommand extends CommandBase {


    @Default
    @Permission("cranked.admin")
    public void mainCommand(Player sender)  {
        CrankedPotionPlayer crankedPotionPlayer = CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(sender.getUniqueId());
        sender.sendMessage(CC.translate("&7"));
        sender.sendMessage(CC.translate("&b&lPotions Debug"));
        sender.sendMessage(CC.translate("&5Highest Level Speed: &f" + crankedPotionPlayer.getHighestLevel(PotionEffectType.SPEED)));
        sender.sendMessage(CC.translate("&5Highest Level Speed Cache: &f" + crankedPotionPlayer.getPotionCacheOfHighestLevel(PotionEffectType.SPEED).getId()));

        for (Map.Entry<String, PotionCache> entry : crankedPotionPlayer.getPotionCacheMap().entrySet()) {
            String id = entry.getKey();
            PotionCache cache = entry.getValue();
            sender.sendMessage(CC.translate("&bID: &f" + id));
            sender.sendMessage(CC.translate("&dDetails:"));
            sender.sendMessage(CC.translate("&f  * &6 Effect: &7" + cache.getType().getName()));
            sender.sendMessage(CC.translate("&f  * &6 Duration: &7" + cache.getDuration()));
            sender.sendMessage(CC.translate("&f  * &6 Level: &7" + cache.getLevel()));
        }
        sender.sendMessage(CC.translate("&7"));

    }
}
