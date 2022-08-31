package net.crankedpvp.monthlycrates.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.monthlycrates.MonthlyCratesPlugin;
import net.crankedpvp.monthlycrates.inventory.AdminInventory;
import net.crankedpvp.monthlycrates.managers.MonthlyCrateManager;
import net.crankedpvp.monthlycrates.struct.LootType;
import net.crankedpvp.monthlycrates.utils.Base64;
import net.crankedpvp.monthlycrates.utils.Utils;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;

@Command("monthlycrate")
@Alias({"monthlycrates", "crankedcrate", "crankedcrates", "mc", "cc"})
public class MonthlyCrateCommand extends CommandBase {

    private final MonthlyCratesPlugin plugin;
    private final MonthlyCrateManager monthlyCrateManager;
    public MonthlyCrateCommand(MonthlyCratesPlugin plugin) {
        this.plugin = plugin;
        this.monthlyCrateManager = plugin.getMonthlyCrateManager();
    }

    @Default
    @Permission("monthlycrates.*")
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player)commandSender;
        AdminInventory adminInventory = new AdminInventory(player);
        adminInventory.getUI().open(player);
    }

    @SubCommand("reload")
    @Permission("monthlycrates.*")
    public void reloadCommand(CommandSender commandSender, @Optional String monthlycrate) {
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
    @Permission("monthlycrates.*")
    public void createCommand(CommandSender commandSender, String name) {
        Player sender = (Player)commandSender;
        if (this.monthlyCrateManager.isMonthlyCrate(name)) {
            sender.sendMessage(CC.translate("&cThis is already a registered monthly crate"));
            sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        this.monthlyCrateManager.createDefaultConfig(name);
        this.monthlyCrateManager.initialize(name);
        sender.sendMessage(CC.translate("&aSuccessfully created the monthlycrate of name: " + name));
        sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    @SubCommand("addreward")
    @Alias({"additem", "addloot"})
    @Permission("monhtlycrates.*")
    @WrongUsage("/monthlycrate additem [monthlycrate] [chance] [loot-type]")
    public void addItemCommand(CommandSender commandSender, String name, Integer chance, LootType lootType) throws IOException {

        Player player = (Player)commandSender;
        File file = new File(this.plugin.getDataFolder() + "/MonthlyCrates/" + name + ".yml");
        if(file.exists()) {
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file);
            String itemName = ChatColor.stripColor(player.getItemInHand().getItemMeta().getDisplayName());
            String toBase64 = Base64.serialize(player.getItemInHand());
            if(!yamlConfiguration.contains("rewards") || !yamlConfiguration.getConfigurationSection("rewards").getKeys(true).contains(itemName + player.getItemInHand().getAmount())) {
                yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".item", toBase64);
                yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".chance", chance);
                yamlConfiguration.set("rewards." + itemName + player.getItemInHand().getAmount() + ".loot-type", lootType.name());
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

}
