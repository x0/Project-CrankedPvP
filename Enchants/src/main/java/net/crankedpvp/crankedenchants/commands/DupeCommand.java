package net.crankedpvp.crankedenchants.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.items.BookBuilder;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

@Command("dupe")
@Alias("duplicate")
public class DupeCommand extends CommandBase {

    private final List<EnchantTier> blockedTiers = Arrays.asList(
            EnchantTier.HEROIC, EnchantTier.CURSED, EnchantTier.UNDERWORLD
    );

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

        EnchantTier enchantTier = null;

        if (CrankedEnchantsAPI.isRandomEnchantBook(itemStack)) {
            enchantTier = CrankedEnchantsAPI.getRandomEnchantBookTier(itemStack);
        }

        if (CrankedEnchantsAPI.isEnchantBook(itemStack)) {
            enchantTier = new BookBuilder(itemStack).getBookEnchantment().getTier();
        }

        if (blockedTiers.contains(enchantTier)) {
            Language.CANNOT_DUPE_TIER.send(player);
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
            return;
        }

        if (itemStack.getAmount() >= 64) {
            Language.CANNOT_DUPE_MORE.send(player);
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
            return;
        }

        itemStack.setAmount(64);
        player.setItemInHand(itemStack);
        Language.DUPED_ITEM.send(player);
        player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0f, 2.0f);
    }
}
