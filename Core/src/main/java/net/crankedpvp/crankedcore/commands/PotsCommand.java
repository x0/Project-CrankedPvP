package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("pots")
@Alias("pot")
public class PotsCommand extends CommandBase {

    private final CrankedCore plugin;
    public PotsCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;

        if (!InventoryUtils.hasAvailableSlot(player)) {
            Language.FULL_INVENTORY.send(player);
            return;
        }
        int amount = 0;
        for(ItemStack itemStack : player.getInventory().getContents()) {
            if(itemStack == null || itemStack.getType() == Material.AIR) amount++;
        }

        double cost = (amount * 75);
        if(plugin.getEconomy().has(player, cost)) {
            plugin.getEconomy().withdrawPlayer(player, cost);
            for(int i = 0; i < amount; i++) {
                player.getInventory().addItem(new ItemStack(Material.POTION, 1, (short) 16421));
            }

            player.sendMessage(Language.POTS_RECEIVED.getMessage().replace("%amount%", String.valueOf(amount)).replace("%price%", String.valueOf(cost)));
            player.playSound(player.getLocation(), Sound.VILLAGER_YES, 2.0F, 2.0F);
            return;
        }

        player.sendMessage(Language.POTS_TOO_EXPENSIVE.getMessage().replace("%amount%", String.valueOf(amount)).replace("%price%", String.valueOf(cost)));
        player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);

    }
}
