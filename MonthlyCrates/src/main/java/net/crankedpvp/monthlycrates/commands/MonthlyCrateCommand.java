package net.crankedpvp.monthlycrates.commands;

import lombok.SneakyThrows;
import net.crankedpvp.monthlycrates.MonthlyCratesPlugin;
import net.crankedpvp.monthlycrates.inventory.AdminInventory;
import net.crankedpvp.monthlycrates.managers.MonthlyCrateManager;
import net.crankedpvp.monthlycrates.struct.LootType;
import net.crankedpvp.monthlycrates.utils.Base64;
import net.crankedpvp.monthlycrates.utils.Utils;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;

@Command("monthlycrate")
@Alias({"monthlycrates", "crankedcrate", "mc", "cc"})
public class MonthlyCrateCommand extends CommandBase {

    private final MonthlyCratesPlugin plugin;
    private final MonthlyCrateManager monthlyCrateManager;
    public MonthlyCrateCommand(MonthlyCratesPlugin plugin) {
        this.plugin = plugin;
        this.monthlyCrateManager = plugin.getMonthlyCrateManager();
    }

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player)commandSender;
        AdminInventory adminInventory = new AdminInventory(player);
        adminInventory.getUI().open(player);
    }

    @SubCommand("list")
    @Permission("cranked.admin")
    public void listCommand(CommandSender commandSender) {
        Player player = (Player)commandSender;
        commandSender.sendMessage("");
        commandSender.sendMessage(Utils.fixColor("&bMonthly Crates"));
        this.monthlyCrateManager.getMonthlyCrateObjects().forEach(monthlyCrate -> commandSender.sendMessage(Utils.fixColor(" &b* &f" + monthlyCrate.getId())));
        player.playSound(player.getLocation(), Sound.FIREWORK_LAUNCH, 2.0F, 2.0F);
    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(CommandSender commandSender, @Optional @Completion("#monthlycrates") String monthlycrate) {
        Player sender = (Player) commandSender;
        sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        if (monthlycrate == null) {
            this.monthlyCrateManager.clearMonthlyCrateMap();
            this.monthlyCrateManager.initializeAll();
            sender.sendMessage(Utils.fixColor("&aYou have successfully reloaded all monthlycrates"));
            return;
        }

        this.monthlyCrateManager.reloadMonthlyCrate(monthlycrate);
        sender.sendMessage(Utils.fixColor("&aYou have successfully reloaded the " + monthlycrate + " monthlycrate"));

    }

    @SubCommand("create")
    @Permission("cranked.admin")
    public void createCommand(CommandSender commandSender, String name) {
        Player sender = (Player)commandSender;
        if (this.monthlyCrateManager.isMonthlyCrate(name)) {
            sender.sendMessage(Utils.fixColor("&cThis is already a registered monthly crate"));
            sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        this.monthlyCrateManager.createDefaultConfig(name);
        this.monthlyCrateManager.initialize(name);
        sender.sendMessage(Utils.fixColor("&aSuccessfully created the monthlycrate of name: " + name));
        sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    @SubCommand("delete")
    @Permission("cranked.admin")
    public void deleteCommand(CommandSender commandSender, @Completion("#monthlycrates") String name) {
        Player player = (Player)commandSender;
        if (this.monthlyCrateManager.isMonthlyCrate(name)) {
            this.monthlyCrateManager.removeMonthlyCrate(name);
            this.monthlyCrateManager.deleteConfig(name);
            player.sendMessage(Utils.fixColor("&cYou have deleted the monthlycrate of name: " + name));
            player.playSound(player.getLocation(), Sound.ANVIL_BREAK, 2.0F, 2.0F);
        } else {
            player.sendMessage(Utils.fixColor("&cThat is not a valid monthlycrate"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
        }
    }

    @SubCommand("addreward")
    @Alias({"additem", "addloot"})
    @Permission("cranked.admin")
    @WrongUsage("/monthlycrate additem [monthlycrate] [chance] [loot-type]")
    public void addItemCommand(CommandSender commandSender, @Completion("#monthlycrates") final String name, final Integer chance, @Completion("#enum") final LootType lootType) throws IOException {

        Player player = (Player)commandSender;
        File file = new File(this.plugin.getDataFolder() + "/MonthlyCrates/" + name + ".yml");
        if(file.exists()) {
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file);
            String itemName = ChatColor.stripColor(player.getItemInHand().getItemMeta().getDisplayName()).replace(".", "").replace(" ", "");
            String toBase64 = Base64.serialize(player.getItemInHand());
            if(!yamlConfiguration.contains("rewards") || !yamlConfiguration.getConfigurationSection("rewards").getKeys(true).contains(itemName + player.getItemInHand().getAmount())) {
                yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".item", toBase64);
                yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".chance", chance);
                yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".loot-type", lootType.name());
                yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".special-name", "&f&l* " + player.getItemInHand().getAmount() + "x " + player.getItemInHand().getItemMeta().getDisplayName());
                yamlConfiguration.save(file);
                player.sendMessage(Utils.fixColor("&aAdded Item to monthlycrate: " + name));
                player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0F, 2.0F);
                this.monthlyCrateManager.reloadMonthlyCrate(name);
            } else {
                player.sendMessage(Utils.fixColor("&cThis item is already in the monhtlycrate"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            }
        }
    }

    @SneakyThrows
    @SubCommand("removereward")
    @Alias({"removeitem", "removeloot"})
    @Permission("cranked.admin")
    @WrongUsage("/monthlycrate removeitem [monthlycrate]")
    public void removeItemCommand(CommandSender commandSender, @Completion("#monthlycrates") String name) {
        Player player = (Player)commandSender;
        ItemStack itemStack = player.getItemInHand();
        File file = new File(this.plugin.getDataFolder() + "/MonthlyCrates/" + name + ".yml");
        if (file.exists()) {
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file);
            String itemName = ChatColor.stripColor(itemStack.getItemMeta().getDisplayName()).replace(".", "").replace(" ", "");
            if (!yamlConfiguration.contains("rewards")) {
                player.sendMessage(Utils.fixColor("&cThis monthlycrate does not have this reward in"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }
            if (yamlConfiguration.getConfigurationSection("rewards").getKeys(true).contains(itemName + itemStack.getAmount())) {
                yamlConfiguration.set("rewards." + itemName + itemStack.getAmount(), null);
                yamlConfiguration.save(file);
                player.sendMessage(Utils.fixColor("&aSuccessfully removed item from monthlycrate"));
                player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 2.0F, 2.0F);
                this.monthlyCrateManager.reloadMonthlyCrate(name);
            } else {
                player.sendMessage(Utils.fixColor("&cThis monthlycrate does not have this reward in"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            }
        }
    }


    @SubCommand("give")
    @Permission("cranked.admin")
    public void giveCommand(CommandSender commandSender, @Completion("#players") final Player player, @Completion("#monthlycrates") final String name, Integer amount) {
        if (!player.isOnline()) {
            commandSender.sendMessage(Utils.fixColor("&cThat player is not online"));
            if(commandSender instanceof Player)
                ((Player)commandSender).playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        if (!this.monthlyCrateManager.isMonthlyCrate(name)) {
            commandSender.sendMessage(Utils.fixColor("&cThe crate by name " + name + " is not a valid crate"));
            if(commandSender instanceof Player)
                ((Player)commandSender).playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        amount = (amount <= 0) ? 1 : amount;
        player.getInventory().addItem(this.monthlyCrateManager.getMonthlyCrate(name).createMonthlyCrate(amount, player));
        commandSender.sendMessage(Utils.fixColor("&cGiven monthlycrate to " + player.getName()));
        player.sendMessage(Utils.fixColor("&cReceived the " + name + " monthlycrate"));
        player.playSound(player.getLocation(), Sound.ITEM_PICKUP, 2.0F, 2.0F);
    }

    @SubCommand("disable")
    @Permission("cranked.admin")
    public void disableCommand(CommandSender commandSender, @Completion("#monthlycrates") String name) {
        if (!this.monthlyCrateManager.isMonthlyCrate(name))
            return;
        File file = new File(this.plugin.getDataFolder() + "/MonthlyCrates/" + name + ".yml");
        if (file.renameTo(new File(this.plugin.getDataFolder() + "/MonthlyCrates/-" + name + ".yml"))) {
            this.monthlyCrateManager.removeMonthlyCrate(name);
            commandSender.sendMessage(Utils.fixColor("&cDisabled monthlycrate: " + name));
            Player player = (Player)commandSender;
            player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        }
    }

    @SubCommand("enable")
    @Permission("cranked.admin")
    public void enableCommand(CommandSender commandSender, String name) {
        if (this.monthlyCrateManager.isMonthlyCrate(name))
            return;
        File file = new File(this.plugin.getDataFolder() + "/MonthlyCrates/-" + name + ".yml");
        if (file.renameTo(new File(this.plugin.getDataFolder() + "/MonthlyCrates/" + name + ".yml"))) {
            this.monthlyCrateManager.initialize(name);
            commandSender.sendMessage(Utils.fixColor("&aEnabled monthlycrate: " + name));
            Player player = (Player)commandSender;
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        }
    }

    @SubCommand("help")
    @Permission("cranked.admin")
    public void helpMessage(CommandSender commandSender) {
        commandSender.sendMessage(Utils.fixColor("&a-------[ &2MonthlyCrates &a]-------"));
        commandSender.sendMessage(Utils.fixColor("&a[] &8- &7Optional argument"));
        commandSender.sendMessage(Utils.fixColor("&2<> &8- &7Required argument"));
        commandSender.sendMessage("");
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc create <name>"));
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc delete <name>"));
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc enable <name>"));
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc disable <name>"));
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc additem <monthlycrate> <chance>"));
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc removeitem <monthlycrate>"));
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc reload [monthlycrate]"));
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc list"));
        commandSender.sendMessage(Utils.fixColor(" &2* &a/mc give <player> <monthlycrate> <amount>"));
        commandSender.sendMessage(Utils.fixColor("&a-------[ &2MonthlyCrates &a]-------"));
        if(commandSender instanceof Player) {
            Player player = (Player) commandSender;
            player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0F, 2.0F);
        }
    }

}
