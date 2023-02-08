package net.crankedpvp.crankedpets.tasks;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.managers.PassivePetManager;
import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;
import java.util.stream.Collectors;

public class PassivePetTask extends BukkitRunnable {
    private final PassivePetManager passivePetManager = CrankedPets.instance.getPassivePetManager();

    @Override
    public void run() {
        Map<UUID, List<Pet>> mapCopy = new HashMap<>(passivePetManager.getPassivePetsMap());
        for (Map.Entry<UUID, List<Pet>> entry : mapCopy.entrySet()) {
            UUID uuid = entry.getKey();
            Player player = Bukkit.getPlayer(uuid);
            if (player == null || !player.isOnline()) {
                passivePetManager.getPassivePetsMap().remove(uuid);
                continue;
            }
            List<Pet> oldPets = entry.getValue();
            List<Pet> currentPets = passivePetManager.getCurrentPassivePets(player);

            for (Pet pet : oldPets) {
                if (!currentPets.contains(pet)) {
                    ((PassivePet)pet).disablePassiveAbility(player);
                }
            }


            for (Pet pet : currentPets) {
                ((PassivePet)pet).passiveAbility(player);
            }
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            passivePetManager.scanPlayerInventory(player);
        }
    }


}
