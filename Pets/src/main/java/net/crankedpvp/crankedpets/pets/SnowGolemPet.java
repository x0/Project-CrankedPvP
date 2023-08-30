package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.cooldowns.PetCooldown;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.*;

public class SnowGolemPet extends Pet implements Listener {

    private List<UUID> proced = new ArrayList<>();

    @ConfigValue
    private int duration = 7;

    @ConfigValue
    private int cooldown = 300;

    @Override
    public String getName() {
        return "Snow Golem";
    }

    @Override
    public String getDisplayName() {
        return "&e&lSnow Golem Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzIwMGExZDc2YTJiODMwMjUyZTAxN2MyMDJjZDUwYzlhM2NkNjIzYjQ5MTdlZDc4NjYxYTlhMzcyNjBhNDE5MSJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fBecome immune to taking damage in",
                "&fexchange for the ability to attack",
                "&ffor a short period of time"
        );
    }

    @Override
    public List<String> getLore() {
        return Collections.emptyList();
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
        this.proced.add(player.getUniqueId());
        CrankedPets.getInstance().getServer().getScheduler().runTaskLater(CrankedPets.getInstance(), () -> this.proced.remove(player.getUniqueId()), this.duration * 20L);
    }

    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if(event.getDamager() instanceof Player && event.getEntity() instanceof Player) {

            Player damager = (Player) event.getDamager();
            Player entity = (Player) event.getEntity();

            if(this.proced.contains(entity.getUniqueId())) {
                if(!StarItemsAPI.playerHasStarItem(damager, "void")) {
                    CrankedUtils.getInstance().getDamageHandler().cancelDamage(event, "Snowgolem");
                    damager.sendMessage(CC.translate("&c&lSnow Golem &8" + Arrow.arrow() + " &eNo damage was dealt due to the Snow Golem Pet"));
                    return;
                }
                damager.sendMessage(CC.translate("&d&lVoid &8" + Arrow.arrow() + " &eYou bypassed the &c&lSnow Golem &epet damage cancellation"));
            }

            if(this.proced.contains(damager.getUniqueId())) {
                CrankedUtils.getInstance().getDamageHandler().cancelDamage(event, "Snowgolem");
                damager.sendMessage(CC.translate("&c&lSnow Golem &8" + Arrow.arrow() + " &eNo damage was dealt due to the Snow Golem Pet"));
            }
        }
    }

}
