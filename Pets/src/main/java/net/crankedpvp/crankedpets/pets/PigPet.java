package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class PigPet extends Pet implements PassivePet {


    @Override
    public String getName() {
        return "Pig";
    }

    @Override
    public String getDisplayName() {
        return "&7&lPig Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmVlODUxNDg5MmYzZDc4YTMyZTg0NTZmY2JiOGM2MDgxZTIxYjI0NmQ4MmYzOThiZDk2OWZlYzE5ZDNjMjdiMyJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fGain a permanent saturation effect"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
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
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SATURATION, 1, "Pig Pet");
    }

    @Override
    public void disablePassiveAbility(Player player) {
        PotionEffectUtils.removePotionEffect(player, "Pig Pet");
    }
}
