package net.crankedpvp.staritems.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.inventory.StarItemsInventory;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

@Command("staritems")
@Alias("staritem")
public class StarItemsCommand extends CommandBase {

    private StarItemsPlugin plugin;
    public StarItemsCommand(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final Player player) {
        StarItemsInventory starItemsInventory = new StarItemsInventory(player);
        starItemsInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

}
