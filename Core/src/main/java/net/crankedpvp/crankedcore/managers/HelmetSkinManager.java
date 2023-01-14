package net.crankedpvp.crankedcore.managers;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.struct.StarItem;
import net.minecraft.server.v1_8_R3.Container;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.lang.reflect.Field;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class HelmetSkinManager {


    private PacketAdapter entityEquipListener;
    private PacketAdapter windowItemsListener;
    private PacketAdapter setSlotListener;

    public void load(CrankedCore plugin) {
        this.loadEntityEquipListener(plugin);
        this.loadSetSlotListener(plugin);
        this.loadWindowItemsListener(plugin);

        ProtocolManager protocolManager = ProtocolLibrary.getProtocolManager();

        protocolManager.addPacketListener(this.entityEquipListener);
        protocolManager.addPacketListener(this.windowItemsListener);
        protocolManager.addPacketListener(this.setSlotListener);
    }

    public void unload() {
        if (this.windowItemsListener != null)
            ProtocolLibrary.getProtocolManager().removePacketListener(this.windowItemsListener);
        if (this.entityEquipListener != null)
            ProtocolLibrary.getProtocolManager().removePacketListener(this.entityEquipListener);
        if (this.setSlotListener != null)
            ProtocolLibrary.getProtocolManager().removePacketListener(this.setSlotListener);
    }

    public void loadEntityEquipListener(CrankedCore plugin) {
        this.entityEquipListener = new PacketAdapter(plugin, ListenerPriority.LOW, PacketType.Play.Server.ENTITY_EQUIPMENT) {
            public void onPacketSending(PacketEvent event) {
                PacketContainer packet = event.getPacket();

                ItemStack item = packet.getItemModifier().read(0);
                ItemStack helmet = getItem(item);

                if (helmet == null) return;

                packet.getItemModifier().write(0, helmet);
            }
        };
    }

    public void loadWindowItemsListener(CrankedCore plugin) {
        this.windowItemsListener = new PacketAdapter(plugin, ListenerPriority.LOW, PacketType.Play.Server.WINDOW_ITEMS) {
            public void onPacketSending(PacketEvent event) {

                Player observingPlayer = event.getPlayer();
                int slot = event.getPacket().getIntegers().read(0);

                if (slot != ((CraftPlayer) observingPlayer).getHandle().defaultContainer.windowId) {
                    return;
                }

                ItemStack star;
                ItemStack[] items = event.getPacket().getItemArrayModifier().read(0);

                if (items != null && items.length >= 4 && !observingPlayer.getGameMode().equals(GameMode.CREATIVE) && (star = HelmetSkinManager.this.getItem(items[5])) != null) {
                    items[5] = star;
                    event.getPacket().getItemArrayModifier().write(0, items);
                }
            }
        };
    }

    public void loadSetSlotListener(CrankedCore plugin) {
        this.setSlotListener = new PacketAdapter(plugin, ListenerPriority.LOW, PacketType.Play.Server.SET_SLOT) {
            public void onPacketSending(PacketEvent event) {
                Player observingPlayer = event.getPlayer();
                PacketContainer packet = event.getPacket();
                int windowId = packet.getIntegers().read(0);
                int slot2 = packet.getIntegers().read(1);
                Container contain = ((CraftPlayer) observingPlayer).getHandle().defaultContainer;

                if (contain == null || contain.windowId != windowId || observingPlayer.getGameMode().equals(GameMode.CREATIVE)) {
                    return;
                }

                ItemStack starItem;
                ItemStack helmet = packet.getItemModifier().read(0);

                if (slot2 == 5 && (starItem = HelmetSkinManager.this.getItem(helmet)) != null) {
                    packet.getItemModifier().write(0, starItem);
                }
            }
        };
    }

    public ItemStack getItem(ItemStack item) {
        if (StarItemsAPI.itemHasStarItemEquipped(item)) {
            StarItem starItem = StarItemsAPI.getEquippedStarItem(item);

            if (starItem == null) return null;

            return copyItemStackNewStarItem(item.clone(), starItem);
        }

        if (CrankedMasksAPI.itemHasMaskEquipped(item)) {
            List<Mask> masks = CrankedMasksAPI.getMasksOnItem(item);

            if (masks == null) return null;

            return copyItemStackNewSkull(item.clone(), masks);

        }

        return null;
    }

    public static ItemStack copyItemStackNewSkull(ItemStack itemStack, List<Mask> masks) {
        double durability = itemStack.getDurability();
        double maxDurability = itemStack.getType().getMaxDurability();
        double durabilityLeft = maxDurability - durability;
        double percent = durabilityLeft / maxDurability * 100.0;

        itemStack.setType(Material.SKULL_ITEM);
        itemStack.setDurability((short) 3);

        SkullMeta skullMeta = (SkullMeta) itemStack.getItemMeta();
        GameProfile profile = new GameProfile(UUID.randomUUID(), null);
        String texture = masks.size() == 1 ? masks.get(0).getTexture() : "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjM4YzUzZTY2ZjI4Y2YyYzdmYjE1MjNjOWU1ZGUxYWUwY2Y0ZDdhMWZhZjU1M2U3NTI0OTRhOGQ2ZDJlMzIifX19";
        profile.getProperties().put("textures", new Property("textures", texture));
        Field profileField = null;
        try {
            profileField = skullMeta.getClass().getDeclaredField("profile");
        } catch (NoSuchFieldException|SecurityException e) {
            e.printStackTrace();
        }
        assert profileField != null;
        profileField.setAccessible(true);
        try {
            profileField.set(skullMeta, profile);
        } catch (IllegalArgumentException|IllegalAccessException e) {
            e.printStackTrace();
        }

        if (!skullMeta.hasDisplayName()) {
            String multiMaskNames = masks.stream().map(Mask::getDisplayName).collect(Collectors.joining("&f&l, "));
            skullMeta.setDisplayName(CC.translate("&f&lMulti-Mask (" + multiMaskNames + "&f&l)"));
        }

        List<String> lore = skullMeta.hasLore() ? skullMeta.getLore() : Lists.newArrayList();
        lore.add(CC.Gray + "Durability: " + (int)durabilityLeft + " / " + (int)maxDurability + " (" + NumberUtils.formatMoney(percent) + "%)");
        skullMeta.setLore(lore);

        itemStack.setItemMeta(skullMeta);
        return itemStack;
    }


    public static ItemStack copyItemStackNewStarItem(ItemStack itemStack, StarItem starItem) {
        double durability = itemStack.getDurability();
        double maxDurability = itemStack.getType().getMaxDurability();
        double durabilityLeft = maxDurability - durability;
        double percent = durabilityLeft / maxDurability * 100.0;

        ItemMeta itemMeta = itemStack.getItemMeta();

        List<String> lore = itemMeta.hasLore() ? itemMeta.getLore() : Lists.newArrayList();
        lore.add(CC.Gray + "Durability: " + (int)durabilityLeft + " / " + (int)maxDurability + " (" + Math.round(percent) + "%)");
        itemMeta.setLore(lore);

        Material material = starItem.getVisualMaterial();
        short data = starItem.getData();
        itemStack.setType(material);
        itemStack.setDurability(data);

        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
}
