package net.crankedpvp.crankedenchants.commands;

import net.crankedpvp.crankedenchants.inventories.TinkererUI;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.entity.Player;

@Command("tinkerer")
public class Tinkerer extends CommandBase {

    @Default
    public void mainCommand(Player sender)  {
        TinkererUI tinkererUI = new TinkererUI(sender);
        tinkererUI.getTinkererUI().open(sender);
    }
}
