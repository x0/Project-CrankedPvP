package net.crankedpvp.crankedpets.managers;

import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class PassivePetManager {


    public List<Pet> getPassivePets(Player player) {
        List<Pet> pets = new ArrayList<>();
        for (ItemStack item : player.getInventory().getContents().clone()) {
            if (CrankedPetsAPI.isPet(item)) {
                Pet pet = CrankedPetsAPI.getPetFromItem(item);
                if (pet instanceof PassivePet) {
                    pets.add(pet);
                }
            }
        }
        return pets;
    }



}
