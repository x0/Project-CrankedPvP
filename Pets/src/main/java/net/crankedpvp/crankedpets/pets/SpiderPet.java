package net.crankedpvp.crankedpets.pets;

import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.utils.BlockUtil;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.staritems.StarItemsAPI;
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
        return "&8&lSpider Pet";
    }

    @Override
    public String getTexture() {
        return "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzVlMjQ4ZGEyZTEwOGYwOTgxM2E2Yjg0OGEwZmNlZjExMTMwMDk3ODE4MGVkYTQxZDNkMWE3YThlNGRiYTNjMyJ9fX0=";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&7Trap nearby enemies in",
                "&7a sticky cobweb"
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
    public int getCooldownInSeconds() {
        return cooldown;
    }


    @Override
    public void procAbility(Player player) {
        CrankedPetsAPI.enterCooldown(player);
        for(Player target : PVPUtils.getNearbyEnemyPlayersExceptPlayer(player, radius)) {
            if(StarItemsAPI.playerHasStarItem(target, "frostbite")) continue;
            Location location = target.getLocation();
            target.setVelocity(new Vector(0, 0.8, 0));

            Block topBlock = location.clone().add(0, 2, 0).getBlock();
            Block underBlock = location.clone().add(0, 1, 0).getBlock();

            Material topBlockType = topBlock.getType();
            Material underBlockType = underBlock.getType();

            boolean setAtLeastOne = false;

            if(topBlockType == Material.AIR) {
                BlockUtil.setBlockFast(topBlock, Material.WEB.getId(), (byte) 0, false);
                //topBlock.setType(Material.WEB);
                setAtLeastOne = true;
            }

            if(underBlockType == Material.AIR) {
                //underBlock.setType(Material.WEB);
                BlockUtil.setBlockFast(underBlock, Material.WEB.getId(), (byte) 0, false);
                setAtLeastOne = true;
            }

            if(setAtLeastOne) {
                Bukkit.getScheduler().runTaskLater(CrankedPets.getInstance(), () -> {
                    if(topBlock.getType() == Material.WEB) {
                        //topBlock.setType(Material.AIR);
                        BlockUtil.setAir(topBlock, true);

                    }

                    if (underBlock.getType() == Material.WEB) {
                        //underBlock.setType(Material.AIR);
                        BlockUtil.setAir(underBlock, true);

                    }
                }, abilityDuration * 20L);

            }
        }
    }

}
