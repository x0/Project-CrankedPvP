package net.crankedpvp.crankedpets.cache;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;

@Getter
public class PassivePetCache {

    @Setter
    private int slot;
    private final Pet pet;
    private final Player player;

    public PassivePetCache(Player player, Pet pet, int slot) {
        this.pet = pet;
        this.slot = slot;
        this.player = player;
    }

}
