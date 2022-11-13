package net.crankedpvp.xpshop.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.xpshop.XPShopPlugin;
import org.bukkit.entity.Player;

@Command("xpshop")
public class XPShopCommand extends CommandBase {

    private XPShopPlugin plugin;
    public XPShopCommand(XPShopPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {

    }

    @SubCommand("additem")
    @Permission("cranked.admin")
    public void addItemCommand(final Player player, Integer cost) {

    }

    @SubCommand("removeitem")
    @Permission("cranked.admin")
    public void removeItemCommand(final Player player) {

    }
}
