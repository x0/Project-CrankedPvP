package net.crankedpvp.crankedpets.managers;

import lombok.Getter;
import net.crankedpvp.crankedpets.cache.PassivePetCache;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.*;

public class PassivePetManager {

    @Getter
    public final Map<UUID, Map<Pet, PassivePetCache>> passivePetPlayers;

    public PassivePetManager() {
        this.passivePetPlayers = new HashMap<>();
    }

    public void activatePassivePet(Player player, Pet pet, int slot) {
        if (hasPetActivated(player, pet)) return;
        addPetCache(player, new PassivePetCache(player, pet, slot));
    }

    public void disablePassivePet(Player player, Pet pet) {
        if (!hasPetActivated(player, pet)) return;
        passivePetPlayers.get(player.getUniqueId()).remove(pet);
    }

    public void addPetCache(Player player, PassivePetCache passivePetCache) {
        if (passivePetPlayers.containsKey(player.getUniqueId())) {
            passivePetPlayers.get(player.getUniqueId()).put(passivePetCache.getPet(), passivePetCache);
        } else {
            Map<Pet,PassivePetCache> passivePetCaches = new HashMap<>();
            passivePetCaches.put(passivePetCache.getPet(), passivePetCache);
            passivePetPlayers.put(player.getUniqueId(), passivePetCaches);
        }
    }

    public boolean hasPetActivated(Player player, Pet pet) {
        if (!passivePetPlayers.containsKey(player.getUniqueId())) return false;
        return passivePetPlayers.get(player.getUniqueId()).containsKey(pet);
    }

    public Collection<Player> getPlayersWithPet(Pet pet) {
        List<Player> players = new ArrayList<>();
        for (Map.Entry<UUID, Map<Pet, PassivePetCache>> entry : passivePetPlayers.entrySet()) {
            UUID uuid = entry.getKey();
            Map<Pet, PassivePetCache> passivePetCacheMap = entry.getValue();
            if (passivePetCacheMap.containsKey(pet)) {
                players.add(Bukkit.getPlayer(uuid));
            }
        }
        return players;
    }

}
