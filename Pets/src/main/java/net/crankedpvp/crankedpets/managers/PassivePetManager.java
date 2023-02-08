package net.crankedpvp.crankedpets.managers;

import lombok.Getter;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;

public class PassivePetManager {
    @Getter
    public Map<UUID, List<Pet>> passivePetsMap = new HashMap<>();

    public List<Pet> getPassivePets(Player player) {
        if (!passivePetsMap.containsKey(player.getUniqueId())) {
            List<Pet> passivePets = new ArrayList<>();
            passivePetsMap.put(player.getUniqueId(), passivePets);
        }
        return passivePetsMap.get(player.getUniqueId());
    }

    public void scanPlayerInventory(Player player) {
        if (player.getInventory().getContents().length == 0) return;
        List<Pet> pets = getPassivePets(player);
        pets.clear();
        for (ItemStack item : player.getInventory().getContents().clone()) {
            if (CrankedPetsAPI.isPet(item)) {
                Pet pet = CrankedPetsAPI.getPetFromItem(item);
                if (pet instanceof PassivePet) {
                    if (pets.contains(pet)) continue;
                    pets.add(pet);
                }
            }
        }
        passivePetsMap.put(player.getUniqueId(), pets);
    }


    public List<Pet> getCurrentPassivePets(Player player) {
        if (player.getInventory().getContents().length == 0) return Collections.emptyList();
        List<Pet> pets = new ArrayList<>();
        for (ItemStack item : player.getInventory().getContents().clone()) {
            if (CrankedPetsAPI.isPet(item)) {
                Pet pet = CrankedPetsAPI.getPetFromItem(item);
                if (pet instanceof PassivePet) {
                    if (pets.contains(pet)) continue;
                    pets.add(pet);
                }
            }
        }
        return pets;
    }

}
