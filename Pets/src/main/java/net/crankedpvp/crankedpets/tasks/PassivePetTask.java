package net.crankedpvp.crankedpets.tasks;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.managers.PassivePetManager;
import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

public class PassivePetTask extends BukkitRunnable {
    private final PassivePetManager passivePetManager = CrankedPets.instance.getPassivePetManager();

    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            List<Pet> pets = passivePetManager.getPassivePets(player);
            for (Pet pet : pets) {
                if(!(pet instanceof PassivePet)) continue;
                PassivePet passivePet = (PassivePet) pet;
                passivePet.passiveAbility(player);
            }
        }
    }
}
