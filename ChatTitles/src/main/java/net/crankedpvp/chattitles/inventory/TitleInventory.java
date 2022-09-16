package net.crankedpvp.chattitles.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.chattitles.ChatTitlesAPI;
import net.crankedpvp.chattitles.ChatTitlesPlugin;
import net.crankedpvp.chattitles.data.Title;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


public class TitleInventory {

    private final ChatTitlesPlugin plugin = ChatTitlesPlugin.getInstance();

    private boolean onCooldown = false;

    private final PaginatedGui titleInventory;

    public PaginatedGui getUI() {
        return this.titleInventory;
    }

    public TitleInventory(Player player) {
        this(player, false, "NOSEARCH");
    }

    public TitleInventory(Player player, boolean hidden) {
        this(player, hidden, "NOSEARCH");
    }

    public TitleInventory(Player player, boolean hidden, String searched) {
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

        addRegisteredTitles(player, hidden, searched);
        addRemoveTitleItem(player);
        addChangeTitlesTypeButton(player, hidden);
    }

    private void addChangeTitlesTypeButton(Player player, boolean hidden) {
        ItemBuilder itemBuilder = hidden ? new ItemBuilder(Material.SUGAR) : new ItemBuilder(Material.REDSTONE);
        String name = hidden ? "&b&lConvert to main titles" : "&c&lConvert to hidden titles";
        List<String> lore = hidden ? Arrays.asList("&7Click this button to convert the GUI",
                "&7to show the main titles that are",
                "&7available to everyone on the server") : Arrays.asList("&7Click this button to convert this GUI",
                "&7to show the hidden titles that",
                "&7you currently have access to");
        itemBuilder.setName(name).setLore(lore);

        this.titleInventory.updateItem(1, 9, new GuiItem(itemBuilder.colorize().build(), event -> {
            player.closeInventory();
            TitleInventory titleInventory = new TitleInventory(player, !hidden);
            titleInventory.getUI().open(player);
        }));
    }

    private void addRegisteredTitles(Player player, boolean hidden, String lookingFor) {
        List<String> titleIds = hidden ? plugin.getTitleRegister().getTitles().keySet().stream().filter(key -> key.contains("hidden")).collect(Collectors.toList()) : plugin.getTitleRegister().getTitles().keySet().stream().filter(key -> !key.contains("hidden")).collect(Collectors.toList());
        List<String> searchedFor = titleIds.stream().filter(string -> string.contains(lookingFor)).collect(Collectors.toList());
        titleIds.removeIf(string -> string.contains(lookingFor));

        if(titleIds.size() <= 0) {
            ItemBuilder itemBuilder = new ItemBuilder(Material.BARRIER, "&cNo titles", "&7There are no titles to display", "&7in this sub category");
            this.titleInventory.setItem(3, 5, new GuiItem(itemBuilder.colorize().build()));
            return;
        }

        searchedFor.addAll(titleIds);
        searchedFor.forEach(id -> {

            if(!plugin.getTitleRegister().isTitle(id)) {
                System.out.println("[ChatTitles] " + id + " is not a valid title");
                return;
            }

            Title title = plugin.getTitleRegister().getTitle(id);
            if(!ChatTitlesAPI.playerHasTitleUnlocked(player, id) && hidden) return;

            short data = ChatTitlesAPI.playerHasTitleUnlocked(player, id) ? (short)5 : (short)14;
            ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, data, "&b&lTITLE \"&f" + title.getFancyName() + "&b&l\"");
            itemBuilder.setLore("&7Click this item to equip this", "&7title on cranked. You can", "&7equip another title whenever", "&7you want to.");

            if(player.hasPermission("titles.*")) {
                itemBuilder.addLoreLine("");
                itemBuilder.addLoreLine("&7Right click to receive title voucher");
                itemBuilder.addLoreLine("&7Shift-Right click to delete title");
                itemBuilder.addLoreLine("");
                itemBuilder.addLoreLine("&7Tag ID: " + id);
            }
            if(ChatTitlesAPI.playerHasTitleUnlocked(player, id)) itemBuilder.setGlowing();

            this.titleInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {

                if(player.hasPermission("titles.*") && event.getClick() == ClickType.RIGHT) {

                    player.getInventory().addItem(ChatTitlesAPI.buildVoucher(id));
                    player.sendMessage(CC.translate("&aSuccessfully received voucher for title: " + title.getFancyName()));
                    return;

                }

                if(player.hasPermission("titles.*") && event.getClick() == ClickType.SHIFT_RIGHT) {
                    plugin.getTitleRegister().getTitles().remove(id);
                    player.sendMessage(CC.translate("&aSuccessfully deleted title named: " + id));
                    player.closeInventory();
                    TitleInventory titleInventory = new TitleInventory(player, !hidden);
                    titleInventory.getUI().open(player);
                    return;
                }

                if(ChatTitlesAPI.playerHasTitleUnlocked(player, id) && !onCooldown) {

                    this.onCooldown = true;
                    plugin.getServer().getScheduler().runTaskLaterAsynchronously(plugin, () -> this.onCooldown = false, 15L);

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
