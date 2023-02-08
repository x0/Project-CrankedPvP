package net.crankedpvp.shards.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.managers.ShardsManager;
import net.crankedpvp.shards.data.ShardsUser;
import net.crankedpvp.shards.guis.MainShardsGUI;
import net.crankedpvp.shards.language.Language;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("shards")
@Alias({"shard", "gold", "goldshop"})
public class ShardsCommand extends CommandBase {
    private ShardsManager shardsManager;

    public ShardsCommand(ShardsPlugin plugin) {
        this.shardsManager = ShardsPlugin.getInstance().getShardsManager();
    }

    @Default
    public void onDefault(CommandSender sender) {
        MainShardsGUI mainShardsGUI = new MainShardsGUI((Player) sender);
        mainShardsGUI.getShardsGUI().open((Player)sender);
    }

    @SubCommand("balance")
    @Alias("bal")
    public void onBalance(CommandSender sender) {
        ShardsUser shardsUser = shardsManager.getShardsUser(((Player) sender).getUniqueId());
        sender.sendMessage(Language.BALANCE.getMessage().replace("%balance%", String.valueOf(shardsUser.getBalance())));
    }

    @SubCommand("shop")
    @Alias("itemshop")
    public void onShop(CommandSender sender) {
        MainShardsGUI mainShardsGUI = new MainShardsGUI((Player) sender);
        mainShardsGUI.getShardsGUI().open((Player)sender);
    }

    @SubCommand("help")
    @Alias("info")
    public void onHelp(CommandSender sender) {
        for (String s : Language.HELP.getValuesAsList()) {
            sender.sendMessage(CC.translate(s));
        }
    }
}
