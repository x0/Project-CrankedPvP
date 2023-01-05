package net.crankedpvp.showcase.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.showcase.guis.ShowcaseGUI;
import org.bukkit.entity.Player;

@Command("showcase")
@Alias("showcases")
public class ShowcaseCommand extends CommandBase {

    @Default
    public void onDefault(Player player) {

    }

    @Default
    public void onShowcaseOther(Player player, @Optional @Completion("#players") Player other) {
        ShowcaseGUI showcaseGUI;
        if (other != null) {
            showcaseGUI = new ShowcaseGUI(other);
        } else {
            showcaseGUI = new ShowcaseGUI(player);
        }
        showcaseGUI.getPaginatedGui().open(player);
    }
}
