package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUserManager;
import net.crankedpvp.crankedcore.guis.GiftsGUI;
import org.bukkit.entity.Player;

@Command("gifts")
public class GiftsCommand extends CommandBase {

    @Default
    public void showGifts(Player sender) {
        GiftsGUI giftsGui = new GiftsGUI(sender);
        giftsGui.getGui().open(sender);
    }
}
