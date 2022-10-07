package net.crankedpvp.lootfilter.commands;


import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.lootfilter.guis.LootFilterMainGUI;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;


@Command("lootfilter")
@Alias({"lootft","lootfilters", "ftloot"})
public class LootFilterCommand extends CommandBase {
    @Default
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;
        LootFilterMainGUI lootFilterMainGUI = new LootFilterMainGUI(player.getUniqueId());
        lootFilterMainGUI.getLootFilterMainGUI().open(player.getPlayer());
    }

    @Permission("loottable.admin")
    @SubCommand("update")
    public void updateCommand(Player player) {
        //LootTable.SPACE.setLoot(AstroSpaceGrindingAPI.getListItems(MonsterType.SPACE_ALIEN));
        player.sendMessage(CC.translate("&a&l(!)&a Force updated all loottable filters!"));

    }

    @SubCommand("togglemessage")
    public void toggleMessage(Player player) {
        CrankedUser astroPlayer = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId());
        if (astroPlayer.isLootTableMessageEnabled()) {
            astroPlayer.setLootTableMessageEnabled(false);
            player.sendMessage(CC.translate("&a&lCore &8➥ &7You &c&lDISABLED&7 Lootfilter Messages"));
        } else {
            astroPlayer.setLootTableMessageEnabled(true);
            player.sendMessage(CC.translate("&a&lCore &8➥ &7You &a&lENABLED&7 Lootfilter Messages"));
        }

    }
}
