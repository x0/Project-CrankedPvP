package net.crankedpvp.captcha.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.captcha.CaptchaPlugin;
import net.crankedpvp.captcha.inventory.CaptchaInventory;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("acaptcha")
@Alias("admincaptcha")
public class AdminCaptchaCommand extends CommandBase {

    private final CaptchaPlugin plugin;
    public AdminCaptchaCommand(CaptchaPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender) {
    }

    @SubCommand("force")
    @Permission("captcha.force")
    @WrongUsage("&c/acaptcha force <player>")
    public void forceCaptchaCommand(final CommandSender commandSender, Player player) {
        CaptchaInventory captchaInventory = new CaptchaInventory(player);
        captchaInventory.getCaptchaInventory().open(player);
        commandSender.sendMessage(CC.translate("&aForcefully setup a captcha for player: " + player.getName()));
        SoundUtils.playSoundIfPlayer(commandSender, Sound.SUCCESSFUL_HIT);
    }

}