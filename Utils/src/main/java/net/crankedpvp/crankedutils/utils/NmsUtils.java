package net.crankedpvp.crankedutils.utils;

import org.bukkit.Bukkit;

import java.lang.reflect.Field;

public final class NmsUtils {

    private NmsUtils() {

    }

    public static Object getPrivateField(String fieldName, Class<?> clazz, Object object) {
        Field field;
        Object o = null;

        try {
            field = clazz.getDeclaredField(fieldName);

            field.setAccessible(true);

            o = field.get(object);
        }
        catch(NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }

        return o;
    }

    public static Class<?> getNMSClass(String className){
        try {
            String fullName = "net.minecraft.server." + getVersion() + className;
            Class<?> clazz = Class.forName(fullName);
            return clazz;
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public static String getVersion(){
        String name = Bukkit.getServer().getClass().getPackage().getName();
        return name.substring(name.lastIndexOf('.') + 1) + ".";
    }

    public static Class<?> getCraftClass(String className){
        try {
            String fullName = "org.bukkit.craftbukkit." + getVersion() + className;
            Class<?> clazz = Class.forName(fullName);
            return clazz;
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    
}
