package net.crankedpvp.grindingsword.commands;

import de.tr7zw.nbtapi.NBTItem;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.grindingsword.GrindingSwordAPI;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

@Command("cgs")
@Alias({"grindingsword", "crankedgrindingsword"})
public class GrindingSwordCommand extends CommandBase {

    @Default
    public void defaultCommand(final CommandSender commandSender, @Optional Player receiver) {

        if(receiver == null) {
            if(!(commandSender instanceof Player)) {
                commandSender.sendMessage(CC.translate("&cYou must be a player to receive this item"));
                return;
            }
            receiver = (Player) commandSender;
        }

        ItemBuilder itemBuilder = new ItemBuilder(Material.GOLD_SWORD, "&c&lCranked &f&lGrinding &c&lSword");

        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "grindingSword");
        nbtItem.setString("grindingSwordUUID", UUID.randomUUID().toString());
        nbtItem.addCompound("grindingSwordEnchants");


        receiver.getInventory().addItem(nbtItem.getItem());

    }

    @SubCommand("uuid")
    @Permission("cranked.admin")
    public void checkUuidCommand(final Player player) {
        ItemStack itemStack = player.getItemInHand();
        if(!GrindingSwordAPI.isGrindingSword(itemStack)) return;
        player.sendMessage(CC.translate("&cGrinding Sword UUID: &f" + GrindingSwordAPI.getGrindingSwordUUID(itemStack)));
    }
}
