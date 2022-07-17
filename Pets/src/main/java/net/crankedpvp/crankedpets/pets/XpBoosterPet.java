package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.sql.Struct;
import java.util.*;

public class XpBoosterPet extends Pet {

    private final Map<UUID, Long> playersUsingEXPPet = new HashMap<>();

    @Override
    public String getName() {
        return "Xp Boost Pet";
    }

    @Override
    public String getDisplayName() {
        return "&aXP Boost Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTEzODM1MmY0NzQ1ZTAyYzA5MzkxNDZkYmQzNjZlNjUzNWE3ZjRlZjM5NjUzMDA5YjVjMzljMjRiOTRkNGNhNyJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Gain a 1.25x Vanilla XP",
                "&7increase for 5 minutes!"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7An experimental pet dedicated",
                "&7to boosting the experience",
                "&7of it's empowered owner"
        );
    }

    @Override
    public int getCooldownInSeconds() {
        return 3600;
    }

    @Override
    public void procAbility(Player player) {
    }
}
