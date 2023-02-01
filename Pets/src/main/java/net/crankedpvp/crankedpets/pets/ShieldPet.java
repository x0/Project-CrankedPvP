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

public class ShieldPet extends Pet {
    @ConfigValue
    private int resLevel = 1;

    @ConfigValue
    private int duration = 10;

    @ConfigValue
    private int cooldown = 900;

    @Override
    public String getName() {
        return "Shield";
    }

    @Override
    public String getDisplayName() {
        return "&3&lShield Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTFkMDIyNTkzNzkxZjA1OTM5ZjYyZDYwY2Q1ZDg2NWZmNjhjOWI0OTNlYWFmYWI1ZTQ0MjZjODllMDE2ZTNkIn19fQ==";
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
                "&7&oA shield made by the",
                "&7&oancient warriors from camelot.");
    }

    @Override
    public PetType getPetType() {
        return PetType.COMMON;
    }


    @Override
    public int getCooldownInSeconds() {
        return cooldown;
    }

    @Override
    public void procAbility(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.DAMAGE_RESISTANCE, resLevel, "ShieldPet", duration);
        CooldownUtils.registerCooldown(player, new PetCooldown(getID(), getCooldownInSeconds()));

    }

}
