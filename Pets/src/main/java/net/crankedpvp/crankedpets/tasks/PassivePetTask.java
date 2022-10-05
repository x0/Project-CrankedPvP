package net.crankedpvp.crankedpets.tasks;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.cache.PassivePetCache;
import net.crankedpvp.crankedpets.managers.PassivePetManager;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class PassivePetTask extends BukkitRunnable {
    private final PassivePetManager passivePetManager = CrankedPets.instance.getPassivePetManager();


    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            List<Pet> pets = passivePetManager.getPassivePets(player);
            for (Pet pet : pets) {
                pet.passiveAbility(player);
            }

        }
    }
}
