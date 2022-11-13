package net.crankedpvp.cratekeys.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.cratekeys.items.CratePlacementItem;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("admincrate")
@Alias({"acrate","acrates", "admincrates"})
public class CommandAdminCrate extends CommandBase {

    @Default
    @Permission("cratekeys.admin")
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;
        player.sendMessage("");
        player.sendMessage(CC.RedB + "Admin Crate Commands");
        //player.sendMessage(CC.Red + "/acrate additem <percentage> <rarity>");
        //player.sendMessage(CC.Red + "/acrate removeitem <rarity>");
        player.sendMessage(CC.Red + "/acrate givekey <rarity> <amount> [IGN]");
        player.sendMessage(CC.Red + "/acrate givecrate <rarity>");

        player.sendMessage("");
    }

    /*
    @Permission("cratekeys.admin")
    @SubCommand("additem")
    public void addItem(CommandSender sender, @Completion("#range:0-100") Double chance, @Completion("#enum") CrateType type) {
        Player player = ((Player)sender);
        ItemStack item = player.getItemInHand().clone();
        if (item == null || item.getType() == Material.AIR) {
            player.sendMessage(CC.RedB + "(!) " + CC.Red + "You can't add air to a crate!");
            return;
        }
        LootTableAPI.g
        Map<ItemStack, Double> items = CrankedCrateKeysAPI.getItems(type);
        items.put(item, chance);
        CrankedCrateKeysAPI.setItems(type, items);
        CrankedCrateKeysPlugin.getInstance().getCrateLootManager().getCachedCrateLoot().put(type, CrankedCrateKeysAPI.getItems(type));
        player.sendMessage(CC.translate("&a&l(!)&a Added " + item.getItemMeta().getDisplayName() + " &ato " + type.getPrefixedName() + " &awith a &7" + chance + " &a% chance."));
    }

    @Permission("cratekeys.admin")
    @SubCommand("removeitem")
    public void removeItem(CommandSender sender, @Completion("#enum") CrateType type) {
        Player player = ((Player)sender);
        ItemStack item = player.getItemInHand().clone();
        if (item == null || item.getType() == Material.AIR) {
            player.sendMessage(CC.RedB + "(!) " + CC.Red + "You can't remove air from a crate!");
            return;
        }
        Map<ItemStack, Double> items = CrankedCrateKeysAPI.getItems(type);
        for (Map.Entry<ItemStack, Double> entry : items.entrySet()) {
            if (entry.getKey().equals(item)) {
                item = entry.getKey();
                break;
            }
        }
        if (!items.containsKey(item)) {
            player.sendMessage(CC.RedB + "(!) " + CC.Red + "Could not find item!");
            return;
        }
        items.remove(item);
        CrankedCrateKeysAPI.setItems(type, items);
        CrankedCrateKeysPlugin.getInstance().getCrateLootManager().getCachedCrateLoot().put(type, CrankedCrateKeysAPI.getItems(type));
        player.sendMessage(CC.translate("&a&l(!)&a Removed " + item.getItemMeta().getDisplayName() + " &afrom " + type.getPrefixedName() + "&a."));
    }

     */

    @Permission("cratekeys.admin")
    @SubCommand("givekey")
    public void giveKey(CommandSender sender, @Completion("#enum") CrateKeyType type, Integer amount, @Optional Player forPlayer) {
        if (amount == null) {
            amount = 1;
        }
        if (forPlayer == null) {
            if (sender instanceof Player) {
                Player player = ((Player) sender);
                CrankedCrateKeysAPI.givePlayerKeys(player, type, amount);
                player.sendMessage(CC.translate("&a&l(!)&a You have received " + amount + " &a " + type.getPrefixedName() + " &acratekeys."));
            }
        } else {
            CrankedCrateKeysAPI.givePlayerKeys(forPlayer, type, amount);
            forPlayer.sendMessage(CC.translate("&a&l(!)&a You have received " + amount + " &a " + type.getPrefixedName() + " &acratekeys."));

        }

    }

    @Permission("cratekeys.admin")
    @SubCommand("givecrate")
    public void giveCrate(Player sender, @Completion("#enum") CrateKeyType type) {
        sender.sendMessage(CC.translate("&a&l(!)&a You have received a " +type.getName() + " Crate."));
        ItemStack item = CratePlacementItem.getItem(type);
        PlayerUtils.giveOrDropProtectedItem(sender, item, 60);

    }




}
