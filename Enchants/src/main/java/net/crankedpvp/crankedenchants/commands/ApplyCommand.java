package net.crankedpvp.crankedenchants.commands;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.entity.Player;

@Command("apply")
@Alias("reapply")
public class ApplyCommand  extends CommandBase {

    @Default
    public void mainCommand(Player sender)  {
        CrankedEnchantsAPI.reprocEnchants(sender);
    }
}
