package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.sql.Struct;
import java.util.*;

public class ExperiencePet extends Pet {

    private final Map<UUID, Long> playersUsingEXPPet = new HashMap<>();

    @Override
    public String getName() {
        return "Experience";
    }

    @Override
    public String getDisplayName() {
        return "&e&lExperience Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjIwNjU3ZTI0YjU2ZTFiMmY4ZmMyMTlkYTFkZTc4OGMwYzI0ZjM2Mzg4YjFhNDA5ZDBjZDJkOGRiYTQ0YWEzYiJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Gain an EXP multiplier",
                "&7for x minutes."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oAn experimental pet dedicated",
                "&7&oto boosting the experience",
                "&7&oof it's empowered owner."
        );
    }

    @Override
    public boolean isActivePet() {
        return true;
    }

    @Override
    public void passiveAbility(Player player) {

    }

    @Override
    public int getCooldownInSeconds() {
        return 3600;
    }

    @Override
    public void procAbility(Player player) {
        //TODO
        CrankedPetsAPI.enterCooldown(player);
    }

    @Override
    public void disablePassiveAbility(Player player) {
    }
}
