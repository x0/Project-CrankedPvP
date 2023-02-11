package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.struct.PassivePet;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class KrakenPet extends Pet implements PassivePet, Listener {

    @ConfigValue
    private int outgoingDamageWhileInWater;

    @Override
    public String getName() {
        return "Kraken";
    }

    @Override
    public String getDisplayName() {
        return "&e&lKraken Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTUzMGQyMDY1MWFhMzhjMGU4MmMyZGFmYzM1MDQ0NDNjYzZhNGI5ZTZlZWQxNDViNmVkY2U5OTQ3OWNlODQ4ZiJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fDeal more outgoing damage",
                "&fwhile submerged in water"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oA legendary sea monster",
                "&7&oin the form of a pocket",
                "&7&osized inventory pet."
        );
    }

    @Override
    public PetType getPetType() {
        return PetType.MYTHIC;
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
    }

    @EventHandler
    public void moreDamage(EntityDamageByEntityEvent event) {
        if(event.getDamager() == null) return;
        if(event.getEntity() == null) return;

        if (!(event.getDamager() instanceof Player)) return;
        Player damager = (Player) event.getDamager();
        if(CrankedPets.getInstance().getPassivePetManager().getPassivePets(damager).contains(this)) {
            if(event.getEntity() instanceof Player) {
                Player victim = (Player) event.getEntity();
                if(CrankedMasksAPI.hasMaskEquipped(victim, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("leviathan"))) return;
            }
            if(damager.getLocation().getBlock().isLiquid()) {
                super.getDamageHandler().increaseDamage(this.outgoingDamageWhileInWater, event, "KrakenPet");
            }
        }
    }
}
