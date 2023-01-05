package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.guis.SpawnerShopGUI;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

@Command("spawnershop")
@Alias("spawnersshop")
public class SpawnerShopCommand extends CommandBase {
    @Default
    @WrongUsage("&cUsage: /spawnershop <amount>")
    public void onDefault(Player player, Integer amount) {
        if (amount == null || amount <= 0) {
            player.sendMessage(CC.translate("&c&l(!)&c Please enter a valid amount!"));
            return;
        }

        if (amount > 100000) {
            player.sendMessage(CC.translate("&c&l(!)&c Please enter an amount below 100,000!"));
            return;
        }

        SpawnerShopGUI spawnerShopGUI = new SpawnerShopGUI(amount);
        spawnerShopGUI.getSpawnerGUI().open(player);
    }
}
