package net.crankedpvp.crankedpets.pets;

import lombok.Getter;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.cooldowns.PetCooldown;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class ExperiencePet extends Pet {

    @Getter
    private List<UUID> playersUsingExpPet = new ArrayList<>();

    @ConfigValue
    @Getter
    private double expMultiplier = 2.5;

    @ConfigValue
    private int duration = 300;

    @ConfigValue
    private int cooldown = 1500;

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
                "&7for 5 minutes."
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
    public PetType getPetType() {
        return PetType.MYTHIC;
    }

    @Override
    public int getCooldownInSeconds() {
        return cooldown;
    }

    @Override
    public void procAbility(Player player) {
        CooldownUtils.registerCooldown(player, new PetCooldown(getID(), getCooldownInSeconds()));
        final UUID uuid = player.getUniqueId();
        playersUsingExpPet.add(uuid);
        Bukkit.getScheduler().runTaskLaterAsynchronously(CrankedPets.getInstance(), () -> {
                    if (player.isOnline()) {
                        player.sendMessage(CC.translate("&d&lPets &8➥ &7Your experience pet ability has &c&lEXPIRED&7!"));
                    }
                    playersUsingExpPet.remove(uuid);
                }, 20L * duration);
    }

}
