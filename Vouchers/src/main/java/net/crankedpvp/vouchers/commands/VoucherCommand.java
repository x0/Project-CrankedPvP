package net.crankedpvp.vouchers.commands;

import lombok.AllArgsConstructor;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.vouchers.VouchersPlugin;
import net.crankedpvp.vouchers.inventory.AdminInventory;
import net.crankedpvp.vouchers.struct.VoucherRegister;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.io.File;


@Command("voucher")
@Alias({"vouchers", "cv", "crankedvoucher"})
public class VoucherCommand extends CommandBase {

    private final VouchersPlugin plugin;
    private final VoucherRegister voucherRegister;
    public VoucherCommand(VouchersPlugin plugin) {
        this.plugin = plugin;
        this.voucherRegister = plugin.getVoucherRegister();
    }

    @Default
    @Permission("vouchers.*")
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player)commandSender;
        AdminInventory adminInventory = new AdminInventory(player);
        adminInventory.getUI().open(player);
    }


    @SubCommand("list")
    @Permission("vouchers.*")
    public void listCommand(CommandSender commandSender) {
        Player player = (Player)commandSender;
        commandSender.sendMessage("");
        commandSender.sendMessage(CC.translate("&bVouchers"));
        this.voucherRegister.getVoucherObjects().forEach(voucher -> commandSender.sendMessage(CC.translate(" &b* &f" + voucher.getId())));
        player.playSound(player.getLocation(), Sound.FIREWORK_LAUNCH, 2.0F, 2.0F);
    }

    @SubCommand("reload")
    @Permission("vouchers.*")
    public void reloadCommand(CommandSender commandSender, @Optional String voucher) {
        Player sender = (Player) commandSender;
        sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        if (voucher == null) {
            this.voucherRegister.clearVouchersMap();
            this.voucherRegister.initializeVouchers();
            sender.sendMessage(CC.translate("&aYou have successfully reloaded all vouchers"));
            return;
        }

        this.voucherRegister.reloadVoucher(voucher);
        sender.sendMessage(CC.translate("&aYou have successfully reloaded the " + voucher + " voucher"));

    }

    @SubCommand("create")
    @Permission("vouchers.*")
    public void createCommand(CommandSender commandSender, String name) {
        Player sender = (Player)commandSender;
        if (this.voucherRegister.isVoucher(name)) {
            sender.sendMessage(CC.translate("&cThis is already a registered voucher"));
            sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        this.voucherRegister.createDefaultConfig(name);
        this.voucherRegister.initialize(name);
        sender.sendMessage(CC.translate("&aSuccessfully created the voucher of name: " + name));
        sender.playSound(sender.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    @SubCommand("delete")
    @Permission("vouchers.*")
    public void deleteCommand(CommandSender commandSender, String name) {
        Player player = (Player)commandSender;
        if (this.voucherRegister.isVoucher(name)) {
            this.voucherRegister.removeVoucher(name);
            this.voucherRegister.deleteConfig(name);
            player.sendMessage(CC.translate("&cYou have deleted the voucher of name: " + name));
            player.playSound(player.getLocation(), Sound.ANVIL_BREAK, 2.0F, 2.0F);
        } else {
            player.sendMessage(CC.translate("&cThat is not a valid voucher"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
        }
    }


    @SubCommand("give")
    @Permission("vouchers.*")
    public void giveCommand(CommandSender commandSender, @Completion("#players") final Player player, final String name, @Optional Integer amount) {
        if(amount == null) amount = 1;
        if (!player.isOnline()) {
            commandSender.sendMessage(CC.translate("&cThat player is not online"));
            if(commandSender instanceof Player)
                ((Player)commandSender).playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        if (!this.voucherRegister.isVoucher(name)) {
            commandSender.sendMessage(CC.translate("&cThe voucher by name " + name + " is not a valid voucher"));
            if(commandSender instanceof Player)
                ((Player)commandSender).playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        amount = (amount <= 0) ? 1 : amount;
        player.getInventory().addItem(this.voucherRegister.getVoucher(name).createVoucherItem(amount));
        commandSender.sendMessage(CC.translate("&cGiven voucher to " + player.getName()));
        player.sendMessage(CC.translate("&cReceived the " + name + " voucher"));
        player.playSound(player.getLocation(), Sound.ITEM_PICKUP, 2.0F, 2.0F);
    }

    @SubCommand("disable")
    @Permission("vouchers.*")
    public void disableCommand(CommandSender commandSender, String name) {
        if (!this.voucherRegister.isVoucher(name))
            return;
        File file = new File(this.plugin.getDataFolder() + "/Vouchers/" + name + ".yml");
        if (file.renameTo(new File(this.plugin.getDataFolder() + "/Vouchers/-" + name + ".yml"))) {
            this.voucherRegister.removeVoucher(name);
            commandSender.sendMessage(CC.translate("&cDisabled voucher: " + name));
            Player player = (Player)commandSender;
            player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        }
    }

    @SubCommand("enable")
    @Permission("vouchers.*")
    public void enableCommand(CommandSender commandSender, String name) {
        if (this.voucherRegister.isVoucher(name))
            return;
        File file = new File(this.plugin.getDataFolder() + "/Vouchers/-" + name + ".yml");
        if (file.renameTo(new File(this.plugin.getDataFolder() + "/Vouchers/" + name + ".yml"))) {
            this.voucherRegister.initialize(name);
            commandSender.sendMessage(CC.translate("&aEnabled voucher: " + name));
            Player player = (Player)commandSender;
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
        }
    }

    @SubCommand("help")
    @Permission("vouchers.*")
    public void helpMessage(CommandSender commandSender) {
        commandSender.sendMessage(CC.translate("&a-------[ &2Vouchers &a]-------"));
        commandSender.sendMessage(CC.translate("&a[] &8- &7Optional argument"));
        commandSender.sendMessage(CC.translate("&2<> &8- &7Required argument"));
        commandSender.sendMessage("");
        commandSender.sendMessage(CC.translate(" &2* &a/voucher create <name>"));
        commandSender.sendMessage(CC.translate(" &2* &a/voucher delete <name>"));
        commandSender.sendMessage(CC.translate(" &2* &a/voucher enable <name>"));
        commandSender.sendMessage(CC.translate(" &2* &a/voucher disable <name>"));
        commandSender.sendMessage(CC.translate(" &2* &a/voucher reload [voucher]"));
        commandSender.sendMessage(CC.translate(" &2* &a/voucher list"));
        commandSender.sendMessage(CC.translate(" &2* &a/voucher give <player> <voucher> [amount]"));
        commandSender.sendMessage(CC.translate("&a-------[ &2Vouchers &a]-------"));
        if(commandSender instanceof Player) {
            Player player = (Player) commandSender;
            player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0F, 2.0F);
        }
    }
}
