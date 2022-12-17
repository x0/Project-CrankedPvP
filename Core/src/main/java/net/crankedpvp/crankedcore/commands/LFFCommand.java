package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.cooldowns.LFFCooldown;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

@Command("lff")
@Alias("lookingforfaction")
public class LFFCommand extends CommandBase {
    @Default
    public void onCommand(Player player) {
        if (CooldownUtils.isCooldownActive(player, "lff")) {
            player.sendMessage(CC.translate(            Language.LOOKING_FOR_FACTION_COOLDOWN.getMessage().replace("%time%", CooldownUtils.getFormattedCooldown(player, "lff"))));
            return;
        }
        CooldownUtils.registerCooldown(player, new LFFCooldown("lff", 60));
        Bukkit.broadcastMessage(        Language.LOOKING_FOR_FACTION.getMessage().replace("%player_displayname%", player.getDisplayName()));
    }
}
