package net.crankedpvp.crankedarmor.tasks;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.EulerAngle;

import java.util.*;

public class DiabloEffectTask extends BukkitRunnable {

    private final Player player;
    private final List<ArmorStand> armorStands;
    private int counter;
    private final DamageHandler damageHandler;
    private final DiabloUpdateLocationsTask diabloUpdateLocationsTask;

    public DiabloEffectTask(Player player, DamageHandler damageHandler) {
        this.player = player;
        armorStands = new ArrayList<>();
        this.counter = 0;
        this.damageHandler = damageHandler;
        spawnAllSwords(6);
        this.diabloUpdateLocationsTask = new DiabloUpdateLocationsTask(player.getUniqueId(), armorStands);
        diabloUpdateLocationsTask.runTaskTimer(CrankedArmor.getInstance(), 0L, 1);
    }

    @Override
    public void run() {
        if (player.isDead() || !WorldGuardUtils.canPvPInRegion(player)) {
            clearSwords();
            diabloUpdateLocationsTask.cancel();
            this.cancel();
            return;
        }
        if (counter == 5) {
            clearSwords();
            diabloUpdateLocationsTask.cancel();
            this.cancel();
            return;
        }
        update();
        counter++;
    }

    public void update() {
        if (armorStands.isEmpty()) clearSwords();
        ArmorStand armorStand = armorStands.get(0);
        if (!armorStand.isDead()) {
            damageHandler.damage(player, 10, "&4&lDiablo Devour");
            player.sendMessage(CC.translate("&4&l* DIABLO DEVOUR &7[-10HP] &4&l*"));
            armorStand.remove();
            armorStands.remove(0);
        }
    }

    public void clearSwords() {
        for (ArmorStand sword : armorStands) {
            sword.remove();
        }
        armorStands.clear();
    }

    public void spawnAllSwords(int amount) {
        Location playerLocation = player.getLocation();
        double x = playerLocation.getX();
        double y = playerLocation.getY() + 1;
        double z = playerLocation.getZ();
        double angle = (2 * Math.PI) / 5;
        for (int i = 0; i < amount; i++) {
            double x1 = x + (1 * Math.cos(angle * i));
            double z1 = z + (1 * Math.sin(angle * i));
            Location location = new Location(playerLocation.getWorld(), x1, y + 1.5, z1);
            spawnArmorStand(location);
        }

    }



    public ArmorStand spawnArmorStand(Location location) {
        ArmorStand armorStand = (ArmorStand) location.getWorld().spawnEntity(location, EntityType.ARMOR_STAND);
        armorStand.setVisible(false);
        armorStand.setGravity(false);
        armorStand.setCanPickupItems(false);
        armorStand.setSmall(true);
        armorStand.setItemInHand(new ItemStack(Material.STONE_SWORD));
        armorStand.setRightArmPose(new EulerAngle(Math.toRadians(90), Math.toRadians(180), 0));
        armorStands.add(armorStand);
        return armorStand;
    }




}


