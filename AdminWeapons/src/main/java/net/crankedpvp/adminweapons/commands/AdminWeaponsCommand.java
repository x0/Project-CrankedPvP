package net.crankedpvp.adminweapons.commands;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.inventory.AdminWeaponsInventory;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.IArmorSet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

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

    @SubCommand("fixdata")
    @Permission("cranked.admin")
    public void fixDataCommand(final Player player) {
        AdminWeapon adminWeapon = AdminWeaponsAPI.getPlayersHeldAdminWeapon(player);
        if(!(adminWeapon instanceof IArmorSet)) {
            player.sendMessage(CC.translate("&cThis item cannot be fixed"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
            return;
        }
        NBTItem nbtItem = new NBTItem(player.getItemInHand());
        NBTCompound cosmicDataForArmorSet = nbtItem.getOrCreateCompound("cosmicData");
        cosmicDataForArmorSet.setString("weaponType", ((IArmorSet) adminWeapon).getArmorSet().getID());
        nbtItem.setString("weaponType", ((IArmorSet) adminWeapon).getArmorSet().getID());
        player.setItemInHand(nbtItem.getItem());
        player.sendMessage(CC.translate("&aYou have successfully fixed this weapon"));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0f, 2.0f);

    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(final CommandSender commandSender) {
        this.plugin.getConfigManager().reloadFiles();
        this.plugin.getAdminWeaponsConfigManager().reloadFiles();
        commandSender.sendMessage(CC.translate("&aReloaded"));
    }
}
