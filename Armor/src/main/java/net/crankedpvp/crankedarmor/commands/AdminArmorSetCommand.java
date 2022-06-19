package net.crankedpvp.crankedarmor.commands;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.language.Language;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("na")
public class AdminArmorSetCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void mainCommand(CommandSender sender)  {
        Language.NA_COMMAND_HELP.send(sender);
    }

    @SubCommand("set")
    @WrongUsage("&cUsage: /na set <armorset> [player]")
    @Permission("cranked.admin")
    public void setCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#players") @Optional Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.givePlayerArmorSet(player);
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerArmorSet((Player) sender);
        }
    }

    @SubCommand("debug")
    @WrongUsage("&cUsage: /na debug")
    @Permission("cranked.admin")
    public void debugCommand(Player sender) {
        ArmorSetCache armorSetCache = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer(sender).getCache("armor_set");
        armorSetCache.getArmorSets().forEach((armorset, amount) -> {
            System.out.println(armorset.getID() + " -> " + amount);
        });
        try {
            System.out.println(CrankedArmorAPI.getCurrentArmorSet(sender).getID());
        } catch(Exception e) {
            System.out.println("No Armor Set");
        }
    }
}
