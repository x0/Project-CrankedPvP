package net.crankedpvp.lootboxes.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.struct.Lootbox;
import net.crankedpvp.lootboxes.struct.RewardType;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;

public class AdminLootboxInventory {

    private final PaginatedGui lootboxMenu;

    public PaginatedGui getUI() {
        return this.lootboxMenu;
    }


    public AdminLootboxInventory(Player player, CrankedLootboxes plugin, boolean bundles) {

        Map<String, Lootbox> lootboxObjectMap = plugin.getLootboxRegister().getSortedLootboxes();

        this.lootboxMenu = new PaginatedGui(6, 28, "Cranked Lootboxes");
        this.lootboxMenu.setDefaultClickAction(event -> event.setCancelled(true));
        this.lootboxMenu.getFiller().fillBorder(new GuiItem(GuiUtil.createFillerItem()));
        ItemStack info = new ItemBuilder(Material.BOOK_AND_QUILL, CC.translate("&cCranked&fPvP &cLootboxes")).build();
        this.lootboxMenu.setItem(1, 5, new GuiItem(info));

        this.lootboxMenu.setItem(6, 1, new GuiItem(GuiUtil.createPreviousItem(), event -> {
            this.lootboxMenu.previous();
            event.setCancelled(true);
        }));
        this.lootboxMenu.setItem(6, 9, new GuiItem(GuiUtil.createNextItem(), event -> {
            this.lootboxMenu.next();
            event.setCancelled(true);
        }));

        setupSwitchItem(player, plugin, bundles);

        lootboxObjectMap.entrySet().stream()
                .filter(Objects::nonNull)
                .filter(this.filterLootboxType(bundles))
                .forEach(lootbox -> {
                    ItemStack itemStack = lootbox.getValue().createLootbox(1);
                    this.lootboxMenu.addItem(new GuiItem(itemStack, event -> {
                        if(player.hasPermission("cranked.admin")) {
                            player.getInventory().addItem(itemStack);
                            player.sendMessage(CC.translate(Language.PREFIX.getMessage() + "&aYou have been given a " + lootbox.getKey() + " lootbox"));
                            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
                        }
                    }));
                });
    }

    private Predicate<? super Map.Entry<String, Lootbox>> filterLootboxType(boolean bundles) {
        if(bundles) return lootbox -> lootbox.getValue().getRewardType() == RewardType.BUNDLE;
        return lootbox -> lootbox.getValue().getRewardType() != RewardType.BUNDLE;
    }


    private void setupSwitchItem(Player player, CrankedLootboxes plugin, boolean bundle) {
        ItemBuilder itemBuilder = bundle ? new ItemBuilder(Material.STICK, "&f&lSwitch to &b&lLootboxes") : new ItemBuilder(Material.BLAZE_ROD, "&f&lSwitch to &c&lBundles");
        this.lootboxMenu.setItem(1, 9, new GuiItem(itemBuilder.colorize().build(), event -> {
            player.closeInventory();
            AdminLootboxInventory adminLootboxInventory = new AdminLootboxInventory(player, plugin, !bundle);
            adminLootboxInventory.getUI().open(player);
        }));
    }
}
