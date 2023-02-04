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

public class PetsInventory {
    private final Gui petsInventory;

    public Gui getUI() {
        return this.petsInventory;
    }

    Collection<Pet> pets = CrankedPets.getInstance().getPetRegister().getPets();

    public PetsInventory(PetType type) {
        this.petsInventory = new Gui(1, type + " Pets");
        this.petsInventory.setDefaultClickAction(event -> event.setCancelled(true));
        for(Pet pet : pets) {
            if(!pet.getPetType().equals(type)) continue;
            this.petsInventory.addItem(new GuiItem(pet.getItem(), event -> {
                if(event.getWhoClicked().hasPermission("cranked.admin")) event.getWhoClicked().getInventory().addItem(pet.getItem());
            }));

            this.petsInventory.setItem(8, new GuiItem(this.createGoBackItem(), event -> {
                event.getWhoClicked().closeInventory();
                PetsMainInventory petsMainInventory = new PetsMainInventory();
                petsMainInventory.getUI().open(event.getWhoClicked());
            }));
        }
    }

    private ItemStack createGoBackItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.ARROW, "&bGo Back", "&7Go back to select",
                "&7a different tier.");
        return itemBuilder.colorize().build();
    }

    /*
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

     */

}
