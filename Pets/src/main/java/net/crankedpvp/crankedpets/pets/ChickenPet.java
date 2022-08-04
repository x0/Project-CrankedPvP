package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;

import java.util.*;

public class ChickenPet extends Pet {

    private final Map<UUID, Long> playersUsingEXPPet = new HashMap<>();

    @Override
    public String getName() {
        return "Chicken Pet";
    }

    @Override
    public String getDisplayName() {
        return "&a&lChicken Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWY1ZmY1NDUxYzAzNjAwZmRhMGQ2MzJmNjlhMzU0Yjk2NzQzZWVkMGY0NTgwMmEwMmUzOWNlZDk5ZmE2YTA0ZiJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Gain Speed V",
                "&7for x seconds."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7An abnormal pet making",
                "&7it's owner feel light",
                "&7like a chicken when he flies."
        );
    }

    @Override
    public int getCooldownInSeconds() {
        return 300;
    }

    @Override
    public void procAbility(Player player) {
        //Add speed 5
    }
}
