package net.crankedpvp.crankedmasks.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.language.Language;
import net.crankedpvp.crankedmasks.language.LanguageHandler;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedmasks.struct.config.MaskConfigManager;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("cm")
public class AdminMaskCommand extends CommandBase {

    private final LanguageHandler languageHandler;
    private final MaskConfigManager maskConfigManager;

    public AdminMaskCommand(CrankedMasks plugin) {
        this.languageHandler = plugin.getLanguageHandler();
        this.maskConfigManager = plugin.getMaskConfigManager();
    }

    @Default
    @Permission("cranked.admin")
    public void mainCommand(CommandSender sender)  {
        Language.ADMIN_COMMAND_HELP.send(sender);
    }

    @SubCommand("mask")
    @WrongUsage("&cUsage: /cm mask <mask> [player]")
    @Permission("cranked.admin")
    public void maskCommand(CommandSender sender, @Completion("#masks") Mask mask, @Completion("#players") @Optional Player player) {
        if (mask == null) {
            Language.INVALID_MASK.send(sender);
            return;
        }

        if (player != null) {
            player.getInventory().addItem(mask.getItem());
            return;
        }

        if (sender instanceof Player) {
            ((Player) sender).getInventory().addItem(mask.getItem());
        }
    }

    @SubCommand("reload")
    @WrongUsage("&cUsage: /cm reload")
    @Permission("cranked.admin")
    public void reloadCommand(Player sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        this.languageHandler.load();
        this.maskConfigManager.reloadFiles();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }
}
