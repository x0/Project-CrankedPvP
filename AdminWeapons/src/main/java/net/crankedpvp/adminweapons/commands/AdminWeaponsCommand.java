package net.crankedpvp.adminweapons.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.inventory.AdminWeaponsInventory;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.minecraft.server.v1_8_R3.*;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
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

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(final CommandSender commandSender) {
        this.plugin.getConfigManager().reloadFiles();
        this.plugin.getAdminWeaponsConfigManager().reloadFiles();
        commandSender.sendMessage(CC.translate("&aReloaded"));
    }

    @SubCommand("test")
    @Permission("cranked.admin")
    public void testCommand(final Player commandSender) {
        net.minecraft.server.v1_8_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(new ItemStack(Material.DIAMOND_HOE));
        NBTTagCompound compound = nmsStack.getTag();
        if (compound == null) {
            compound = new NBTTagCompound();
            nmsStack.setTag(compound);
            compound = nmsStack.getTag();
        }
        NBTTagList modifiers = new NBTTagList();
        NBTTagCompound healthboost = new NBTTagCompound();
        healthboost.set("AttributeName", new NBTTagString("generic.attackDamage"));
        healthboost.set("Name", new NBTTagString("generic.attackDamage"));
        healthboost.set("Amount", new NBTTagInt(7));
        healthboost.set("Operation", new NBTTagInt(0));
        healthboost.set("UUIDLeast", new NBTTagInt(894654));
        healthboost.set("UUIDMost", new NBTTagInt(2872));
        modifiers.add(healthboost);
        compound.set("AttributeModifiers", modifiers);
        nmsStack.setTag(compound);
        ItemStack stack = CraftItemStack.asBukkitCopy(nmsStack);
        commandSender.getInventory().addItem(stack);
    }
}
