package net.crankedpvp.crankedutils.utils;

import com.google.common.collect.Lists;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.*;

import java.util.List;


public class EntityUtils {

    public static String getHealthString(LivingEntity entity) {
        int intHealth = (int) entity.getHealth();
        int intMaxHealth = (int) entity.getMaxHealth();
        int amountOfTimes = intMaxHealth - (intMaxHealth - intHealth);
        amountOfTimes = (int) Math.ceil((double) amountOfTimes / intMaxHealth * 8);
        StringBuilder builder = new StringBuilder();
        for (int i = 1; i <= 8; i++) {
            if (amountOfTimes >= i) {
                builder.append(CC.translate(CC.RedB + "❤"));
            } else {
                builder.append(CC.translate(CC.WhiteB + "❤"));
            }
        }
        return builder.toString();
    }

    public static String getEntityName(EntityType type) {
        if (type == EntityType.IRON_GOLEM) {
            return "Iron Golem";
        }
        if (type == EntityType.MUSHROOM_COW) {
            return "Mushroom Cow";
        }
        return type.getName();
    }
}
