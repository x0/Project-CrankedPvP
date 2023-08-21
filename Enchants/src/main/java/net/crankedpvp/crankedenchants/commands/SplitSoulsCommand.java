package net.crankedpvp.crankedenchants.commands;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.items.SoulGemBuilder;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.entity.Player;

@Command("splitsouls")
public class SplitSoulsCommand extends CommandBase {

    @Default
    public void mainCommand(Player sender, Integer amount) {
        if (!CrankedEnchantsAPI.isSoulGem(sender.getItemInHand())) return;
        if (amount <= 0) return;

        if (!InventoryUtils.hasAvailableSlot(sender)) {
            Language.FULL_INVENTORY.send(sender);
            return;
        }

        CrankedEnchants.getInstance().getSoulManager().disableSoulMode(sender);

        SoulGemBuilder soulGemBuilder = new SoulGemBuilder(sender.getItemInHand());

        if (soulGemBuilder.getSouls() <= amount) return;

        soulGemBuilder.removeSouls(amount);
        sender.setItemInHand(soulGemBuilder.build());
        sender.getInventory().addItem(new SoulGemBuilder(amount).build());
    }
}
