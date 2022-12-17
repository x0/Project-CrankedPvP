package net.crankedpvp.crankedcore.cooldowns;

import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;

public class ChatCooldown extends CurrentCooldown {
    public ChatCooldown(String name, int durationInSeconds) {
        super(name, durationInSeconds);
    }
}
