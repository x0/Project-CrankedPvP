package net.crankedpvp.crankedenchants.inventories;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.gkits.Gkit;
import net.crankedpvp.crankedenchants.gkits.users.User;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class GkitsUI {

    @Getter
    private final PaginatedGui gkitsUI;

    public GkitsUI() {
        this.gkitsUI = Gui.paginated().
                title(Component.text("Gkits Menu"))
                .rows(4)
                .disableAllInteractions()
                .create();

        ItemStack prevPage = (new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.")).colorize().build();
        ItemStack nextPage = (new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.")).colorize().build();
        this.gkitsUI.setItem(4, 3, new GuiItem(prevPage, event -> gkitsUI.previous()));
        this.gkitsUI.setItem(4, 7, new GuiItem(nextPage, event -> gkitsUI.next()));

        this.gkitsUI.getFiller().fillBottom(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE).setName("").setDurability((short) 7).build()));

        for (Gkit gkit : CrankedEnchants.getInstance().getGkitManager().getGkits()) {
            if (!gkit.isShowInUI()) continue;
            this.gkitsUI.addItem(new GuiItem(gkit.getGuiItem(), event -> {
                Player player = (Player) event.getWhoClicked();

                if (event.isRightClick()) {
                    GkitPreviewUI gkitPreviewUI = new GkitPreviewUI(gkit);
                    gkitPreviewUI.getGKitPreviewUI().open(player);
                    return;
                }

                if (!player.hasPermission(gkit.getPermission())) {
                    Language.KIT_NO_ACCESS.send(player);
                    return;
                }

                User user = CrankedEnchants.getInstance().getUserManager().getUserOrCreate(player.getUniqueId());

                if (user.hasCooldownOnKit(gkit)) {
                    Language.KIT_COOLDOWN.send(player, string -> string.replace(
                            "{time}", TimeUtils.formatSeconds(user.getSecondsTillKitAvailable(gkit))));
                    return;
                }

                gkit.supplyKit(player);
                user.newCooldownOnKit(gkit);
                Language.KIT_RECEIVED.send(player, str -> str.replace("{gkit}", gkit.getName()));
            }));
        }
    }
}
