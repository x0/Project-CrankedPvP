package net.crankedpvp.crankedpets.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collection;

public class PetsMainInventory {
    private final Gui petsMainInventory;

    public Gui getUI() {
        return this.petsMainInventory;
    }

    Collection<Pet> pets = CrankedPets.getInstance().getPetRegister().getPets();

    public PetsMainInventory() {
        this.petsMainInventory = new Gui(1, "Cranked Pets");
        this.petsMainInventory.setDefaultClickAction(event -> event.setCancelled(true));

        /*
        this.petsMainInventory.setItem(1, new GuiItem(this.buildItemForType(PetType.COMMON), event -> {
            event.getWhoClicked().closeInventory();
            PetsInventory petsInventory = new PetsInventory(PetType.COMMON);
            petsInventory.getUI().open(event.getWhoClicked());
        }));

         */

        this.petsMainInventory.setItem(2, new GuiItem(this.buildItemForType(PetType.RARE), event -> {
            event.getWhoClicked().closeInventory();
            PetsInventory petsInventory = new PetsInventory(PetType.RARE);
            petsInventory.getUI().open(event.getWhoClicked());
        }));
        this.petsMainInventory.setItem(4, new GuiItem(this.buildItemForType(PetType.MYTHIC), event -> {
            event.getWhoClicked().closeInventory();
            PetsInventory petsInventory = new PetsInventory(PetType.MYTHIC);
            petsInventory.getUI().open(event.getWhoClicked());
        }));
        /*
        this.petsMainInventory.setItem(6, new GuiItem(this.buildItemForType(PetType.SEASON), event -> {
            event.getWhoClicked().closeInventory();
            PetsInventory petsInventory = new PetsInventory(PetType.SEASON);
            petsInventory.getUI().open(event.getWhoClicked());
        }));

         */
        this.petsMainInventory.setItem(6, new GuiItem(this.buildItemForType(PetType.CURSED), event -> {
            event.getWhoClicked().closeInventory();
            PetsInventory petsInventory = new PetsInventory(PetType.CURSED);
            petsInventory.getUI().open(event.getWhoClicked());
        }));
    }

    private ItemStack buildItemForType(PetType petType) {
        return new ItemBuilder(Material.STAINED_GLASS_PANE, 1, petType.getData())
                .setName(petType.getName() + " &7Pets")
                .setLore(
                        "",
                        "&fClick me to view all of the",
                        petType.getName() + " &fpets",
                        ""
                ).colorize().build();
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
