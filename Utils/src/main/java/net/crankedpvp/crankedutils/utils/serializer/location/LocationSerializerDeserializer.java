package net.crankedpvp.crankedutils.utils.serializer.location;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

import java.util.List;
import java.util.stream.Collectors;

public class LocationSerializerDeserializer {

    public static String serialize(Location obj) {
        if (obj == null) {
            return "";
        }
        return obj.getWorld().getName() + ":" + obj.getBlockX() + ":" + obj.getBlockY() + ":" + obj.getBlockZ();
    }

    public static Location deserialize(String s) {
        if (s == null || s.trim().equals("")) {
            return null;
        }

        final String[] parts = s.split(":");

        if (parts.length == 4) {
            final World w = Bukkit.getServer().getWorld(parts[0]);
            final int x = Integer.parseInt(parts[1]);
            final int y = Integer.parseInt(parts[2]);
            final int z = Integer.parseInt(parts[3]);
            return new Location(w, x, y, z);
        }

        if (parts.length == 6) {
            final World w = Bukkit.getServer().getWorld(parts[0]);
            final double x = Double.parseDouble(parts[1]);
            final double y = Double.parseDouble(parts[2]);
            final double z = Double.parseDouble(parts[3]);
            final float yaw = Float.parseFloat(parts[4]);
            final float pitch = Float.parseFloat(parts[5]);
            return new Location(w, x, y, z, yaw, pitch);
        }

        return null;
    }

   public static List<Location> deserializeArray(List<String> strings) {
      return strings.stream()
              .map(LocationSerializerDeserializer::deserialize)
              .collect(Collectors.toList());
   }
}
