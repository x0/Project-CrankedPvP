package net.crankedpvp.crankedcore.commands;

import com.massivecraft.factions.util.CC;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import org.apache.commons.lang.WordUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

@Command("giveall")
public class GiveallCommand extends CommandBase {


    @Permission("cranked.admin")
    @Default
    public void onCommand(CommandSender sender, @Optional Integer altLimit) {
        Player player = (Player)sender;
        if (altLimit == null) {
            player.sendMessage(CC.translate("&c&lGiveall Commands"));
            player.sendMessage(CC.translate("&c/giveall [Max Alts] &7- &fPut 0 for no alts allowed"));
            return;
        }

        if (player.getItemInHand() == null || player.getItemInHand().getType() == Material.AIR) {
            player.sendMessage(CC.translate("&c&l(!) &cYou must be holding an item to give all."));
        }

        final ItemStack itemToGive = player.getItemInHand();
        final Map<String, Integer> ipMap = new HashMap<String, Integer>();
        int given = 0;
        String displayName = itemToGive.hasItemMeta() ? itemToGive.getItemMeta().getDisplayName() : null;
        if (displayName == null) {
            displayName = WordUtils.capitalizeFully(itemToGive.getType().name().replace("_", " "));
        }
        for (final Player p : Bukkit.getOnlinePlayers()) {
            if (p.getUniqueId().toString().equals(player.getUniqueId().toString())) {
                continue;
            }
            final String ip = p.getAddress().getAddress().toString();
            if (ipMap.containsKey(ip) && ipMap.get(ip) > altLimit) {
                continue;
            }

            String msg = Language.GIVEALL_RECEIVED.getMessage();
            msg = msg.replace("%item%", displayName);
            msg = msg.replace("%amount%", Integer.toString(itemToGive.getAmount()));
            p.sendMessage(CC.translate(msg));

            PlayerUtils.giveOrDropProtectedItem(p, itemToGive, 60);
            given++;
            ipMap.put(ip, ipMap.getOrDefault(ip, 0) + 1);
        }
        player.sendMessage(CC.translate("&a&l(!) &aSuccessfully gave all " + displayName + "&a to &f" + given + " &aplayers!"));
    }
}
