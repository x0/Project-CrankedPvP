package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.Potion;
import org.bukkit.potion.PotionType;

import java.util.Arrays;
import java.util.Objects;

@Command("pots")
@Alias({"potfill", "potions", "pot"})
public class PotsCommand extends CommandBase {

    @Default
    public void defaultCommand(final Player sender) {

        long potsToFill = 36 - Arrays.stream(sender.getInventory().getContents())
                .filter(Objects::nonNull)
                .filter(itemStack -> itemStack.getType() != Material.AIR)
                .count();

        long price = potsToFill * 75;
        if(!EconomyUtils.hasBalance(sender, price)) {
            sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            sender.sendMessage(CC.translate(Language.POTS_TOO_EXPENSIVE.getValue().replace("%amount%", String.valueOf(potsToFill)).replace("%price%", String.valueOf(price))));
            return;
        }

        EconomyUtils.withdrawBalance(sender, price);
        for(int i = 0; i < potsToFill; i++) {
            sender.getInventory().addItem(getPotion());
        }
        sender.sendMessage(CC.translate(Language.POTS_RECEIVED.getValue().replace("%amount%", String.valueOf(potsToFill)).replace("%price%", String.valueOf(price))));
        sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    private ItemStack getPotion() {
        Potion splash = new Potion(PotionType.INSTANT_HEAL, 2);
        splash.setSplash(true);
        return splash.toItemStack(1);
    }


}
