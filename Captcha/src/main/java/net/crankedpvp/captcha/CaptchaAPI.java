package net.crankedpvp.captcha;

import net.crankedpvp.captcha.inventory.CaptchaInventory;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class CaptchaAPI {

    public static void forceCaptchaForPlayer(Player player) {
        CaptchaInventory captchaInventory = new CaptchaInventory(player);
        captchaInventory.getCaptchaInventory().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0f, 2.0f);
        //player.sendMessage(CC.translate("&cYou must complete the captcha to close this inventory"));
    }

    public static void incrementInventoriesOpened(Player player) {
        CaptchaPlugin.getInstance().getCaptchaManager().increment(player);
    }

    public static int getAmountOfInventoriesOpened(Player player) {
        return CaptchaPlugin.getInstance().getCaptchaManager().getAmountOfInventoriesOpened(player);
    }

    public static void resetAmountOfInventoriesOpened(Player player) {
        CaptchaPlugin.getInstance().getCaptchaManager().reset(player);
    }
}
