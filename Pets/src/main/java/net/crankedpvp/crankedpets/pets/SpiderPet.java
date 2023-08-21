package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.cooldowns.PetCooldown;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.PetType;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.BlockUtil;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.wildpvp.CagePvPPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

import java.util.Arrays;
import java.util.List;

public class SpiderPet extends Pet {

    @ConfigValue
    private int abilityDuration = 5;

    @ConfigValue
    private int cooldown = 900;

    @ConfigValue
    private int radius = 10;

    @Override
    public String getName() {
        return "Spider";
    }

    @Override
    public String getDisplayName() {
        return "&e&lSpider Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzVlMjQ4ZGEyZTEwOGYwOTgxM2E2Yjg0OGEwZmNlZjExMTMwMDk3ODE4MGVkYTQxZDNkMWE3YThlNGRiYTNjMyJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&fTrap nearby enemies in",
                "&fa sticky cobweb"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oYour fellow spider companion",
                "&7&othat'll lure enemies into it's",
                "&7&owebs, allowing you to strike."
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
        for(Player target : PVPUtils.getNearbyEnemyPlayersExceptPlayer(player, radius)) {
            if(StarItemsAPI.playerHasStarItem(target, "ignitedholograph")) continue;
            if (CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(target) && !CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(player) || !CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(target) && CagePvPPlugin.getInstance().getWildPvPManager().hasWildPvP(player)) continue;
            if (EssentialsUtils.isVanished(target)) continue;
            Location location = target.getLocation();

            Block underBlock = location.clone().getBlock();

            Material underBlockType = underBlock.getType();

            boolean setAtLeastOne = false;

            if(underBlockType == Material.AIR) {
                BlockUtil.setBlockFast(underBlock, Material.WEB.getId(), (byte) 0, false);
                setAtLeastOne = true;
            }
            if(setAtLeastOne) {
                Bukkit.getScheduler().runTaskLater(CrankedPets.getInstance(), () -> {


                    if (underBlock.getType() == Material.WEB) {
                        //underBlock.setType(Material.AIR);
                        BlockUtil.setAir(underBlock, true);

                    }
                }, abilityDuration * 20L);

            }
        }
    }

}
