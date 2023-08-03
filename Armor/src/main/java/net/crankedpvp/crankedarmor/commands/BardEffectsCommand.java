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
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;

@Command("bard")
@Alias({"bardeffect", "bardeffects"})
public class BardEffectsCommand extends CommandBase {

    private final static double IRON_INGOT_PRICE = 130 * 64;
    private final static double SUGAR_PRICE = 5 * 64;
    private final static double BLAZE_POWDER_PRICE = 62.5 * 32;
    private final static double FEATHER_PRICE = 5 * 64;
    private final static double GHAST_TEAR_PRICE = 97.5 * 64;

    private final static ItemStack IRON_INGOT_ITEMSTACK = new ItemBuilder(Material.IRON_INGOT, "&7&lResistance III").setAmount(64).colorize().build();
    private final static ItemStack BLAZE_POWDER_ITEMSTACK = new ItemBuilder(Material.BLAZE_POWDER, "&c&lStrength V").setAmount(64).colorize().build();
    private final static ItemStack FEATHER_ITEMSTACK = new ItemBuilder(Material.FEATHER, "&b&lJump Boost III").setAmount(64).colorize().build();
    private final static ItemStack SUGAR_ITEMSTACK = new ItemBuilder(Material.SUGAR, "&a&lSpeed V").setAmount(64).colorize().build();
    private final static ItemStack GHAST_TEAR_ITEMSTACK = new ItemBuilder(Material.GHAST_TEAR, "&d&lRegeneration III").setAmount(64).colorize().build();

    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    @Default
    public void bardEffectsCommand(final Player player) {
        double price = IRON_INGOT_PRICE + SUGAR_PRICE + BLAZE_POWDER_PRICE + FEATHER_PRICE + GHAST_TEAR_PRICE;
        if(!EconomyUtils.hasBalance(player, price)) {
            player.sendMessage(CC.translate("&6&lBard &8" + Arrow.arrow() + " &cYou need $" + moneyFormat.format(price - EconomyUtils.getBalance(player)) + " more to buy bard effects"));
            SoundUtils.tryPlayErrorSound(player);
            return;
        }
        EconomyUtils.withdrawBalance(player, price);
        player.sendMessage(CC.translate("&6&lBard &8" + Arrow.arrow() + " &eYou have purchased &7bard effects &efor &a$"+moneyFormat.format(price)));
        SoundUtils.tryPlaySuccessSound(player);

        player.getInventory().addItem(IRON_INGOT_ITEMSTACK.clone());
        player.getInventory().addItem(GHAST_TEAR_ITEMSTACK.clone());
        player.getInventory().addItem(BLAZE_POWDER_ITEMSTACK.clone());
        player.getInventory().addItem(SUGAR_ITEMSTACK.clone());
        player.getInventory().addItem(FEATHER_ITEMSTACK.clone());
    }
}
