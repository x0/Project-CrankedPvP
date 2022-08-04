package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.Pet;
import org.bukkit.entity.Player;

import java.util.*;

public class ShieldPet extends Pet {

    private final Map<UUID, Long> playersUsingEXPPet = new HashMap<>();

    @Override
    public String getName() {
        return "Shield Pet";
    }

    @Override
    public String getDisplayName() {
        return "&a&lShield Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTJlOGE0ZjYxMjU1N2Y2MzU3MTQ0ODEyNTlkODA2M2MxM2VlNmM2ZWEzN2VlYThiMWNiZTlkNzE3ZDA1ZDRhYiJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Gain temporary",
                "&7resistance effect."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7A shield made by the",
                "&7ancient warriors from camelot.");
    }

    @Override
    public int getCooldownInSeconds() {
        return 300;
    }

    @Override
    public void procAbility(Player player) {
        //Give resistance effect
    }
}
