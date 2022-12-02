package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.guis.AdminItemsGUI;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

@Command("adminitems")
@Alias({"adminitem", "aitems", "admini"})
public class AdminItemsCommand extends CommandBase {

    private final CrankedCore plugin;
    public AdminItemsCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(Player player) {
        AdminItemsGUI adminItemsGUI = new AdminItemsGUI(player);
        adminItemsGUI.getAdminItemGUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 1.0f, 1.0f);
    }
}
