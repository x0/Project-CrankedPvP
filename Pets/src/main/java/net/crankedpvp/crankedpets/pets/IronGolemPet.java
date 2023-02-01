package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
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

public class IronGolemPet extends Pet {
    @ConfigValue
    private int potionLevel = 5;

    @ConfigValue
    private int duration = 10;

    @ConfigValue
    private int cooldown = 300;

    @Override
    public String getName() {
        return "Iron Golem";
    }

    @Override
    public String getDisplayName() {
        return "&e&lIron Golem Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTIyY2M2ZWEzODdmYWQ1ZjI1Y2VmMjU3YTgzMWVhOGQ5N2UwZGZhMmMzNDU0MWZkOGM3ODMwMjAzOGFkMWZiMyJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Gain temporary",
                "&7extra hearts."
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oA heavy and bulky pet",
                "&7&ocreated to protect it's owner.");
    }

    @Override
    public PetType getPetType() {
        return PetType.MYTHIC;
    }


    @Override
    public int getCooldownInSeconds() {
        return cooldown;
    }

    @Override
    public void procAbility(Player player) {
        int potionLevel = this.potionLevel;
        if(Objects.equals(CrankedArmorAPI.getCurrentArmorSet(player), CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID("reaper")))
            potionLevel += 2;
        PotionEffectUtils.addExtraPotionEffect(player, PotionEffectType.ABSORPTION, potionLevel, "IronGolemPet", duration);
        CooldownUtils.registerCooldown(player, new PetCooldown(getID(), getCooldownInSeconds()));
    }
}
