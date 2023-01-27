package net.crankedpvp.crankedmasks.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.language.Language;
import net.crankedpvp.crankedmasks.language.LanguageHandler;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedmasks.struct.config.MaskConfigManager;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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
    @WrongUsage("&cUsage: /cm mask <player> <mask(s)>")
    @Permission("cranked.admin")
    public void maskCommand(CommandSender sender, @Completion("#players") Player player, @Completion("#masks") String[] masks) {
        if (masks == null) {
            Language.INVALID_MASK.send(sender);
            return;
        }

        Mask mask = MasksRegister.getInstance().getMaskFromID(masks[0]);

        if (masks.length == 1) {
            assert mask != null;
            player.getInventory().addItem(mask.getItem());
            return;
        }

        List<Mask> multiMasks = Arrays.stream(masks)
                .map(id -> MasksRegister.getInstance().getMaskFromID(id))
                .distinct()
                .collect(Collectors.toList());
        assert mask != null;
        player.getInventory().addItem(mask.buildMultiMask(multiMasks));

    }

    @SubCommand("founder")
    @WrongUsage("&cUsage: /cm founder <player>")
    @Permission("cranked.admin")
    public void maskCommand(CommandSender sender, @Completion("#players") Player player) {
        player.getInventory().addItem(CrankedMasksAPI.buildFounderMask());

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
