package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class ChickenPet extends Pet implements PassivePet {


    @Override
    public String getName() {
        return "Chicken";
    }

    @Override
    public String getDisplayName() {
        return "&7&lChicken Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2EzNTgyY2U0ODg5MzMzZGFkMzI5ZTRlMjQzNzJhMDNhNWRhYTJjMzQyODBjNTYyNTZhZjUyODNlZGIwNDNmOCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fGain a permanent speed effect"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oYou shall run fast by",
                "&7&omy side, flap flap."
        );
    }

    @Override
    public PetType getPetType() {
        return PetType.COMMON;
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
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "ChickenPet");
    }


    @Override
    public void disablePassiveAbility(Player player) {
        PotionEffectUtils.removePotionEffect(player, "ChickenPet");
    }
}
