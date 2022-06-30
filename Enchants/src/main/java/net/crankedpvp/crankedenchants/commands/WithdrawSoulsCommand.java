package net.crankedpvp.crankedenchants.commands;

import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.struct.items.SoulGemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

@Command("withdrawsouls")
public class WithdrawSoulsCommand  extends CommandBase {

    @Default
    public void mainCommand(Player sender, Integer amount) {
        if (!ItemUtils.isWeapon(sender.getItemInHand())) return;
        if (amount <= 0) return;

        if (!InventoryUtils.hasAvailableSlot(sender)) {
            Language.FULL_INVENTORY.send(sender);
            return;
        }

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(sender.getItemInHand());

        if (!enchantedItemBuilder.hasSoulTrackerAlreadyApplied()) {
            Language.DOESNT_HAVE_SOUL_TRACKER.send(sender);
            return;
        }

        if (enchantedItemBuilder.getHarvestedSouls() < amount) {
            Language.OUT_OF_SOULS.send(sender);
            sender.playSound(sender.getLocation(), Sound.ITEM_BREAK, 0.7f, 0.4f);
            return;
        }

        enchantedItemBuilder.removeHarvestedSouls(amount);
        enchantedItemBuilder.updateSoulsHarvested();
        sender.setItemInHand(enchantedItemBuilder.build());

        sender.getInventory().addItem(new SoulGemBuilder(amount * enchantedItemBuilder.getSoulTrackerTier().getSoulValue()).build());
    }
}
