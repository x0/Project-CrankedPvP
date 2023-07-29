package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class CowPet extends Pet implements PassivePet {


    @Override
    public String getName() {
        return "Cow";
    }

    @Override
    public String getDisplayName() {
        return "&4&lCow Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDY1NTE4NDA5NTVmNTI0MzY3NTgwZjExYjM1MjI4OTM4YjY3ODYzOTdhOGYyZThjOGNjNmIwZWIwMWI1ZGIzZCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fNegate all negative",
                "&fpotion effects."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oWho would harm a cow",
                "&7&owhen it did nothing wrong",
                "&7&oto them. It's just tasty."
        );
    }

    @Override
    public PetType getPetType() {
        return PetType.CURSED;
    }

    @Override
    public int getCooldownInSeconds() {
        return 300;
    }

    @Override
    public void procAbility(Player player) {
    }

    @Override
    public void passiveAbility(Player player) {
    }

    @Override
    public void disablePassiveAbility(Player player) {
    }
}
