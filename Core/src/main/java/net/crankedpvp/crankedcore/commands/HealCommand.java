package net.crankedpvp.crankedcore.commands;

import net.crankedpvp.crankedutils.utils.CC;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.struct.cooldowns.HealCooldown;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("heal")
@Alias("eheal")
public class HealCommand extends CommandBase {

    @Default
    public void healOther(CommandSender sender) {
        Player player = (Player) sender;
        int cooldown = Integer.parseInt(Language.heal_cooldown.getValue());
        if (CooldownUtils.isCooldownActive(player, "healCooldown")) {
            player.sendMessage(CC.translate(Language.HEAL_COOLDOWN.getMessage().replace("%left%", CooldownUtils.getFormattedCooldown(player, "healCooldown"))));
            return;
        }
        player.setHealth(player.getMaxHealth());
        Language.HEALED.send(player);
        CooldownUtils.registerCooldown(player, new HealCooldown("healCooldown", cooldown));
    }


}
