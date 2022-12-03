package net.crankedpvp.adminarmor.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.adminarmor.AdminArmorPlugin;
import net.crankedpvp.adminarmor.inventory.AdminArmorInventory;
import net.crankedpvp.adminarmor.struct.AdminArmor;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("adminarmor")
@Alias({"aarmor", "cam"})
public class AdminArmorCommand extends CommandBase {

    private final AdminArmorPlugin plugin;
    public AdminArmorCommand(AdminArmorPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        AdminArmorInventory adminItemsInventory = new AdminArmorInventory(player);
        adminItemsInventory.getUI().open(player);
    }

    @SubCommand("give")
    @Permission("cranked.admin")
    public void giveCommand(final CommandSender commandSender, @Completion("#adminarmor") final String adminArmorString, @Optional @Completion("#players")Player player) {
        if(player == null) {
            if(!(commandSender instanceof Player)) return;
            player = (Player) commandSender;
        }

        AdminArmor adminArmor = this.plugin.getAdminArmorRegister().getAdminArmorFromID(adminArmorString);
        PlayerUtils.giveOrDropProtectedItem(player, adminArmor.buildItem(), 5);
        player.sendMessage(CC.translate("&aYou have received the " + adminArmor.getDisplayName() + "&r &aadmin armor"));

    }
}
