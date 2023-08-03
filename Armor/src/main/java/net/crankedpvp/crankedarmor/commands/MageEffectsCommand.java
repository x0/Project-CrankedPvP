package net.crankedpvp.crankedarmor.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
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

    private final static ItemStack SEEDS_ITEMSTACK = new ItemBuilder(Material.SEEDS, "&b&lNausea II").setAmount(64).colorize().build();
    private final static ItemStack COAL_ITEMSTACK = new ItemBuilder(Material.COAL, "&b&lWeakness II").setAmount(64).colorize().build();
    private final static ItemStack GOLD_NUGGET_ITEMSTACK = new ItemBuilder(Material.GOLD_NUGGET, "&b&lSlowness II").setAmount(64).colorize().build();
    private final static ItemStack ROTTEN_FLESH_ITEMSTACK = new ItemBuilder(Material.ROTTEN_FLESH, "&b&lHunger II").setAmount(64).colorize().build();
    private final static ItemStack INK_SACK_ITEMSTACK = new ItemBuilder(Material.INK_SACK, "&b&lPoison I").setDurability(DyeColor.GREEN.getDyeData()).setAmount(64).colorize().build();
    private final static ItemStack SPIDER_EYE_ITEMSTACK = new ItemBuilder(Material.SPIDER_EYE, "&b&lWither II").setAmount(64).colorize().build();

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

        player.getInventory().addItem(COAL_ITEMSTACK);
        player.getInventory().addItem(GOLD_NUGGET_ITEMSTACK);
        player.getInventory().addItem(INK_SACK_ITEMSTACK);
        player.getInventory().addItem(ROTTEN_FLESH_ITEMSTACK);
        player.getInventory().addItem(SEEDS_ITEMSTACK);
        player.getInventory().addItem(SPIDER_EYE_ITEMSTACK);
    }
}