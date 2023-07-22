package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.struct.kits.Kit;
import net.crankedpvp.crankedcore.struct.kits.KitManager;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Command("ckit")
public class AdminKitCommand extends CommandBase {

    private final KitManager kitManager;
    public AdminKitCommand(CrankedCore plugin) {
        this.kitManager = plugin.getKitManager();
    }

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(CommandSender commandSender) {
        Language.ADMINKIT_HELP.send(commandSender);
    }

    @SubCommand("give")
    @WrongUsage("&7/ckit &4give &c<kit> <player>")
    @Permission("cranked.admin")
    public void kitGive(CommandSender sender, String kitName, Player target) {
        kitName = kitName.toLowerCase();
        Kit kit = this.kitManager.getFromCache(kitName);
        if (kit == null) {
            Language.KIT_INVALID_NAME.send(sender);
            return;
        }

        String finalKitStringed = kitName;
        Language.KIT_RECEIVED.send(sender, string -> string.replace("%kit%", finalKitStringed));
        kit.supplyKit(target);
    }

    @SubCommand("delete")
    @WrongUsage("&7/ckit &4delete &c<name>")
    @Permission("cranked.admin")
    public void kitDelete(CommandSender sender, String kitName) {
        kitName = kitName.toLowerCase();
        Kit kit = this.kitManager.getFromCache(kitName);
        if (kit == null) {
            Language.KIT_INVALID_NAME.send(sender);
            return;
        }

        this.kitManager.removeFromCache(kitName);
        sender.sendMessage(CC.Green + "Deleted the kit!!");
        this.kitManager.saveAll();
        this.kitManager.purge();

    }

    @SubCommand("resetcooldown")
    @Permission("cranked.admin")
    public void resetCooldownCommand(final CommandSender commandSender, String kitName) {

    }

    @SubCommand("create")
    @WrongUsage("&7/ckit &4create &c<name> <cooldown-in-seconds> <weight> [gkit]")
    @Permission("cranked.admin")
    public void kitCreate(final CommandSender sender, String kitName, final Integer cooldownInSeconds, final Integer weight, @Optional Boolean gkit) {
        if(gkit == null) gkit = false;
        kitName = kitName.toLowerCase();
        final long cooldownInMs = TimeUnit.SECONDS.toMillis(cooldownInSeconds);

        if (this.kitManager.containsKey(kitName)) {
            //already exist
            Language.ADMINKIT_ALREADY_EXISTS.send(sender);
            return;
        }

        final ItemStack[] itemStacks = Arrays.stream(((Player) sender).getInventory().getContents())
                .filter(Objects::nonNull)
                .map(ItemStack::clone)
                .toArray(ItemStack[]::new);

        this.kitManager.addToCache(new Kit(itemStacks, cooldownInMs, gkit, weight, kitName));
        this.kitManager.saveAll();

        this.kitManager.purge();

        Language.ADMINKIT_CREATED.send(sender);
    }
}
