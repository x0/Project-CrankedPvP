package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.cooldowns.PetCooldown;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public class ValentinePet extends Pet {
    @ConfigValue
    private int regenLevel = 5;

    @ConfigValue
    private int regenDuration = 10;


    @ConfigValue
    private int cooldown = 900;

    @Override
    public String getName() {
        return "Valentine";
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
                "&7&oA pet that is not scared",
                "&7&oto to spread it's positive",
                "&7&ovibes among it's owners."
        );
    }

    @Override
    public PetType getPetType() {
        return PetType.SEASON;
    }

    @Override
    public int getCooldownInSeconds() {
        return cooldown;
    }


    @Override
    public void procAbility(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.REGENERATION, regenLevel, "ValentinePet", regenDuration);
        CooldownUtils.registerCooldown(player, new PetCooldown(getID(), getCooldownInSeconds()));

    }
}
