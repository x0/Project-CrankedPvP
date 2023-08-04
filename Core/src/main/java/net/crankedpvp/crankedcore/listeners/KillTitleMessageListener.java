package net.crankedpvp.crankedcore.listeners;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.HoverText;
import net.crankedpvp.crankedutils.utils.AnimationUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.JSONMessage;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import org.apache.commons.lang.StringUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class KillTitleMessageListener implements Listener {

    private List<UUID> killCooldown;

    public KillTitleMessageListener() {
        this.killCooldown = new ArrayList<>();
    }

    @EventHandler
    public void killMsg(EntityDeathEvent e) throws NoSuchFieldException, IllegalAccessException {
        if (e.getEntity() instanceof Player && e.getEntity().getKiller() != null) {
            Player killer = e.getEntity().getKiller();
            Player died = (Player) e.getEntity();
            final UUID kuuid = killer.getUniqueId();

            if (this.killCooldown.contains(kuuid)) return;
            this.killCooldown.add(kuuid);
            Bukkit.getScheduler().runTaskLaterAsynchronously(CrankedCore.getInstance(), () -> {
                this.killCooldown.remove(kuuid);
            }, 5 * 20L);
            JSONMessage message = new JSONMessage("", ChatColor.GRAY);
            FPlayer fkiller = FPlayers.getInstance().getByPlayer(killer);
            FPlayer fdied = FPlayers.getInstance().getByPlayer(died);

            message.addText(CC.translate("&c" + killer.getName() + "&4[" + fkiller.getKills() + "&4]&e killed &c" + died.getName() + "&4[" + fdied.getKills() + "&4]" + " &eusing "));
            if (killer.getItemInHand() == null || killer.getItemInHand().getType() == Material.AIR) {
                message.addText(this.getFormattedName(null));
            } else {
                message.addItem(killer.getItemInHand(), HoverText.formatColors(ChatColor.WHITE + this.getFormattedName(killer.getItemInHand())).getText());
            }
            for (Player player : Bukkit.getOnlinePlayers()) {
                message.sendToPlayer(player);

            }
            AnimationUtils.sendDeathEffect(died);
            AnimationUtils.sendLightning(killer, died.getLocation());
            if (CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(killer.getUniqueId()).isKillTitleEnabled()) {
                TitleUtils.sendTitle(killer, CC.translate("&a&l+1 KILL"), died.getDisplayName(), 20, 50, 20);
            }
        }
    }

    private String getFormattedName(ItemStack hand) {
        if (hand == null || hand.getType() == Material.AIR) {
            return "their fists!";
        }
        if (hand.hasItemMeta() && hand.getItemMeta().hasDisplayName()) {
            return hand.getItemMeta().getDisplayName();
        }
        if (hand.getType() == Material.TNT) {
            return "TNT";
        }
        return StringUtils.capitaliseAllWords(hand.getType().name().toLowerCase().replace("_", " "));
    }


}
