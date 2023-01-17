// =============================================== //
// Recompile disabled. Please run Recaf with a JDK //
// =============================================== //

// Decompiled with: CFR 0.152
// Class Version: 8
package net.crankedpvp.rps.rpsutilities;

import com.google.common.collect.Maps;
import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import net.crankedpvp.rps.RPSPlugin;
import net.crankedpvp.rps.players.PlayerData;
import net.crankedpvp.rps.players.wages.InventoryEnum;
import net.crankedpvp.rps.players.wages.RPS;
import net.crankedpvp.rps.players.wages.WageManager;
import net.crankedpvp.rps.utilities.ItemBuilder;
import net.crankedpvp.rps.utilities.MessagesX;
import net.crankedpvp.rps.utilities.Utils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.text.NumberFormat;
import java.util.*;

public class RpsUtilities {
    private final RPSPlugin core;

    public RpsUtilities(RPSPlugin core) {
        this.core = core;
    }

    public void openRps(CommandSender cs) {
        if (!(cs instanceof Player)) {
            return;
        }
        Player player = (Player)cs;
        Set<ItemStack> heads = this.core.getWageManager().getWagers(player.isOp(), player);
        Inventory inv = Bukkit.createInventory(null, 27, Utils.colorize(this.core.getOptions().getFile().getString("Inventory.name").replace("%amount%", String.valueOf(heads.size()))));
        ItemStack[] stacks = heads.toArray(new ItemStack[0]);
        int i = 0;
        while (i < stacks.length) {
            inv.setItem(i, stacks[i]);
            WageManager.ensureSkullTextures(inv, i);
            ++i;
        }
        FileConfiguration file = this.core.getOptions().getFile();
        ItemStack book = new ItemBuilder(Material.BOOK).setName(file.getString("Inventory.items.book.name")).setLore(file.getStringList("Inventory.items.book.lore")).toItemStack();
        inv.setItem(26, book);
        player.openInventory(inv);
        PlayerData data = this.core.getPlayerDataManager().getData(player);
        data.setInventory(inv);
        data.setInventoryEnum(InventoryEnum.RPS_GUI);
        player.updateInventory();
    }

    public void topStats(CommandSender cs, String input) {
        boolean wins;
        if (!(cs instanceof Player)) {
            return;
        }
        Player player = (Player)cs;
        if (input.equalsIgnoreCase("wins")) {
            wins = true;
        } else if (input.equalsIgnoreCase("losses")) {
            wins = false;
        } else {
            this.sendHelp(cs);
            return;
        }
        List<PlayerData> datas = this.core.getWageManager().getTopWagers(wins);
        FPlayer fviewer = FPlayers.getInstance().getByPlayer(player);
        FileConfiguration options = this.core.getOptions().getFile();
        Inventory inv = Bukkit.createInventory(null, 27, Utils.colorize(options.getString(wins ? "Top-Players.Wins.name" : "Top-Players.Losses.name")));
        int i = 0;
        while (i < datas.size()) {
            PlayerData data = datas.get(i);
            ItemStack item = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
            SkullMeta meta = (SkullMeta)item.getItemMeta();
            HashMap<String, String> map = Maps.newHashMap();
            FPlayer fwager = FPlayers.getInstance().getByOfflinePlayer(data.getPlayer());
            map.put("%rank%", String.valueOf(i + 1));
            map.put("%name%", data.getName());
            map.put("%faction%", fwager.getFaction().getTag());
            map.put("%relation_color%", fviewer.getRelationTo(fwager).getColor().toString());
            map.put("%ratio%", String.valueOf(data.getWins() == 0 && data.getLosses() == 0 ? 0.0 : data.getRatio()));
            map.put("%wins%", String.valueOf(data.getWins()));
            map.put("%losses%", String.valueOf(data.getLosses()));
            meta.setOwner(data.getName());
            meta.setDisplayName(Utils.placeHolder(Utils.colorize(options.getString("Top-Players.Wins.items.name")), map, false));
            meta.setLore(Utils.placeHolder(Utils.colorize(options.getStringList(wins ? "Top-Players.Wins.items.lore" : "Top-Players.Losses.items.lore")), map, false));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            item.setItemMeta(meta);
            inv.setItem(i + 9, item);
            ++i;
        }
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 15);
        ItemMeta meta = item.getItemMeta();
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.setDisplayName(Utils.colorize("&c"));
        item.setItemMeta(meta);
        int i2 = 0;
        while (i2 < 27) {
            if (inv.getItem(i2) == null) {
                inv.setItem(i2, item);
            }
            ++i2;
        }
        player.openInventory(inv);
        PlayerData pdata = this.core.getPlayerDataManager().getData(player);
        pdata.setInventoryEnum(InventoryEnum.TOP_STATS_GUI);
        pdata.setInventory(inv);
    }

    public void toggleNot(CommandSender cs) {
        if (!(cs instanceof Player)) {
            return;
        }
        Player player = (Player)cs;
        PlayerData data = this.core.getPlayerDataManager().getData(player);
        if (data.isSendMessage()) {
            data.setSendMessage(false);
            MessagesX.NOT_TOGGLE_OFF.msg(player);
        } else {
            data.setSendMessage(true);
            MessagesX.NOT_TOGGLE_ON.msg(player);
        }
    }

    public void sendHelp(CommandSender cs) {
        MessagesX.HELP_FORMAT.msg(cs);
    }

    public void rig(CommandSender cs, String string) {
        if (!cs.hasPermission("rps.rig")) {
            MessagesX.NO_PERMISSION.msg(cs);
            return;
        }
        HashMap<String, String> map = Maps.newHashMap();
        Optional<PlayerData> opt = this.core.getPlayerDataManager().getDataIgnoreCase(string);
        if (!opt.isPresent()) {
            map.put("%name%", string);
            MessagesX.USER_NOT_FOUND.msg(cs, map, false);
            return;
        }
        PlayerData data = opt.get();
        map.put("%user%", data.getName());
        if (data.isRig()) {
            data.setRig(false);
            MessagesX.RIGLESS.msg(cs, map, false);
        } else {
            data.setRig(true);
            MessagesX.RIG.msg(cs, map, false);
        }
    }

    public void cancel(CommandSender cs) {
        if (!(cs instanceof Player)) {
            return;
        }
        Player player = (Player)cs;
        if (!player.hasPermission("rps.cancel")) {
            MessagesX.NO_PERMISSION.msg(cs);
            return;
        }
        PlayerData data = this.core.getPlayerDataManager().getPlayerData().get(player.getName());
        if (data.getMoney() == -1L) {
            MessagesX.CANCEL_FAIL.msg(player);
            return;
        }
        this.core.getVault().getEconomy().depositPlayer(player, data.getMoney());
        data.setMoney(-1L);
        this.core.getPlayerDataManager().update();
        MessagesX.CANCEL_SUCCESSFUL.msg(player);
    }

    public void createRps(CommandSender cs, String inputMoney, String inputRps) {
        if (!(cs instanceof Player)) {
            return;
        }
        Player player = (Player)cs;

        if (!Utils.isLong(inputMoney)) {
            MessagesX.HELP_FORMAT.msg(player);
            return;
        }
        long money = Long.parseLong(inputMoney);
        PlayerData data = this.core.getPlayerDataManager().loadPlayer(player.getName(), player.getUniqueId());
        if (data.getMoney() != -1L) {
            MessagesX.ALREADY_WAGED.msg(player);
            return;
        }
        if (this.core.getPlayerDataManager().getPlayerData().values().stream().filter(datax -> datax.getMoney() != -1L).count() >= 26L) {
            MessagesX.WAGE_FULL.msg(player);
            return;
        }
        long small = this.core.getOptions().getFile().getLong("Prices.minimum");
        long maximum = this.core.getOptions().getFile().getLong("Prices.maximum");
        if (money < small) {
            MessagesX.AMOUNT_TOO_SMALL.msg(player);
            return;
        }
        if (money > maximum) {
            MessagesX.AMOUNT_TOO_BIG.msg(player);
            return;
        }
        if (this.core.getPlayerDataManager().getBalance(player) < (double)money) {
            MessagesX.INSUFFICIENT_FUNDS.msg(player);
            return;
        }
        switch (inputRps.toLowerCase()) {
            case "r":
            case "rock": {
                data.setWageRps(RPS.ROCK);
                break;
            }
            case "p":
            case "paper": {
                data.setWageRps(RPS.PAPER);
                break;
            }
            case "scissors":
            case "s": {
                data.setWageRps(RPS.SCISSORS);
                break;
            }
            default: {
                MessagesX.HELP_FORMAT.msg(player);
                return;
            }
        }
        data.setMoney(money);
        this.core.getVault().getEconomy().withdrawPlayer(player, money);
        this.core.getRps().getFile().set("Bets." + player.getName() + ".time", System.currentTimeMillis());
        this.core.getRps().saveFile();
        HashMap<String, String> map = Maps.newHashMap();
        map.put("%amount%", NumberFormat.getNumberInstance(Locale.US).format(money));
        MessagesX.WAGE_CREATE.msg(player, map, false);
        this.core.getPlayerDataManager().update();
    }

    public void sendStats(CommandSender cs, String input) {
        PlayerData data;
        HashMap<String, String> map = Maps.newHashMap();
        if (input == null) {
            if (!(cs instanceof Player)) {
                return;
            }
            data = this.core.getPlayerDataManager().getPlayerData().get(cs.getName());
        } else {
            if (!cs.hasPermission("rps.stats.other")) {
                MessagesX.NO_PERMISSION.msg(cs);
                return;
            }
            Optional<PlayerData> opt = this.core.getPlayerDataManager().getDataIgnoreCase(input);
            if (!opt.isPresent()) {
                map.put("%name%", input);
                MessagesX.USER_NOT_FOUND.msg(cs, map, false);
                return;
            }
            data = opt.get();
        }
        String name = data.getName();
        double ratio = data.getRatio();
        int wins = data.getWins();
        int losses = data.getLosses();
        map.put("%player%", name);
        map.put("%ratio%", String.valueOf(ratio));
        map.put("%wins%", String.valueOf(wins));
        map.put("%losses%", String.valueOf(losses));
        MessagesX.STATS.msg(cs, map, false);
    }

    public void reloadFiles(CommandSender cs) {
        if (!cs.hasPermission("rps.reload")) {
            MessagesX.NO_PERMISSION.msg(cs);
            return;
        }
        this.core.getOptions().reloadFile();
        this.core.getRps().reloadFile();
        this.core.getPlayerBase().reloadFile();
        this.core.getMessages().reloadFile();
        MessagesX.repairPaths(this.core.getMessages());
        MessagesX.RELOADED.msg(cs);
        this.core.getPlayerDataManager().loadFrom();
        this.core.getRps().getFile().getConfigurationSection("Bets").getKeys(false).forEach(name -> {
            RPS rps = RPS.valueOf(this.core.getRps().getFile().getString("Bets." + name + ".rps"));
            int money = this.core.getRps().getFile().getInt("Bets." + name + ".money");
            PlayerData data = this.core.getPlayerDataManager().getData(name);
            data.setMoney(money);
            data.setWageRps(rps);
        });
        this.core.getPlayerDataManager().update();
    }
}
 