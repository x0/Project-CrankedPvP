package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("bless")
public class BlessCommand extends CommandBase {

    private final CrankedCore plugin;
    public BlessCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender, @Optional Player player) {
        if(player != null && player.isOnline() && !commandSender.hasPermission("bless.other")) {
            Language.NO_PERMISSION.send(commandSender);
            return;
        }

        player = (Player) commandSender;

        PotionEffectUtils.bless(player);
        Language.BLESS.send(player);
    }

}
