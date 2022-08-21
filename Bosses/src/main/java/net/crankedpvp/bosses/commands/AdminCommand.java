package net.crankedpvp.bosses.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.language.Language;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossManager;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("cbo")
public class AdminCommand extends CommandBase {

    private final BossManager bossManager;

    public AdminCommand(BossPlugin plugin) {
        this.bossManager = plugin.getBossManager();
    }

    @Default
    @Permission("cranked.admin")
    public void mainCommand(CommandSender sender)  {
        Language.CBO_COMMAND_HELP.send(sender);
    }

    @SubCommand("egg")
    @Permission("cranked.admin")
    public void eggCommand(CommandSender sender, @Completion("#bosses") Boss boss, @Completion("#players") @Optional Player player)  {
        if (boss == null) {
            return;
        }

        ItemStack spawnEgg = boss.getSpawnEgg();

        if (player != null) {
            player.getInventory().addItem(spawnEgg);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), spawnEgg);
        }
    }

    @SubCommand("clear")
    @Permission("cranked.admin")
    public void clearCommand(CommandSender sender)  {
        this.bossManager.killAllAliveBosses();
    }
}
