package net.crankedpvp.chattitles.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.chattitles.ChatTitlesAPI;
import net.crankedpvp.chattitles.ChatTitlesPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.milkbowl.vault.chat.Chat;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;


public class TitleInventory {

    private final ChatTitlesPlugin plugin = ChatTitlesPlugin.getInstance();

    private boolean onCooldown = false;

    private final PaginatedGui titleInventory;

    public PaginatedGui getUI() {
        return this.titleInventory;
    }

    public TitleInventory(Player player) {
        this.titleInventory = new PaginatedGui(6, 36, "Cranked Titles");
        this.titleInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.titleInventory.getFiller().fillBottom(new GuiItem(createFillerItem()));
        this.titleInventory.getFiller().fillTop(new GuiItem(createFillerItem()));
        ItemStack prevPage = new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.").colorize().build();
        ItemStack nextPage = new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.").colorize().build();
        ItemStack info = new ItemBuilder(Material.BOOK_AND_QUILL, "&bCranked Titles Info").colorize().build();
        this.titleInventory.setItem(1, 5, new GuiItem(info));
        this.titleInventory.setItem(6, 1, new GuiItem(prevPage, event -> {
            this.titleInventory.previous();
            event.setCancelled(true);
        }));
        this.titleInventory.setItem(6, 9, new GuiItem(nextPage, event -> {
            this.titleInventory.next();
            event.setCancelled(true);
        }));

        addRegisteredTitles(player);
        addRemoveTitleItem(player);
    }

    private void addRegisteredTitles(Player player) {
        ChatTitlesPlugin.getInstance().getTitleRegister().getTitles().forEach((id, title) -> {
            ItemBuilder itemBuilder = new ItemBuilder(Material.PAPER, "&b&lTITLE &f\"" + title.getFancyName() + "&f\"");
            itemBuilder.setLore("&7Click this item to equip this title", "&7on cranked");
            if(ChatTitlesAPI.playerHasTitleUnlocked(player, title)) itemBuilder.setGlowing();

            this.titleInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
                if(ChatTitlesAPI.playerHasTitleUnlocked(player, title) && !onCooldown) {

                    this.onCooldown = true;
                    plugin.getServer().getScheduler().runTaskLaterAsynchronously(plugin, () -> this.onCooldown = false, 15L);

                    if(player.hasPermission("titles.*") && event.getClick() == ClickType.RIGHT) {
                        player.getInventory().addItem(ChatTitlesAPI.buildVoucher(id));
                        player.sendMessage(CC.translate("&aSuccessfully received voucher for title: " + title.getFancyName()));
                        return;
                    }
                    ChatTitlesAPI.setPlayerTitleEquipped(player, title);
                    addRemoveTitleItem(player);
                    player.sendMessage(CC.translate("&aEquipped title: " + title.getFancyName()));
                }
            }));
        });
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate(""));
        item.setItemMeta(meta);
        return item;
    }

    private void addRemoveTitleItem(Player player) {
        ItemStack itemStack = new ItemBuilder(Material.BARRIER, "&cRemove current title",
                "&7Click this item to remove your",
                "&7currently equipped title.", "").addLoreLine("&fEquipped: " + ChatTitlesAPI.getEquippedTitle(player)).colorize().build();

        this.titleInventory.updateItem(6, 5, new GuiItem(itemStack, event -> {
            if(ChatTitlesAPI.playerHasTitleEquipped(player) && !onCooldown) {
                ChatTitlesAPI.setPlayerTitleEquipped(player, null);
                addRemoveTitleItem(player);
                this.onCooldown = true;
                plugin.getServer().getScheduler().runTaskLater(plugin, () -> this.onCooldown = false, 15L);
            }
        }));
    }
}
