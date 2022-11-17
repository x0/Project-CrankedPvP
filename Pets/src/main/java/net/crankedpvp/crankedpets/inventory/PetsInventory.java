package net.crankedpvp.crankedpets.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collection;

public class PetsInventory {
    private final Gui petsInventory;

    public Gui getUI() {
        return this.petsInventory;
    }

    Collection<Pet> pets = CrankedPets.getInstance().getPetRegister().getPets();

    public PetsInventory(Player player) {
        this.petsInventory = new Gui(6, "Cranked Pets");
        this.petsInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.petsInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.petsInventory.updateItem(6, 5, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.petsInventory.updateItem(1, 5, new GuiItem(createInformationItem()));

        for(Pet pet : pets) {
            this.petsInventory.addItem(new GuiItem(pet.getItem(), event -> {
                if(player.hasPermission("cranked.admin")) player.getInventory().addItem(pet.getItem());
            }));
        }
    }

    private ItemStack createExitItem() {
        ItemStack item = new ItemStack(Material.BED);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cExit Pets menu"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createInformationItem() {
        return new ItemBuilder(Material.BOOK, "&a&lCranked Pets",
                "&7Pets are items which can be USED by",
                "&7a player to give them buffs.",
                "",
                "&7Pets can be obtained through",
                "&7lootboxes, the underworld, envoys",
                "&7and much more.",
                "",
                "&7Passive pets can be kept inside",
                "&7your inventory and their effects",
                "&7will keep procing")
                .colorize().build();
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
