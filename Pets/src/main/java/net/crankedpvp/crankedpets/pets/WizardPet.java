package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.cooldowns.PetCooldown;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.Potion;
import org.bukkit.potion.PotionType;

import java.util.Arrays;
import java.util.List;

public class WizardPet extends Pet {

    @ConfigValue
    private int cooldown = 900;

    @ConfigValue
    private int amountOfPotions = 3;

    @Override
    public String getName() {
        return "Wizard";
    }

    @Override
    public String getDisplayName() {
        return "&4&lWizard Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2JmYzE3ZWQ5MjhhZGZhZmZmYmY5ZjkxNTg5ZjBkNWI3YWIyMTZmNzRjMGQ3MjE0ZjI5ZTY5NDM4ZTYwOTdiMCJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fGive yourself " + this.amountOfPotions + " instant",
                "&fhealth two potions"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oA pet that is willing to",
                "&7&ogive you potions at the",
                "&7&oexpense of it's own sanity"
        );
    }

    @Override
    public PetType getPetType() {
        return PetType.CURSED;
    }


    @Override
    public int getCooldownInSeconds() {
        return cooldown;
    }


    @Override
    public void procAbility(Player player) {
        for(int i = 0; i < this.amountOfPotions; i++)
            player.getInventory().addItem(getPotion());
        CooldownUtils.registerCooldown(player, new PetCooldown(getID(), getCooldownInSeconds()));

    }

    private ItemStack getPotion() {
        Potion splash = new Potion(PotionType.INSTANT_HEAL, 2);
        splash.setSplash(true);
        return splash.toItemStack(1);
    }

}
