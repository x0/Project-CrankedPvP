package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

@Command("clearinventoryy")
@Alias("ci")
public class ClearInventoryCommand extends CommandBase {

    private final List<Player> playersAbleToConfirm;
    private final CrankedCore plugin;

    public ClearInventoryCommand(CrankedCore plugin) {
        this.plugin = plugin;
        this.playersAbleToConfirm = new ArrayList<>();
    }

    @Default
    public void defaultCommand(CommandSender commandSender, @Optional @Completion("#players") Player receiver) {
        if(!(commandSender instanceof Player)) return;

        if(receiver != null && commandSender.hasPermission("ci.admin")) {
            this.clear(receiver);
            receiver.sendMessage(CC.translate("&a&l(!) &aYour inventory has been fully cleared"));
            commandSender.sendMessage(CC.translate("&a&l(!) &aYou have cleared " + receiver.getName() + "'s inventory"));
            return;
        }

        Player player = (Player) commandSender;
        if(this.plugin.getCrankedUserManager().getCrankedUser(player.getUniqueId()).isCiConfirmEnabled()) {
            if(this.playersAbleToConfirm.contains(player)) {
                player.sendMessage(CC.translate("&a&l(!) &aSuccessfully cleared all items from your inventory"));
                this.clear(player);
                this.playersAbleToConfirm.remove(player);
                return;
            }
            this.playersAbleToConfirm.add(player);
            player.sendMessage(CC.translate("&e&l(!) &eType &f/ci &eagain to confirm that you want to clear your inventory"));
            plugin.getServer().getScheduler().runTaskLater(plugin, () -> this.playersAbleToConfirm.remove(player), 20L * 5);
            return;
        }
        player.sendMessage(CC.translate("&a&l(!) &aSuccessfully cleared all items from your inventory"));
        this.clear(player);

    }

    private void clear(Player player) {
        player.getInventory().clear();
        player.updateInventory();
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }
}
