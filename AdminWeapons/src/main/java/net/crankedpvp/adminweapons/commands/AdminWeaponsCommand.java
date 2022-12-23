package net.crankedpvp.adminweapons.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.inventory.AdminWeaponsInventory;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("adminweapons")
@Alias({"adminweapon", "caw"})
public class AdminWeaponsCommand extends CommandBase {

    private final AdminWeaponsPlugin plugin;
    public AdminWeaponsCommand(AdminWeaponsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        AdminWeaponsInventory adminItemsInventory = new AdminWeaponsInventory();
        adminItemsInventory.getUI().open(player);
    }

    @SubCommand("give")
    @Permission("cranked.admin")
    public void giveCommand(final CommandSender commandSender, @Completion("#adminweapons") final String adminWeaponString, @Optional @Completion("#players")Player player) {
        if(player == null) {
            if(!(commandSender instanceof Player)) return;
            player = (Player) commandSender;
        }

        AdminWeapon adminWeapon = this.plugin.getAdminWeaponRegister().getAdminWeaponFromID(adminWeaponString);
        PlayerUtils.giveOrDropProtectedItem(player, adminWeapon.buildItem(), 5);
        player.sendMessage(CC.translate("&aYou have received an " + adminWeapon.getDisplayName() + "&r &aadmin weapon"));

    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(final CommandSender commandSender) {
        this.plugin.getConfigManager().reloadFiles();
        this.plugin.getAdminWeaponsConfigManager().reloadFiles();
        commandSender.sendMessage(CC.translate("&aReloaded"));
    }
}
