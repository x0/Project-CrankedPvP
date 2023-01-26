package net.crankedpvp.crankedenchants.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.language.Language;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("dupe")
@Alias("duplicate")
public class DupeCommand extends CommandBase {

    private CrankedEnchants plugin;
    public DupeCommand(CrankedEnchants plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        ItemStack itemStack = player.getItemInHand();
        if(!(CrankedEnchantsAPI.isRandomEnchantBook(itemStack) || CrankedEnchantsAPI.isEnchantBook(itemStack))) {
            Language.CANNOT_DUPE_ITEM.send(player);
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
            return;
        }

        itemStack.setAmount(64);
        player.setItemInHand(itemStack);
        Language.DUPED_ITEM.send(player);
        player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0f, 2.0f);
    }
}
