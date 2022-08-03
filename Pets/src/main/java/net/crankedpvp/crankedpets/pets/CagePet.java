package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;

import java.util.*;

public class CagePet extends Pet {

    private final Map<UUID, Long> playersUsingEXPPet = new HashMap<>();

    @Override
    public String getName() {
        return "Cage Pet";
    }

    @Override
    public String getDisplayName() {
        return "&e&lCage Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDhlNjUyNTM4NWY3NDgzMjJlZWNjNDE2ODliNjkwYWExZWJiYjIxNzJlYzJjNGEyZWFjMTRmMjJkOTRlZTNiYSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Summons a dimensional",
                "&7cage for x seconds."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7A dangerous pet created",
                "&7by prisoners that",
                "&7escaped from the metal cages."
        );
    }

    @Override
    public int getCooldownInSeconds() {
        return 300;
    }

    @Override
    public void procAbility(Player player) {
    }
}
