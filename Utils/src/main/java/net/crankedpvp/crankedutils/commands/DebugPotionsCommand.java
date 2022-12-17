package net.crankedpvp.crankedutils.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.potion.CrankedPotionPlayer;
import net.crankedpvp.crankedutils.potion.PotionCache;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Map;

@Command("debugpotions")
@Alias({"debugpots", "debugpotion"})
public class DebugPotionsCommand extends CommandBase {


    @Default
    @Permission("cranked.admin")
    @WrongUsage("&c/debugpots [player]")
    public void mainCommand(Player sender, @Optional Player player)  {

        CrankedPotionPlayer crankedPotionPlayer = null;

        if (player != null) {
            crankedPotionPlayer = CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(player.getUniqueId());

        } else {
            crankedPotionPlayer = CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(sender.getUniqueId());
        }

        if (crankedPotionPlayer == null) {
            sender.sendMessage(CC.translate("&cNo potion effects"));
            return;
        }

        if (crankedPotionPlayer.hasPotionEffect(PotionEffectType.SPEED)) {
            sender.sendMessage(CC.translate("&7"));
            sender.sendMessage(CC.translate("&b&lPotions Debug"));
            sender.sendMessage(CC.translate("&5Highest Level Speed: &f" + crankedPotionPlayer.getHighestLevel(PotionEffectType.SPEED)));
            sender.sendMessage(CC.translate("&5Highest Level Speed Cache: &f" + crankedPotionPlayer.getPotionCacheOfHighestLevel(PotionEffectType.SPEED).getId()));
        }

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

    @SubCommand("clear")
    @Permission("cranked.admin")
    @WrongUsage("&c/debugpots clear <player>")
    public void mainCommand(CommandSender sender, Player player)  {
        PotionEffectUtils.clearPlayerEffects(player);
    }
}
