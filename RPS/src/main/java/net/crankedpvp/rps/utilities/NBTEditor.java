package net.crankedpvp.rps.utilities;

import com.google.common.primitives.Primitives;
import com.mojang.authlib.GameProfile;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NBTEditor {
    private static final Map<String, Class<?>> classCache;

    private static final Map<String, Method> methodCache;

    private static final Map<Class<?>, Constructor<?>> constructorCache;

    private static final Map<Class<?>, Class<?>> NBTClasses;

    private static final Map<Class<?>, Field> NBTTagFieldCache;

    private static Field NBTListData;

    private static Field NBTCompoundMap;

    private static final String version = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];

    static {
        classCache = new HashMap<>();
        try {
            classCache.put("NBTBase", Class.forName("net.minecraft.server." + version + "." + "NBTBase"));
            classCache.put("NBTTagCompound", Class.forName("net.minecraft.server." + version + "." + "NBTTagCompound"));
            classCache.put("NBTTagList", Class.forName("net.minecraft.server." + version + "." + "NBTTagList"));
            classCache.put("NBTBase", Class.forName("net.minecraft.server." + version + "." + "NBTBase"));
            classCache.put("ItemStack", Class.forName("net.minecraft.server." + version + "." + "ItemStack"));
            classCache.put("CraftItemStack",
                    Class.forName("org.bukkit.craftbukkit." + version + ".inventory." + "CraftItemStack"));
            classCache.put("Entity", Class.forName("net.minecraft.server." + version + "." + "Entity"));
            classCache.put("CraftEntity",
                    Class.forName("org.bukkit.craftbukkit." + version + ".entity." + "CraftEntity"));
            classCache.put("EntityLiving", Class.forName("net.minecraft.server." + version + "." + "EntityLiving"));
            classCache.put("CraftWorld", Class.forName("org.bukkit.craftbukkit." + version + "." + "CraftWorld"));
            classCache.put("CraftBlockState",
                    Class.forName("org.bukkit.craftbukkit." + version + ".block." + "CraftBlockState"));
            classCache.put("BlockPosition", Class.forName("net.minecraft.server." + version + "." + "BlockPosition"));
            classCache.put("TileEntity", Class.forName("net.minecraft.server." + version + "." + "TileEntity"));
            classCache.put("World", Class.forName("net.minecraft.server." + version + "." + "World"));
            classCache.put("TileEntitySkull",
                    Class.forName("net.minecraft.server." + version + "." + "TileEntitySkull"));
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        NBTClasses = new HashMap<>();
        try {
            NBTClasses.put(Byte.class, Class.forName("net.minecraft.server." + version + "." + "NBTTagByte"));
            NBTClasses.put(String.class, Class.forName("net.minecraft.server." + version + "." + "NBTTagString"));
            NBTClasses.put(Double.class, Class.forName("net.minecraft.server." + version + "." + "NBTTagDouble"));
            NBTClasses.put(Integer.class, Class.forName("net.minecraft.server." + version + "." + "NBTTagInt"));
            NBTClasses.put(Long.class, Class.forName("net.minecraft.server." + version + "." + "NBTTagLong"));
            NBTClasses.put(Short.class, Class.forName("net.minecraft.server." + version + "." + "NBTTagShort"));
            NBTClasses.put(Float.class, Class.forName("net.minecraft.server." + version + "." + "NBTTagFloat"));
            NBTClasses.put(Class.forName("[B"),
                    Class.forName("net.minecraft.server." + version + "." + "NBTTagByteArray"));
            NBTClasses.put(Class.forName("[I"),
                    Class.forName("net.minecraft.server." + version + "." + "NBTTagIntArray"));
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        methodCache = new HashMap<>();
        try {
            methodCache.put("get", getNMSClass("NBTTagCompound").getMethod("get", new Class[] { String.class }));
            methodCache.put("set",
                    getNMSClass("NBTTagCompound").getMethod("set", new Class[] { String.class, getNMSClass("NBTBase") }));
            methodCache.put("hasKey", getNMSClass("NBTTagCompound").getMethod("hasKey", new Class[] { String.class }));
            methodCache.put("setIndex", getNMSClass("NBTTagList").getMethod("a", new Class[] { int.class, getNMSClass("NBTBase") }));
            methodCache.put("add", getNMSClass("NBTTagList").getMethod("add", new Class[] { getNMSClass("NBTBase") }));
            methodCache.put("hasTag", getNMSClass("ItemStack").getMethod("hasTag", new Class[0]));
            methodCache.put("getTag", getNMSClass("ItemStack").getMethod("getTag", new Class[0]));
            methodCache.put("setTag", getNMSClass("ItemStack").getMethod("setTag", new Class[] { getNMSClass("NBTTagCompound") }));
            methodCache.put("asNMSCopy", getNMSClass("CraftItemStack").getMethod("asNMSCopy", new Class[] { ItemStack.class }));
            methodCache.put("asBukkitCopy",
                    getNMSClass("CraftItemStack").getMethod("asBukkitCopy", new Class[] { getNMSClass("ItemStack") }));
            methodCache.put("getEntityHandle", getNMSClass("CraftEntity").getMethod("getHandle", new Class[0]));
            methodCache.put("getEntityTag", getNMSClass("Entity").getMethod("c", new Class[] { getNMSClass("NBTTagCompound") }));
            methodCache.put("setEntityTag", getNMSClass("Entity").getMethod("f", new Class[] { getNMSClass("NBTTagCompound") }));
            if (version.contains("1_12") || version.contains("1_13")) {
                methodCache.put("setTileTag",
                        getNMSClass("TileEntity").getMethod("load", new Class[] { getNMSClass("NBTTagCompound") }));
            } else {
                methodCache.put("setTileTag", getNMSClass("TileEntity").getMethod("a", new Class[] { getNMSClass("NBTTagCompound") }));
            }
            methodCache.put("getTileEntity",
                    getNMSClass("World").getMethod("getTileEntity", new Class[] { getNMSClass("BlockPosition") }));
            methodCache.put("getWorldHandle", getNMSClass("CraftWorld").getMethod("getHandle", new Class[0]));
            methodCache.put("setGameProfile",
                    getNMSClass("TileEntitySkull").getMethod("setGameProfile", new Class[] { GameProfile.class }));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            methodCache.put("getTileTag", getNMSClass("TileEntity").getMethod("save", new Class[] { getNMSClass("NBTTagCompound") }));
        } catch (NoSuchMethodException exception) {
            try {
                methodCache.put("getTileTag", getNMSClass("TileEntity").getMethod("b", new Class[] { getNMSClass("NBTTagCompound") }));
            } catch (Exception exception2) {
                exception2.printStackTrace();
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        constructorCache = new HashMap<>();
        try {
            constructorCache.put(getNBTTag(Byte.class), getNBTTag(Byte.class).getConstructor(new Class[] { byte.class }));
            constructorCache.put(getNBTTag(String.class), getNBTTag(String.class).getConstructor(new Class[] { String.class }));
            constructorCache.put(getNBTTag(Double.class), getNBTTag(Double.class).getConstructor(new Class[] { double.class }));
            constructorCache.put(getNBTTag(Integer.class), getNBTTag(Integer.class).getConstructor(new Class[] { int.class }));
            constructorCache.put(getNBTTag(Long.class), getNBTTag(Long.class).getConstructor(new Class[] { long.class }));
            constructorCache.put(getNBTTag(Float.class), getNBTTag(Float.class).getConstructor(new Class[] { float.class }));
            constructorCache.put(getNBTTag(Short.class), getNBTTag(Short.class).getConstructor(new Class[] { short.class }));
            constructorCache.put(getNBTTag(Class.forName("[B")),
                    getNBTTag(Class.forName("[B")).getConstructor(new Class[] { Class.forName("[B") }));
            constructorCache.put(getNBTTag(Class.forName("[I")),
                    getNBTTag(Class.forName("[I")).getConstructor(new Class[] { Class.forName("[I") }));
            constructorCache.put(getNMSClass("BlockPosition"),
                    getNMSClass("BlockPosition").getConstructor(new Class[] { int.class, int.class, int.class }));
        } catch (Exception e) {
            e.printStackTrace();
        }
        NBTTagFieldCache = new HashMap<>();
        try {
            for (Class<?> clazz : NBTClasses.values()) {
                Field data = clazz.getDeclaredField("data");
                data.setAccessible(true);
                NBTTagFieldCache.put(clazz, data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            NBTListData = getNMSClass("NBTTagList").getDeclaredField("list");
            NBTListData.setAccessible(true);
            NBTCompoundMap = getNMSClass("NBTTagCompound").getDeclaredField("map");
            NBTCompoundMap.setAccessible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Class<?> getPrimitiveClass(Class<?> clazz) {
        return Primitives.unwrap(clazz);
    }

    public static Class<?> getNBTTag(Class<?> primitiveType) {
        if (NBTClasses.containsKey(primitiveType))
            return NBTClasses.get(primitiveType);
        return primitiveType;
    }

    public static Object getNBTVar(Object object) {
        if (object == null)
            return null;
        Class<?> clazz = object.getClass();
        try {
            if (NBTTagFieldCache.containsKey(clazz))
                return ((Field)NBTTagFieldCache.get(clazz)).get(object);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
    }

    public static Method getMethod(String name) {
        return methodCache.containsKey(name) ? methodCache.get(name) : null;
    }

    public static Constructor<?> getConstructor(Class<?> clazz) {
        return constructorCache.containsKey(clazz) ? constructorCache.get(clazz) : null;
    }

    public static Class<?> getNMSClass(String name) {
        if (classCache.containsKey(name))
            return classCache.get(name);
        try {
            return Class.forName("net.minecraft.server." + version + "." + name);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Object getItemTag(ItemStack item, Object... keys) {
        if (item == null)
            return null;
        try {
            Object stack = null;
            stack = getMethod("asNMSCopy").invoke(null, new Object[] { item });
            Object tag = null;
            if (getMethod("hasTag").invoke(stack, new Object[0]).equals(Boolean.valueOf(true))) {
                tag = getMethod("getTag").invoke(stack, new Object[0]);
            } else {
                tag = getNMSClass("NBTTagCompound").newInstance();
            }
            return getTag(tag, keys);
        } catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static ItemStack setItemTag(ItemStack item, Object value, Object... keys) {
        if (item == null)
            return null;
        try {
            Object stack = getMethod("asNMSCopy").invoke(null, new Object[] { item });
            Object tag = null;
            if (getMethod("hasTag").invoke(stack, new Object[0]).equals(Boolean.valueOf(true))) {
                tag = getMethod("getTag").invoke(stack, new Object[0]);
            } else {
                tag = getNMSClass("NBTTagCompound").newInstance();
            }
            setTag(tag, value, keys);
            getMethod("setTag").invoke(stack, new Object[] { tag });
            return (ItemStack)getMethod("asBukkitCopy").invoke(null, new Object[] { stack });
        } catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void setTag(Object tag, Object value, Object... keys) throws Exception {
        Object notCompound = getConstructor(getNBTTag(value.getClass())).newInstance(new Object[] { value });
        Object compound = tag;
        for (int index = 0; index < keys.length; index++) {
            Object key = keys[index];
            if (index + 1 == keys.length) {
                if (key == null) {
                    getMethod("add").invoke(compound, new Object[] { notCompound });
                    break;
                }
                if (key instanceof Integer) {
                    getMethod("setIndex").invoke(compound, new Object[] { Integer.valueOf(((Integer)key).intValue()), notCompound });
                    break;
                }
                getMethod("set").invoke(compound, new Object[] { key, notCompound });
                break;
            }
            Object oldCompound = compound;
            if (key instanceof Integer) {
                compound = ((List)NBTListData.get(compound)).get(((Integer)key).intValue());
            } else if (key != null) {
                compound = getMethod("get").invoke(compound, new Object[] { key });
            }
            if (compound == null || key == null) {
                if (keys[index + 1] == null || keys[index + 1] instanceof Integer) {
                    compound = getNMSClass("NBTTagList").newInstance();
                } else {
                    compound = getNMSClass("NBTTagCompound").newInstance();
                }
                if (oldCompound.getClass().getSimpleName().equals("NBTTagList")) {
                    getMethod("add").invoke(oldCompound, new Object[] { compound });
                } else {
                    getMethod("set").invoke(oldCompound, new Object[] { key, compound });
                }
            }
        }
    }

    private static Object getTag(Object tag, Object... keys) throws Exception {
        if (keys.length == 0)
            return getTags(tag);
        Object notCompound = tag;
        byte b;
        int i;
        Object[] arrayOfObject;
        for (i = (arrayOfObject = keys).length, b = 0; b < i; ) {
            Object key = arrayOfObject[b];
            if (notCompound == null)
                return null;
            if (getNMSClass("NBTTagCompound").isInstance(notCompound)) {
                notCompound = getMethod("get").invoke(notCompound, new Object[] { key });
            } else if (getNMSClass("NBTTagList").isInstance(notCompound)) {
                notCompound = ((List)NBTListData.get(notCompound)).get(((Integer)key).intValue());
            } else {
                return getNBTVar(notCompound);
            }
            b++;
        }
        if (notCompound == null)
            return null;
        if (getNMSClass("NBTTagList").isInstance(notCompound))
            return getTags(notCompound);
        if (getNMSClass("NBTTagCompound").isInstance(notCompound))
            return getTags(notCompound);
        return getNBTVar(notCompound);
    }

    private static Object getTags(Object tag) {
        Map<Object, Object> tags = new HashMap<>();
        try {
            if (getNMSClass("NBTTagCompound").isInstance(tag)) {
                Map<String, Object> tagCompound = (Map<String, Object>)NBTCompoundMap.get(tag);
                for (String key : tagCompound.keySet()) {
                    Object value = tagCompound.get(key);
                    if (getNMSClass("NBTTagEnd").isInstance(value))
                        continue;
                    tags.put(key, getTag(value, new Object[0]));
                }
            } else if (getNMSClass("NBTTagList").isInstance(tag)) {
                List<Object> tagList = (List<Object>)NBTListData.get(tag);
                for (int index = 0; index < tagList.size(); index++) {
                    Object value = tagList.get(index);
                    if (!getNMSClass("NBTTagEnd").isInstance(value))
                        tags.put(Integer.valueOf(index), getTag(value, new Object[0]));
                }
            } else {
                return getNBTVar(tag);
            }
            return tags;
        } catch (Exception e) {
            e.printStackTrace();
            return tags;
        }
    }
}
