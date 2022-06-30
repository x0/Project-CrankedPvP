package net.crankedpvp.crankedenchants.inventories;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.items.BookBuilder;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.struct.items.MiscItems;
import net.crankedpvp.crankedenchants.struct.items.SecretDust;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


//TODO: needs a rework
public class TinkererUI {

    @Getter
    private final Gui tinkererUI;

    public TinkererUI(Player player) {
        /*FactionsKore kore = FactionsKore.get();
        XPWithdrawFeature xpWithdrawFeature = kore.getFeature(XPWithdrawFeature.class);*/

        this.tinkererUI = Gui.gui().
                title(Component.text(" You | Tinkerer"))
                .rows(6)
                .create();


        for (int i = 0; i < 5; i++) {
            ItemStack fillerGlass = new ItemBuilder(Material.STAINED_GLASS_PANE)
                    .setName("")
                    .build()
                    ;

            tinkererUI.setItem(i * 9 + 4, new GuiItem(fillerGlass, event -> event.setCancelled(true)));
        }

        ItemStack deposit = new ItemBuilder(Material.STAINED_GLASS_PANE)
                .setName("&e&lDeposit All")
                .setLore("&7Click to deposit all tinkerable items.")
                .setDurability((short) 4)
                .colorize()
                .build()
                ;

        tinkererUI.setItem(49, new GuiItem(deposit, event -> {
            event.setCancelled(true);
            for (int i = 0; i < player.getInventory().getSize(); i++) {
                ItemStack itemStack = player.getInventory().getItem(i);
                if (itemStack == null) continue;
                if (!ItemUtils.isEnchantable(itemStack) && !CrankedEnchantsAPI.isEnchantBook(itemStack)) continue;
                if (isTinkererFull(event.getInventory())) continue;

                if (ItemUtils.isEnchantable(itemStack)) {
                    NBTItem nbtItem = new NBTItem(itemStack);

                    if (!hasXPValue(nbtItem)) {
                        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);
                        nbtItem.setInteger("xp-value", this.generateXPValue(enchantedItemBuilder.getAmountOfEnchantments()));
                    }

                    player.getInventory().setItem(i, itemStack = nbtItem.getItem());
                }


                this.addItemToTinkererLeftSide(event.getInventory(), itemStack);

                if (CrankedEnchantsAPI.isEnchantBook(itemStack)) {
                    BookBuilder bookBuilder = new BookBuilder(itemStack);
                    ItemStack dust = new SecretDust(bookBuilder.getBookEnchantment().getTier(), bookBuilder.getDustValue()).build();
                    addItemToTinkererRightSide(event.getInventory(), dust);
                } else {
                    NBTItem nbtItem = new NBTItem(itemStack);
                    ItemStack bottle = MiscItems.getTinkererDisplayXpBottle(nbtItem.getInteger("xp-value"));
                    addItemToTinkererRightSide(event.getInventory(), bottle);
                }

                player.getInventory().setItem(i, null);
            }
        }));


        ItemStack acceptTrade = new ItemBuilder(Material.STAINED_GLASS_PANE)
                .setName("&eCLICK TO ACCEPT TRADE")
                .setDurability((short) 14)
                .colorize()
                .build()
                ;

        tinkererUI.setItem(0, new GuiItem(acceptTrade, event -> {
            InventoryUtils.giveItemToPlayer(player, getItemToTinkererRightSide(event.getInventory()));
            for (Integer xpBottleValue : getXPBottleValues(event.getInventory())) {
                //xpWithdrawFeature.givePlayerXpBottle(player, xpBottleValue, "Cosmic Tinkerer");
            }
            event.setCancelled(true);
            removeItemsFromLeftSide(event.getInventory());
            player.closeInventory();
        }));

        tinkererUI.setItem(8, new GuiItem(acceptTrade, event -> event.setCancelled(true)));
    }

    public List<ItemStack> getItemToTinkererRightSide(Inventory tinkerer) {
        List<ItemStack> itemsList = new ArrayList<>();
        for (int i = 5; i < 54; i += 9) {
            for (int j = 0; j < 4; j++) {
                if (tinkerer.getItem(i + j) == null) continue;
                if (tinkerer.getItem(i + j).getType() == Material.STAINED_GLASS_PANE) continue;
                if (tinkerer.getItem(i + j).getType() == Material.EXP_BOTTLE) continue;
                itemsList.add(tinkerer.getItem(i + j));
            }
        }
        return itemsList;
    }

    public void removeItemsFromLeftSide(Inventory tinkerer) {
        for (int i = 0; i < 54; i += 9) {
            for (int j = 0; j < 4; j++) {
                tinkerer.setItem(i + j, null);
            }
        }
    }

    public List<Integer> getXPBottleValues(Inventory tinkerer) {
        List<Integer> xpValues = new ArrayList<>();
        for (int i = 5; i < 54; i += 9) {
            for (int j = 0; j < 4; j++) {
                if (tinkerer.getItem(i + j) == null) continue;
                if (tinkerer.getItem(i + j).getType() != Material.EXP_BOTTLE) continue;
                xpValues.add(new NBTItem(tinkerer.getItem(i + j)).getInteger("xp-value"));
            }
        }
        return xpValues;
    }

    private void addItemToTinkererLeftSide(Inventory tinkerer, ItemStack itemStack) {
        for (int i = 0; i < 54; i += 9) {
            for (int j = 0; j < 4; j++) {
                if (tinkerer.getItem(i + j) != null) continue;
                tinkerer.setItem(i + j, itemStack);
                return;
            }
        }
    }

    private void addItemToTinkererRightSide(Inventory tinkerer, ItemStack itemStack) {
        for (int i = 5; i < 54; i += 9) {
            for (int j = 0; j < 4; j++) {
                if (tinkerer.getItem(i + j) != null) continue;
                tinkerer.setItem(i + j, itemStack);
                return;
            }
        }
    }

    private boolean hasXPValue(NBTItem itemStack) {
        return itemStack.hasKey("xp-value");
    }

    private int generateXPValue(int numberOfCustomEnchants) {
        Random random = new Random();

        int bound = numberOfCustomEnchants == 0 ? 180 : numberOfCustomEnchants * 100;
        int min = numberOfCustomEnchants == 0 ? 20 : 300;

        return random.nextInt(bound) + min;
    }

    private boolean isTinkererFull(Inventory tinkerer) {
        for (int i = 0; i < 54; i += 9) {
            for (int j = 0; j < 5; j++) {
                if (tinkerer.getItem(i + j) != null) continue;
                return false;
            }
        }
        return true;
    }
}
