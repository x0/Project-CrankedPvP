package net.crankedpvp.crankedarmor.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;

@Command("mage")
@Alias({"mageeffect", "mageeffects"})
public class MageEffectsCommand extends CommandBase {

    private static final int price = 15000;

    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    @Default
    public void mageEffectsCommand(final Player player) {
        if(!EconomyUtils.hasBalance(player, price)) {
            player.sendMessage(CC.translate("&2&lMage &8" + Arrow.arrow() + " &cYou need $" + moneyFormat.format(price - EconomyUtils.getBalance(player)) + " more to buy mage effects"));
            SoundUtils.tryPlayErrorSound(player);
            return;
        }
        EconomyUtils.withdrawBalance(player, price);
        player.sendMessage(CC.translate("&2&lMage &8" + Arrow.arrow() + " &eYou have purchased &7mage effects &efor &a$"+moneyFormat.format(price)));
        SoundUtils.tryPlaySuccessSound(player);

        player.getInventory().addItem(new ItemStack(Material.COAL, 64));
        player.getInventory().addItem(new ItemStack(Material.GOLD_NUGGET, 64));
        player.getInventory().addItem(new ItemStack(Material.INK_SACK, 64, DyeColor.GREEN.getDyeData()));
        player.getInventory().addItem(new ItemStack(Material.ROTTEN_FLESH, 64));
        player.getInventory().addItem(new ItemStack(Material.SEEDS, 64));
        player.getInventory().addItem(new ItemStack(Material.SPIDER_EYE, 64));
    }
}