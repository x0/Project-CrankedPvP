package net.crankedpvp.crankedpets.managers;

import lombok.Getter;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;

public class PassivePetManager {


    public List<Pet> getPassivePets(Player player) {
        List<Pet> pets = new ArrayList<>();
        for (ItemStack item : player.getInventory().getContents().clone()) {
            if (CrankedPetsAPI.isPet(item)) {
                Pet pet = CrankedPetsAPI.getPetFromItem(item);
                if (!pet.isActivePet()) {
                    pets.add(pet);
                }
            }
        }
        return pets;
    }



}
