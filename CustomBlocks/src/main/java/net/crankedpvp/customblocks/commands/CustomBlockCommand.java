package net.crankedpvp.customblocks.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.customblocks.CustomBlocks;
import net.crankedpvp.customblocks.guis.CustomBlocksGui;
import net.crankedpvp.customblocks.struct.CustomBlockType;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("customblocks")
@Alias({"cblocks", "customblock"})
public class CustomBlockCommand extends CommandBase {

    @Default
    public void onDefault(CommandSender player)  {
        player.sendMessage(CC.translate("&e&l(!)&e Opening the Custom Blocks Menu..."));
        CustomBlocksGui customBlocksGui = null;
        try {
            customBlocksGui = new CustomBlocksGui((Player) player);
        } catch (IllegalAccessException | InstantiationException e) {
            e.printStackTrace();
        }
        customBlocksGui.getGui().open((Player) player);
    }

    @SubCommand("give")
    @Permission("cranked.admin")
    public void onGive(Player player, String type, Integer level) {
        player.getInventory().addItem(CustomBlockType.valueOf(type).build(level));
        player.sendMessage(CC.Green + "Received Custom Block!");
    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void onReload(Player player) {
        CustomBlocks.getInstance().getConfigManager().reloadFiles();
        player.sendMessage(CC.Green + "Reloaded Custom Blocks");
    }
}
