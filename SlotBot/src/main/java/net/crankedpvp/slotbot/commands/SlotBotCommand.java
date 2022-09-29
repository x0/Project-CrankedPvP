package net.crankedpvp.slotbot.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.serializer.item.ItemStackSerializer;
import net.crankedpvp.slotbot.SlotBotAPI;
import net.crankedpvp.slotbot.SlotBotPlugin;
import net.crankedpvp.slotbot.inventory.SlotBotInventory;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;

@Command("slot")
@Alias({"slotbot", "bot"})
public class SlotBotCommand extends CommandBase {

    private final SlotBotPlugin plugin;
    public SlotBotCommand(SlotBotPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender) {

        SlotBotInventory slotBotInventory = new SlotBotInventory((Player) commandSender);
        slotBotInventory.getSlotBotInventory().open((Player)commandSender);

    }

    @SubCommand("give")
    @Permission("cranked.admin")
    @WrongUsage("&c/slotbot give <player> [amount]")
    public void giveCommand(final CommandSender commandSender, @Completion("#players") final Player receiver, @Optional Integer amount) {
        if(amount == null) amount = 1;
        receiver.getInventory().addItem(SlotBotAPI.getSlotBotTicket(amount));
    }

    @SubCommand("addrewards")
    @Alias({"addrewards", "additem", "addloot"})
    @Permission("cranked.admin")
    @WrongUsage("&c/slotbot additem <chance>")
    public void addItemCommand(final CommandSender commandSender, final Integer chance) {
        Player player = (Player)commandSender;
        FileConfiguration yamlConfiguration = this.plugin.getConfig();
        String itemName = ChatColor.stripColor(player.getItemInHand().getItemMeta().getDisplayName());
        String toBase64 = ItemStackSerializer.serialize(player.getItemInHand());
        if(!yamlConfiguration.contains("rewards") || !yamlConfiguration.getConfigurationSection("rewards").getKeys(true).contains(itemName + player.getItemInHand().getAmount())) {
            yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".item", toBase64);
            yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".chance", chance);
            this.plugin.saveConfig();
            player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0F, 2.0F);
            SlotBotAPI.updateHashMap();
            player.sendMessage(CC.translate("&aAdded " + player.getItemInHand().getItemMeta().getDisplayName() + "&r &ato slot bot loot"));
        }
    }

}
