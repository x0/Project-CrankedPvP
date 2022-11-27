package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class LuckyBotPet extends Pet implements PassivePet {

    @ConfigValue
    private double slotBotRetrievalChance = 0.325;

    @ConfigValue
    private int cooldownInSeconds = 300;

    @Override
    public String getName() {
        return "LuckyBot";
    }

    @Override
    public String getDisplayName() {
        return "&e&lLucky Bot Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDM1Mjk0NzZlMGYxZGVlOGExYmQ4OGM0OGIyZDlhYzU3YjgyNmRiNjJmNWVmYTdjZmQzNTljNmZkODI4YzhlIn19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7+" + this.slotBotRetrievalChance + "% chance to retrieve",
                "&7your slot bot back upon use"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oA very lucky companion that",
                "&7&oallows its holder to occasionally",
                "&7&oreceive slot bots back upon rolling"
        );
    }

    @Override
    public int getCooldownInSeconds() {
        return cooldownInSeconds;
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
