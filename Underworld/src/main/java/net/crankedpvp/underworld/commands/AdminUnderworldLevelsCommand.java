package net.crankedpvp.underworld.commands;

import lombok.SneakyThrows;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.inventories.players.UnderworldLevelsUI;
import net.crankedpvp.underworld.struct.config.ConfigManager;
import net.crankedpvp.underworld.struct.events.UnderworldPlayerLevelUpEvent;
import net.crankedpvp.underworld.struct.items.UnderworldLevelSkip;
import net.crankedpvp.underworld.struct.items.WaveSpawnerItem;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("cul")
@Alias({"uwl", "uwlevels", "uwlevel"})
public class AdminUnderworldLevelsCommand extends CommandBase {

    private final UnderworldLevelManager underworldLevelManager;
    private final UnderworldPlayerManager underworldPlayerManager;
    private final ConfigManager configManager;

    public AdminUnderworldLevelsCommand(UnderworldPlugin plugin) {
        this.underworldLevelManager = plugin.getUnderworldLevelManager();
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
        this.configManager = plugin.getConfigManager();
    }

    @Default
    @Permission("cranked.admin")
    public void onCommand(final CommandSender sender) {

    }

    @SubCommand("resetban")
    @Permission("cranked.admin")
    @WrongUsage("&c/uwlevel resetban <player>")
    public void resetBanCommand(final CommandSender sender, final Player player) {
        this.underworldPlayerManager.getOrCreate(player).resetBanTime();
    }

    @SubCommand("additem")
    @Permission("cranked.admin")
    @WrongUsage("&c/uwlevel additem <level>")
    public void onLevelItemCreateCommand(final Player player, final Integer level) {
        if (ItemUtils.isAirOrNull(player.getItemInHand())) {
            player.sendMessage(CC.Red + "You need an item in your hand to execute this command");
            return;
        }

        this.underworldLevelManager.getFromCache(level).getReward().addItemOnClaim(player.getItemInHand().clone());
    }

    @SubCommand("levelskip")
    @Permission("cranked.admin")
    @WrongUsage("&c/uwlevel additem <amount> [player]")
    public void onLevelSkipItemCommand(final CommandSender sender, final Integer amount, @Optional Player player) {
        if (player != null) {
            PlayerUtils.giveOrDropProtectedItem(player, UnderworldLevelSkip.getItem(amount), 10);
            return;
        }

        if (sender instanceof Player) {
            PlayerUtils.giveOrDropProtectedItem(((Player) sender), UnderworldLevelSkip.getItem(amount), 10);
        }
    }

    @SubCommand("addcommand")
    @Permission("cranked.admin")
    @WrongUsage("&c/uwlevel addcommand <level> <command with \"-\"> <name>")
    public void onLevelCommandCreateCommand(Player player, Integer level, String command, String[] name) {
        command = command.replace("-", " ");
        this.underworldLevelManager.getFromCache(level).getReward().addCommandOnClaim(command, String.join(" ", name));
    }

    @SubCommand("levelgui")
    @Permission("cranked.admin")
    public void onLevelGuiOpenCommand(final Player player) {
        UnderworldLevelsUI underworldLevelsUI = new UnderworldLevelsUI(player);
        underworldLevelsUI.getLevelsUI().open(player);
    }

    @SubCommand("setlevel")
    @Permission("cranked.admin")
    @WrongUsage("&c/uwlevel setlevel <player> <level>")
    public void onSetLevelCommand(Player sender, Player player, Integer level) {
        UnderworldPlayer underworldPlayer = this.underworldPlayerManager.getFromCache(player.getUniqueId());

        for (int i = underworldPlayer.getLevel(); i <= level; i++) {
            underworldPlayer.getNotClaimedRewards().add(i);
        }

        underworldPlayer.setLevel(level);
        underworldPlayer.setExp(0);

        UnderworldPlayerLevelUpEvent underworldPlayerLevelUpEvent = new UnderworldPlayerLevelUpEvent(underworldPlayer);
        Bukkit.getPluginManager().callEvent(underworldPlayerLevelUpEvent);
    }

    @SneakyThrows
    @SubCommand("setmaxlevel")
    @Permission("cranked.admin")
    @WrongUsage("&c/uwlevel setmaxlevel <level>")
    public void onSetMaxLevelCommand(final Player player, final Integer level) {
        this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS).set("underworld.max-level", level);
        this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS).save(ConfigManager.ConfigFile.SETTINGS.getFileName());
        player.sendMessage(CC.translate("&c&l(!) &cSet new max level to " + level));
    }
}

