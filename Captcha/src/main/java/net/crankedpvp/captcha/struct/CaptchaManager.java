package net.crankedpvp.captcha.struct;

import net.crankedpvp.captcha.CaptchaPlugin;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CaptchaManager {

    private final CaptchaPlugin plugin;
    public CaptchaManager(CaptchaPlugin plugin) {
        this.plugin = plugin;
        this.captchaInventoriesOpened = new HashMap<>();
    }

    private Map<UUID, Integer> captchaInventoriesOpened;

    public int getAmountOfInventoriesOpened(Player player) {
        UUID uuid = player.getUniqueId();

        if(this.captchaInventoriesOpened.containsKey(uuid)) {
            return this.captchaInventoriesOpened.get(uuid);
        }
        return 0;
    }

    public void increment(Player player) {

        UUID uuid = player.getUniqueId();

        if(this.captchaInventoriesOpened.containsKey(uuid)) {
            int amount = this.captchaInventoriesOpened.get(uuid);
            this.captchaInventoriesOpened.put(uuid, amount+1);
            return;
        }
        this.captchaInventoriesOpened.put(uuid, 1);
    }

    public void reset(Player player) {
        UUID uuid = player.getUniqueId();
        this.captchaInventoriesOpened.remove(uuid);
    }
}
