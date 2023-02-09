package net.crankedpvp.bosses.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.language.Language;
import net.crankedpvp.bosses.language.LanguageHandler;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossManager;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("cbo")
@Alias({"cboss", "cbosses"})
public class AdminCommand extends CommandBase {

    private final LanguageHandler languageHandler;
    private BossPlugin plugin;


    private final BossManager bossManager;

    public AdminCommand(BossPlugin plugin) {
        this.bossManager = plugin.getBossManager();
        this.languageHandler = plugin.getLanguageHandler();
        this.plugin = plugin;
    }

    @Default
    @Permission("cranked.admin")
    public void mainCommand(CommandSender sender)  {
        Language.CBO_COMMAND_HELP.send(sender);
    }

    @SubCommand("reload")
    @WrongUsage("&cUsage: /cbo reload")
    @Permission("cranked.admin")
    public void reloadCommand(Player sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        this.languageHandler.load();
        this.plugin.getBossConfigManager().reloadFiles();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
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
