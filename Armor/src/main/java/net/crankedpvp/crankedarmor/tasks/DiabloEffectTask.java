package net.crankedpvp.crankedarmor.tasks;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.List;

public class DiabloEffectTask extends BukkitRunnable {

    private final Player player;
    private final List<ArmorStand> swords;
    private int currentIndex;
    private DamageHandler damageHandler;
    private int amountOfSwords = 5;
    private BukkitTask bukkitRunnable;

    public DiabloEffectTask(Player player, DamageHandler damageHandler) {
        this.player = player;
        this.swords = new ArrayList<>();
        this.currentIndex = 0;
        this.damageHandler = damageHandler;
        this.bukkitRunnable = new BukkitRunnable() {
            public void run() {
                clearSwords();
                spawnSwords(player.getLocation(), 5 - currentIndex);
            }
        }.runTaskTimer((Plugin) CrankedArmor.getInstance(), 0L, 1L);
    }

    @Override
    public void run() {
        if (player.isDead() || !WorldGuardUtils.canPvPInRegion(player)) {
            clearSwords();
            bukkitRunnable.cancel();
            this.cancel();
            return;
        }
        if (currentIndex == amountOfSwords) {
            clearSwords();
            bukkitRunnable.cancel();
            this.cancel();
            return;
        }


        spawnSwords(player.getLocation(), amountOfSwords);
        ArmorStand sword = swords.get(0);
        if (!sword.isDead()) {
            damageHandler.damage(player, 5, "&4&lDiablo Devour");
            player.sendMessage(CC.translate("&4&l* DIABLO DEVOUR &7[-5HP] &4&l*"));
            sword.remove();
        }
        currentIndex++;
    }

    public void clearSwords() {
        for (ArmorStand sword : swords) {
            sword.remove();
        }
        swords.clear();
    }

    public void spawnSwords(Location playerLocation, int amount) {
        double x = playerLocation.getX();
        double y = playerLocation.getY() + 1;
        double z = playerLocation.getZ();
        double angle = (2 * Math.PI) / 5;
        for (int i = 0; i < amount; i++) {
            double x1 = x + (1 * Math.cos(angle * i));
            double z1 = z + (1 * Math.sin(angle * i));
            Location location = new Location(playerLocation.getWorld(), x1, y + 1.5, z1);
            ArmorStand armorStand = (ArmorStand) playerLocation.getWorld().spawnEntity(location, EntityType.ARMOR_STAND);
            armorStand.setVisible(false);
            armorStand.setGravity(false);
            armorStand.setCanPickupItems(false);
            armorStand.setSmall(true);
            armorStand.setItemInHand(new ItemStack(Material.STONE_SWORD));
            swords.add(armorStand);
        }
    }


}


