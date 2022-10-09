package net.crankedpvp.crankedcore.listeners;

import com.massivecraft.factions.util.CC;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.struct.GoldenAppleCooldown;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.apache.commons.codec.language.bm.Lang;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;

public class GoldenAppleSicknessListener implements Listener {
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerConsumeGoldenApple(PlayerItemConsumeEvent event) {
        Player player = event.getPlayer();
        if (event.getItem().getType() == Material.GOLDEN_APPLE || event.getItem().getTypeId() == 322) {
            int cooldown = Integer.parseInt(Language.golden_apple_cooldown.getValue());
            if (CooldownUtils.isCooldownActive(player, "goldenAppleSickness")) {
                player.sendMessage(CC.translate(Language.GOLDEN_APPLE_COOLDOWN.getMessage().replace("%time%", CooldownUtils.getFormattedCooldown(player, "goldenAppleSickness"))));
                event.setCancelled(true);
            } else {
                CooldownUtils.registerCooldown(player, new GoldenAppleCooldown("goldenAppleSickness", cooldown));
                player.sendMessage(CC.translate(Language.GOLDEN_APPLE_ENTERED_COOLDOWN.getMessage().replace("%cooldown%", Integer.toString(cooldown))));

            }
        }
    }
}
