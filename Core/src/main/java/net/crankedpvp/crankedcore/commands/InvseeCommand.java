package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Completion;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.guis.InvseeGUI;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import org.apache.commons.codec.language.bm.Lang;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("invsee")
public class InvseeCommand extends CommandBase {

    private final CrankedCore plugin;
    public InvseeCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    @WrongUsage("&c/invsee <Player>")
    public void defaultCommand(CommandSender commandSender, @Completion("#players") Player player) {
        Player sender = (Player)commandSender;
        if(player.getName().equals(commandSender.getName())) {
            Language.CANNOT_INVSEE_YOURSELF.send(sender);
            sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if (CrankedMasksAPI.hasMaskEquipped((Player) player, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("ghost"))) {
            Language.CANNOT_INVSEE_GHOST_MASK.send(sender);
            return;
        }
        InvseeGUI invseeGUI = new InvseeGUI(sender, player);
        invseeGUI.getGui().open(sender);
    }

}
