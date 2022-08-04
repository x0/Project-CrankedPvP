package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;

import java.util.*;

public class ValentinePet extends Pet {

    private final Map<UUID, Long> playersUsingEXPPet = new HashMap<>();

    @Override
    public String getName() {
        return "Valentine Pet";
    }

    @Override
    public String getDisplayName() {
        return "&c&lValentine Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWUzNGQ0MjlkMWJhOTIzYzlmYjBjZjg1MWZiY2Y4YjQ0YmYxMGY3ZGE1MWZmMzI2NjJmNDc2NmE2ZjZlNTYyOSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Gain temporary",
                "&7regeneration effect."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7A pet that is not scared",
                "&7to to spread it's positive",
                "&vibes among it's owners."
        );
    }

    @Override
    public int getCooldownInSeconds() {
        return 600;
    }

    @Override
    public void procAbility(Player player) {
        //Give regen effect

    }
}
