package net.crankedpvp.crankedenchants.commands;

import com.massivecraft.factions.util.CC;
import de.tr7zw.nbtapi.NBTItem;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.gkits.Gkit;
import net.crankedpvp.crankedenchants.gkits.users.User;
import net.crankedpvp.crankedenchants.gkits.users.UserManager;
import net.crankedpvp.crankedenchants.inventories.GkitsUI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;

@Command("gkit")
public class GkitCommand extends CommandBase {

    private final UserManager userManager;

    public GkitCommand(CrankedEnchants plugin) {
        this.userManager = plugin.getUserManager();
    }

    @Default
    public void mainCommand(Player sender, @Optional @Completion("#gkits") Gkit gkit)  {
        if (gkit == null) {
            GkitsUI gkitsUI = new GkitsUI(sender);
            gkitsUI.getGkitsUI().open(sender);
            return;
        }

        if (!sender.hasPermission(gkit.getPermission())) {
            Language.KIT_NO_ACCESS.send(sender);
            return;
        }

        User user = this.userManager.getUserOrCreate(sender.getUniqueId());

        if (user.hasCooldownOnKit(gkit)) {
            Language.KIT_COOLDOWN.send(sender, string -> string.replace(
                    "{time}", TimeUtils.formatSeconds(user.getSecondsTillKitAvailable(gkit))));
            return;
        }

        gkit.supplyKit(sender);
        user.newCooldownOnKit(gkit);
        Language.KIT_RECEIVED.send(sender, str -> str.replace("{gkit}", gkit.getName()));
    }

    @SubCommand("gem")
    @Permission("cranked.admin")
    public void gemCommand(final Player player, @Completion("#gkits") final Gkit gkit) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND, "&f&lGKIT &f\"" + gkit.getName() + "\" Kit",
                "&7Right-Click this gem to unlock the",
                "&f" + gkit.getName() + " &7/gkit on the server")
                .setGlowing();
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "gkitGem");
        nbtItem.setString("gkitType", gkit.getID());
        player.getInventory().addItem(nbtItem.getItem());
        player.sendMessage(CC.translate("&a&l(!) &aReceived 1x " + gkit.getName() + " /gkit gem"));
    }

}
