package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public class ChickenPet extends Pet {

    private final Map<UUID, Long> playersUsingEXPPet = new HashMap<>();

    @Override
    public String getName() {
        return "Chicken";
    }

    @Override
    public String getDisplayName() {
        return "&a&lChicken Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTYzODQ2OWE1OTljZWVmNzIwNzUzNzYwMzI0OGE5YWIxMWZmNTkxZmQzNzhiZWE0NzM1YjM0NmE3ZmFlODkzIn19fQ==";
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
        PotionEffectUtils.addPotionEffectToPlayer(player, PotionEffectType.SPEED, 5, 1);
    }
}
