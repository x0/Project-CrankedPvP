package net.crankedpvp.crankedenchants.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedenchants.inventories.MainEnchantsUI;
import org.bukkit.entity.Player;

@Command("enchants")
@Alias("enchantslist")
public class EnchantsCommand extends CommandBase {
    @Default
    public void mainCommand(Player sender)  {
        MainEnchantsUI enchantsUI = new MainEnchantsUI();
        enchantsUI.getEnchantsGUI().open(sender);
    }
}
