package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.cooldowns.PetCooldown;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TitanPet extends Pet implements Listener {

    @ConfigValue
    private int duration = 5;

    @ConfigValue
    private int cooldown = 300;

    @ConfigValue
    private double damageIncreasePercent = 10;

    @ConfigValue
    private double damageIncreasePercentCritical = 5;

    private List<Player> titanAbility = new ArrayList<>();

    @Override
    public String getName() {
        return "Titan";
    }

    @Override
    public String getDisplayName() {
        return "&4&lTitan Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzJlNWE5ODRjMzZlZTczMjE3Y2I0YjAzMmQyMTM2MDk2YWZiMWQ3NjEwNDU1OWExNTM5OWI5YzBjNGQyN2NmNiJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&f* Clear all debuffs",
                "&f* 1.1x Outgoing damage (5s)",
                "&f* 1.15x Outgoing critical damage (5s)",
                "&f* Automatic /fix all"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oMark your target for assured destruction");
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
        this.titanAbility.add(player);
        for(ItemStack itemStack : player.getInventory().getArmorContents())
            if(ItemUtils.isEnchantable(itemStack)) itemStack.setDurability((short) 0);
        for(ItemStack itemStack : player.getInventory().getContents())
            if(ItemUtils.isEnchantable(itemStack)) itemStack.setDurability((short) 0);
        PotionEffectUtils.bless(player);
        CooldownUtils.registerCooldown(player, new PetCooldown(getID(), getCooldownInSeconds()));
        player.updateInventory();

        Bukkit.getScheduler().runTaskLater(CrankedPets.getInstance(), () -> this.titanAbility.remove(player), this.duration * 20L);
    }

    @EventHandler
    public void extraDamageOnTitanPet(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null) return;
        if(event.getDamager() == null) return;
        if(!(event.getDamager() instanceof Player)) return;
        Player player = (Player)event.getDamager();
        if(!this.titanAbility.contains(player)) return;
        if(event.getEntity() instanceof Player && StarItemsAPI.playerHasStarItem((Player) event.getEntity(), "olympus")) return;
        if(event.getEntity() instanceof Player && StarItemsAPI.playerHasStarItem((Player) event.getEntity(), "combo")) return;
        super.getDamageHandler().increaseDamage(this.damageIncreasePercent, event, "TitanPet");
        if(PVPUtils.isCritical(player)) {
            super.getDamageHandler().increaseDamage(this.damageIncreasePercentCritical, event, "TitanPetCritical");
        }
    }
}
