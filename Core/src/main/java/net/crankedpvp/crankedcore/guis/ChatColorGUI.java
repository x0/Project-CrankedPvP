package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedcore.commands.ChatColorCommand;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.data.CrankedUserManager;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.ChatColor;
import org.bukkit.Material;

@Getter
public class ChatColorGUI {
    private final Gui chatColorGUI;
    private final CrankedUser crankedUser;

    public ChatColorGUI(CrankedUser crankedUser) {
        this.crankedUser = crankedUser;
        this.chatColorGUI = new Gui(1, "Select a chat color");
        addPaneToGUI(0, (short)14, ChatColor.RED);
        addPaneToGUI(1, (short)5, ChatColor.GREEN);
        addPaneToGUI(2, (short)3, ChatColor.AQUA);
        addPaneToGUI(3, (short)10, ChatColor.DARK_PURPLE);
        addPaneToGUI(4, (short)6, ChatColor.LIGHT_PURPLE);
        addPaneToGUI(5, (short)4, ChatColor.YELLOW);
        addPaneToGUI(6, (short)1, ChatColor.GOLD);
        addPaneToGUI(7, (short)0, ChatColor.WHITE);
        addPaneToGUI(8, (short)15, ChatColor.BLACK);

        this.chatColorGUI.setDefaultClickAction(event -> event.setCancelled(true));

    }

    public void addPaneToGUI(int slot, short colorCode, ChatColor chatColor) {
        this.chatColorGUI.setItem(slot, new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE,1, colorCode,
                CC.translate(chatColor + CC.Bold + StringUtils.toNiceString(chatColor.name())), CC.translate("&7Click this to select this chat color.")).build(), event -> crankedUser.setChatColor(chatColor)));
    }
}
