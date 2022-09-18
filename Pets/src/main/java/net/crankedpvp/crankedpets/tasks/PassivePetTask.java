package net.crankedpvp.crankedpets.tasks;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.cache.PassivePetCache;
import net.crankedpvp.crankedpets.managers.PassivePetManager;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Map;
import java.util.UUID;

public class PassivePetTask extends BukkitRunnable {
    private final PassivePetManager passivePetManager = CrankedPets.instance.getPassivePetManager();


    @Override
    public void run() {
        for (Map.Entry<UUID, Map<Pet, PassivePetCache>> entry : passivePetManager.passivePetPlayers.entrySet()) {
            UUID uuid = entry.getKey();
            Map<Pet, PassivePetCache> passivePetCacheMap = entry.getValue();
            for (Pet pet : passivePetCacheMap.keySet()) {
                pet.passiveAbility(Bukkit.getPlayer(uuid));
            }
        }
    }
}
