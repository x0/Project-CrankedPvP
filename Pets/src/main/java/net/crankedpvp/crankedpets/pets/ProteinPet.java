package net.crankedpvp.crankedpets.pets;

import com.massivecraft.factions.util.RelationUtil;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedpets.cooldowns.PetCooldown;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.wildpvp.CagePvPPlugin;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class ProteinPet extends Pet {

    @ConfigValue
    private int potionLevel = 3;

    @ConfigValue
    private int cooldown = 300;

    @ConfigValue
    private int duration = 4;

    @Override
    public String getName() {
        return "Protein";
    }

    @Override
    public String getDisplayName() {
        return "&e&lProtein Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjhiNjRjZWQxYTM4YTljYzBmYTQ3ZTEzN2ZjZWJhOGJhYjU4YzIxNGZmZmYwZmNhNzYxYjg0NmU2OGNiZWU5YSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fGives all allies within an 8 block",
                "&fradius a temporary Strength buff",
                "&ffor four seconds."
        );
    }

    @Override
    public PetType getPetType() {
        return PetType.MYTHIC;
    }

    @Override
    public int getCooldownInSeconds() {
        return this.cooldown;
    }

    @Override
    public void procAbility(Player player) {
        CooldownUtils.registerCooldown(player, new PetCooldown(getID(), getCooldownInSeconds()));
        PlayerUtils.getNearbyPlayers(player, 8)
                .stream()
                .filter(loopPlayer -> !FactionUtils.cantPvPFaction(loopPlayer, player))
                .filter(loopPlayer -> !CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(loopPlayer))
                .forEach(loopPlayer -> PotionEffectUtils.addPotionEffect(loopPlayer, PotionEffectType.INCREASE_DAMAGE, this.potionLevel, this.getName(), this.duration));
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.INCREASE_DAMAGE, this.potionLevel, this.getName(), this.duration);
    }
}
