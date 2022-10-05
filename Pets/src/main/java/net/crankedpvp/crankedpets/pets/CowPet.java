package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public class CowPet extends Pet {


    @Override
    public String getName() {
        return "Cow";
    }

    @Override
    public String getDisplayName() {
        return "&6&lCow Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDY1NTE4NDA5NTVmNTI0MzY3NTgwZjExYjM1MjI4OTM4YjY3ODYzOTdhOGYyZThjOGNjNmIwZWIwMWI1ZGIzZCJ9fX0=";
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
                "&7&oAn abnormal pet making",
                "&7&oit's owner feel light",
                "&7&olike a chicken when he flies."
        );
    }

    @Override
    public boolean isActivePet() {
        return false;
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
        player.sendMessage(CC.translate("&cDisabled pet " + getDisplayName()));
        PotionEffectUtils.removePotionEffectFromPlayer(player, PotionEffectType.SPEED);
    }
}
