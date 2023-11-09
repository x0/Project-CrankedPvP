package net.crankedpvp.lootboxes.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.inventory.AdminLootboxInventory;
import net.crankedpvp.lootboxes.inventory.CurrentLootboxInventory;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.Lootbox;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Command("lootbox")
@Alias({"lootboxes", "lb", "crankedlootbox", "mc"})
public class LootboxCommand extends CommandBase {

    private final CrankedLootboxes plugin;
    public LootboxCommand(CrankedLootboxes plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;

        if(player.hasPermission("cranked.admin")) {
            sendAdminHelpMessage(player);
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            return;
        }

        CurrentLootboxInventory currentLootboxInventory = new CurrentLootboxInventory(player, plugin);
        currentLootboxInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("help")
    @Alias("support")
    @WrongUsage("&eUsage: /lootbox help")
    @Permission("cranked.admin")
    public void helpCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;

        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        sendAdminHelpMessage(player);
    }

    @SubCommand("create")
    @Alias({"make", "new"})
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox create <name> [amount of rewards]")
    public void createCommand(CommandSender commandSender, String lootbox, @Optional Integer amountOfRewards) {
        Player player = (Player) commandSender;
        if(amountOfRewards == null) amountOfRewards = 1;
        if(plugin.getLootboxRegister().isLootbox(lootbox)) {
            player.sendMessage(Language.PREFIX.getMessage() + Language.ALREADY_LOOTBOX.getMessage().replace("%lootbox%", lootbox));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(player.getItemInHand() == null) {
            plugin.getLootboxManager().createLootbox(lootbox, amountOfRewards);
        } else {
            plugin.getLootboxManager().createLootboxFromItemStack(player.getItemInHand(), lootbox, amountOfRewards);
        }
        player.sendMessage(Language.PREFIX.getMessage() + Language.CREATED_LOOTBOX.getMessage().replace("%lootbox%", lootbox));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        plugin.registerCommandCompletion();
    }

    @SubCommand("delete")
    @Alias({"del"})
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox delete <lootbox>")
    public void deleteCommand(CommandSender commandSender, @Completion("#lootboxes") String lootbox) {
        Player player = (Player) commandSender;
        if(!plugin.getLootboxRegister().isLootbox(lootbox)) {
            player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_INVALID.getMessage().replace("%lootbox%", lootbox));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        player.sendMessage(Language.PREFIX.getMessage() + Language.DELETED_LOOTBOX.getMessage().replace("%lootbox%", lootbox));
        player.playSound(player.getLocation(), Sound.LAVA_POP, 2.0F, 2.0F);
        plugin.getLootboxManager().deleteConfig(lootbox);
        plugin.getLootboxRegister().removeLootbox(lootbox);
    }

    @SubCommand("disable")
    @Alias("unload")
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox disable <lootbox>")
    public void disableCommand(CommandSender commandSender, @Completion("#lootboxes") String lootbox) {
        Player player = (Player) commandSender;

        if (!this.plugin.getLootboxRegister().isLootbox(lootbox)) {
            player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_INVALID.getMessage().replace("%lootbox%", lootbox));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        File file = new File(this.plugin.getDataFolder() + "/Lootboxes/" + lootbox + ".yml");
        if (file.renameTo(new File(this.plugin.getDataFolder() + "/Lootboxes/-" + lootbox + ".yml"))) {
            this.plugin.getLootboxRegister().removeLootbox(lootbox);
            player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_DISABLED.getMessage().replace("%lootbox%", lootbox));
            player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        }
    }

    @SubCommand("enable")
    @Alias("load")
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox enable <lootbox>")
    public void enableCommand(CommandSender commandSender, @Completion("#lootboxes") String lootbox) {
        Player player = (Player) commandSender;

        if (this.plugin.getLootboxRegister().isLootbox(lootbox)) {
            player.sendMessage(Language.PREFIX.getMessage() + Language.ALREADY_LOOTBOX.getMessage().replace("%lootbox%", lootbox));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        File file = new File(this.plugin.getDataFolder() + "/Lootboxes/-" + lootbox + ".yml");
        if (file.renameTo(new File(this.plugin.getDataFolder() + "/Lootboxes/" + lootbox + ".yml"))) {
            this.plugin.getLootboxManager().initialize(lootbox);
            player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_ENABLED.getMessage().replace("%lootbox%", lootbox));
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        }
    }

    @SubCommand("reload")
    @Alias("restart")
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox reload [lootbox]")
    public void reloadCommand(CommandSender commandSender, @Optional @Completion("#lootboxes") String lootbox) {
        Player player = (Player) commandSender;

        if(lootbox == null) {
            player.sendMessage(Language.PREFIX.getMessage() + Language.RELOADED_ALL.getMessage());
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            this.plugin.getLootboxRegister().clearLootboxMap();
            this.plugin.getLootboxManager().initializeAll();
            this.plugin.getFileHandler().load();
            return;
        }
        if (this.plugin.getLootboxRegister().getLootboxes().containsKey(lootbox)) {
            player.sendMessage(Language.PREFIX.getMessage() + Language.RELOADED_SINGULAR.getMessage().replace("%lootbox%", lootbox));
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            this.plugin.getLootboxRegister().removeLootbox(lootbox);
            this.plugin.getLootboxManager().initialize(lootbox);
            return;
        }
        player.sendMessage(Language.LOOTBOX_INVALID.getMessage().replace("%lootbox%", lootbox));
        player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
    }

    @SubCommand("list")
    @Alias({"all", "view"})
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox list")
    public void listCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;

        AdminLootboxInventory adminLootboxInventory = new AdminLootboxInventory(player, this.plugin, false);
        adminLootboxInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("viewweekly")
    @Alias({"weekly", "weeklylootbox"})
    @WrongUsage("&eUsage: /lootbox weekly")
    public void viewWeeklyCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;
        CurrentLootboxInventory currentLootboxInventory = new CurrentLootboxInventory(player, plugin);
        currentLootboxInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("setweekly")
    @Alias({"setweekly", "setweeklylootbox"})
    @WrongUsage("&eUsage: /lootbox setweekly <lootbox>")
    @Permission("cranked.admin")
    public void setWeeklyCommand(CommandSender commandSender, @Completion("#lootboxes") String lootbox) {
        Player player = (Player) commandSender;

        if (!this.plugin.getLootboxRegister().isLootbox(lootbox)) {
            player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_INVALID.getMessage().replace("%lootbox%", lootbox));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        this.plugin.getLootboxRegister().setWeeklyLootbox(this.plugin.getLootboxRegister().getLootbox(lootbox));
        player.sendMessage(Language.PREFIX.getMessage() + CC.translate("&aSuccessfully set weekly lootbox to " + lootbox));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    @SubCommand("give")
    @Alias("send")
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox give <player> <lootbox> [amount]")
    public void giveCommand(CommandSender commandSender, @Completion("#players")Player player, @Completion("#lootboxes") String lootbox, @Optional Integer amount) {
        if(amount == null) amount = 1;

        if(!player.isOnline()) {
            player.sendMessage(Language.PREFIX.getMessage() + CC.translate("&cThat player is not online"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(!this.plugin.getLootboxRegister().isLootbox(lootbox)) {
            commandSender.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_INVALID.getMessage().replace("%lootbox%", lootbox));
            //sender.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        this.plugin.getLootboxManager().giveLootbox(player, this.plugin.getLootboxRegister().getLootbox(lootbox), amount);
        commandSender.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_GIVEN.getMessage().replace("%lootbox%", lootbox));
        //sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        //player.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_RECEIVED.getMessage().replace("%lootbox%", CC.translate(this.plugin.getLootboxRegister().getLootbox(lootbox).getDisplayName())));
    }

    @SubCommand("giveall")
    @Alias("sendall")
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox giveall <lootbox> [amount]")
    public void giveCommand(CommandSender commandSender, @Completion("#lootboxes") String lootbox, @Optional Integer amount) {
        if(amount == null) amount = 1;

        if(!this.plugin.getLootboxRegister().isLootbox(lootbox)) {
            commandSender.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_INVALID.getMessage().replace("%lootbox%", lootbox));
            SoundUtils.tryPlayErrorSound(commandSender);
            return;
        }

        commandSender.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_GIVEN.getMessage().replace("%lootbox%", lootbox));
        SoundUtils.tryPlaySuccessSound(commandSender);

        final Map<String, Integer> ipMap = new HashMap<>();
        for (final Player p : Bukkit.getOnlinePlayers()) {
            if(commandSender instanceof Player) {
                if(p.getUniqueId().toString().equals(((Player) commandSender).getUniqueId().toString())) {
                    continue;
                }
            }
            final String ip = p.getAddress().getAddress().toString();
            if (ipMap.containsKey(ip) && ipMap.get(ip) > 0) {
                continue;
            }

            this.plugin.getLootboxManager().giveLootbox(p, this.plugin.getLootboxRegister().getLootbox(lootbox), amount);
            p.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_RECEIVED.getMessage().replace("%lootbox%",  CC.translate(this.plugin.getLootboxRegister().getLootbox(lootbox).getDisplayName())));

            p.playSound(p.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
            ipMap.put(ip, ipMap.getOrDefault(ip, 0) + 1);
        }
    }


    @SubCommand("addreward")
    @Alias({"additem", "addloot"})
    @Permission("cranked.admin")
    @WrongUsage("&eUsage: /lootbox addreward <lootbox> <chance> [jackpot]")
    public void addItemCommand(CommandSender commandSender, @Completion("#lootboxes") String lootbox, Double chance, @Optional Boolean jackpot) {
        if (jackpot == null)
            jackpot = false;
        this.plugin.getLootboxManager().addItem((Player)commandSender, lootbox, chance, jackpot);
    }

    @SubCommand("removereward")
    @Alias({"removeitem", "removeloot"})
    @Permission("cranked.admin")
    public void removeItemCommand(CommandSender commandSender, @Completion("#lootboxes") String lootbox) {
        Player player = (Player)commandSender;
        this.plugin.getLootboxManager().removeItemFromLootbox(player, player.getItemInHand(), lootbox);
    }

    @SubCommand("clearrewardsinalllootboxes")
    @Permission("*")
    public void clear(CommandSender commandSender) {
        if(commandSender instanceof Player) return;
        this.plugin.getLootboxRegister().getLootboxes().forEach((lootboxName, lootbox) -> {
            lootbox.getRewards().clear();

            File file = new File(this.plugin.getDataFolder() + "/Lootboxes/" + lootboxName + ".yml");
            if (file.exists()) {
                YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file);
                yamlConfiguration.set("rewards", null);
                try {
                    yamlConfiguration.save(file);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
        commandSender.sendMessage(CC.translate("&aSuccessfully cleared all lootbox rewards"));

    }

    @SubCommand("half")
    @Alias({"leftorright", "halfgen", "randomhalf"})
    @WrongUsage("/lb half <lootbox> [left/right]")
    @Permission("cranked.admin")
    public void giveHalf(final Player player, String lootbox, @Optional String half) {

        if(!this.plugin.getLootboxRegister().isLootbox(lootbox)) {
            player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_INVALID.getMessage().replace("%lootbox%", lootbox));
            SoundUtils.tryPlayErrorSound(player);
            return;
        }

        Lootbox lootboxObject = this.plugin.getLootboxRegister().getLootbox(lootbox);

        if(half == null) {
            player.getInventory().addItem(lootboxObject.buildLeftOrRightHalf());
            return;
        }
        half = half.toLowerCase(Locale.ROOT).equals("left") ? "left" : "right";
        player.getInventory().addItem(lootboxObject.buildHalf(half));
        player.sendMessage(CC.translate("&aGiven " + half + " half for " + lootbox));
    }

    private void sendAdminHelpMessage(Player player) {
        player.sendMessage("");
        player.sendMessage(CC.translate("&cCranked&fPvP &8| &cLootboxes"));
        player.sendMessage(CC.translate("&c[] &8- &fOptional Argument"));
        player.sendMessage(CC.translate("&4<> &8- &fRequired Argument"));
        player.sendMessage("");
        player.sendMessage(CC.translate(" &c* &f/lootbox create <name> [amount of rewards]"));
        player.sendMessage(CC.translate(" &c* &f/lootbox delete <name>"));
        player.sendMessage(CC.translate(" &c* &f/lootbox enable <name>"));
        player.sendMessage(CC.translate(" &c* &f/lootbox disable <name>"));
        player.sendMessage(CC.translate(" &c* &f/lootbox additem <name> <chance> [jackpot]"));
        player.sendMessage(CC.translate(" &c* &f/lootbox removeitem <name>"));
        player.sendMessage(CC.translate(" &c* &f/lootbox reload [lootbox]"));
        player.sendMessage(CC.translate(" &c* &f/lootbox list"));
        player.sendMessage(CC.translate(" &c* &f/lootbox viewweekly"));
        player.sendMessage(CC.translate(" &c* &f/lootbox setweekly <lootbox>"));
        player.sendMessage(CC.translate(" &c* &f/lootbox give <player> <lootbox> [amount]"));
        player.sendMessage(CC.translate(" &c* &f/lootbox giveall <lootbox> [amount]"));
        player.sendMessage("");
    }
}
