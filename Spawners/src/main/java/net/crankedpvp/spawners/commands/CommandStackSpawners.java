package net.crankedpvp.spawners.commands;


import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.spawners.items.ItemSpawner;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

@Command("stackspawner")
@Alias("stackspawners")
public class CommandStackSpawners extends CommandBase {
    @Default
    public void onCommand(CommandSender sender) {
        Map<EntityType, Integer> spawners = new HashMap<>();
        Player player = ((Player) sender).getPlayer();

        for (ItemStack item : player.getInventory().getContents()) {

            int amount = ItemSpawner.getSpawnerAmount(item);
            EntityType type = ItemSpawner.getEntityTypeFromItem(item);



            if(type == null || amount <= -1) {
                continue;
            }

            if (item.getAmount() >1) {
                amount *=item.getAmount();
            }

            player.getInventory().remove(item);
            if (spawners.containsKey(type)) {
                int currentAmount = spawners.get(type);
                spawners.put(type, currentAmount+amount);
            } else {
                spawners.put(type, amount);
            }
        }

        if (spawners.isEmpty()) {
            player.sendMessage(CC.translate("&c&l(!)&c Could not find valid spawners to stack."));
            return;
        }

        for (Map.Entry<EntityType, Integer> entry : spawners.entrySet()) {
            EntityType type = entry.getKey();
            int amount = entry.getValue();
            PlayerUtils.giveOrDropProtectedItem(player, ItemSpawner.getItem(type, amount), -1);
        }
        player.sendMessage(CC.translate("&a&l(!)&a Stacked all the spawners in your inventory."));

    }
}
