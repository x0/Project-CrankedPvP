package net.crankedpvp.crankedmasks.struct;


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
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.minecraft.server.v1_8_R3.Container;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.EntityHuman;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.lang.reflect.Field;
import java.util.List;
import java.util.UUID;

public class MaskSkinManager {

    private PacketAdapter entityEquipListener;
    private PacketAdapter windowItemsListener;
    private PacketAdapter setSlotListener;

    public void load(CrankedMasks plugin) {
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
    
    public void loadEntityEquipListener(CrankedMasks plugin) {
        this.entityEquipListener = new PacketAdapter(plugin, ListenerPriority.LOWEST, PacketType.Play.Server.ENTITY_EQUIPMENT) {
            public void onPacketSending(PacketEvent event) {
                ItemStack item = event.getPacket().getItemModifier().read(0);

                if (item == null) return;

                ItemStack maskedItem = MaskSkinManager.this.getMaskedItem(item);

                if (maskedItem == null) return;

                Player observingPlayer = event.getPlayer();
                Integer entityId = null;

                if (observingPlayer.getGameMode() == GameMode.CREATIVE) {
                    entityId = event.getPacket().getIntegers().read(0);
                    if (observingPlayer.getEntityId() == entityId) return;
                }

                if (entityId == null) {
                    entityId = event.getPacket().getIntegers().read(0);
                }

                List<org.bukkit.entity.Entity> entitiesInWorld = observingPlayer.getWorld().getEntities();

                if (entityId > entitiesInWorld.size()) return;

                Entity entity = (Entity) entitiesInWorld.get(entityId);

                if (entity == null) return;
                if (!(entity instanceof EntityHuman)) return;

                event.getPacket().getItemModifier().write(0, maskedItem);
            }
        };
    }
    
    public void loadWindowItemsListener(CrankedMasks plugin) {
        this.windowItemsListener = new PacketAdapter(plugin, ListenerPriority.LOWEST, PacketType.Play.Server.WINDOW_ITEMS) {
            public void onPacketSending(PacketEvent event) {

                Player observingPlayer = event.getPlayer();
                int slot = event.getPacket().getIntegers().read(0);

                if (slot != ((CraftPlayer) observingPlayer).getHandle().defaultContainer.windowId) {
                    return;
                }

                ItemStack masked;
                ItemStack[] items = event.getPacket().getItemArrayModifier().read(0);

                if (items != null && items.length >= 4 && !observingPlayer.getGameMode().equals(GameMode.CREATIVE) && (masked = MaskSkinManager.this.getMaskedItem(items[5])) != null) {
                    items[5] = masked;
                    event.getPacket().getItemArrayModifier().write(0, items);
                }
            }
        };
    }

    public void loadSetSlotListener(CrankedMasks plugin) {
        this.setSlotListener = new PacketAdapter(plugin, ListenerPriority.LOWEST, PacketType.Play.Server.SET_SLOT) {
            public void onPacketSending(PacketEvent event) {
                Player observingPlayer = event.getPlayer();
                PacketContainer packet = event.getPacket();
                int windowId = packet.getIntegers().read(0);
                int slot2 = packet.getIntegers().read(1);
                Container contain = ((CraftPlayer) observingPlayer).getHandle().defaultContainer;

                if (contain == null || contain.windowId != windowId || observingPlayer.getGameMode().equals(GameMode.CREATIVE)) {
                    return;
                }

                ItemStack maskItem;
                ItemStack helmet = packet.getItemModifier().read(0);

                if (slot2 == 5 && (maskItem = MaskSkinManager.this.getMaskedItem(helmet)) != null) {
                    packet.getItemModifier().write(0, maskItem);
                }
            }
        };
    }

    public ItemStack getMaskedItem(ItemStack item) {
        if (!CrankedMasksAPI.itemHasMaskEquipped(item)) return null;

        Mask mask = CrankedMasksAPI.getMaskOnItem(item);

        if (mask == null) return null;

        return copyItemStackNewSkull(item.clone(), mask);
    }

    public static ItemStack copyItemStackNewSkull(ItemStack itemStack, Mask mask) {
        double durability = itemStack.getDurability();
        double maxDurability = itemStack.getType().getMaxDurability();
        double durabilityLeft = maxDurability - durability;
        double percent = durabilityLeft / maxDurability * 100.0;

        itemStack.setType(Material.SKULL_ITEM);
        itemStack.setDurability((short) 3);

        SkullMeta skullMeta = (SkullMeta) itemStack.getItemMeta();
        GameProfile profile = new GameProfile(UUID.randomUUID(), null);
        profile.getProperties().put("textures", new Property("textures", mask.getTexture()));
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
            skullMeta.setDisplayName(mask.getDisplayName());
        }

        List<String> lore = skullMeta.hasLore() ? skullMeta.getLore() : Lists.newArrayList();
        lore.add(CC.Gray + "Durability: " + (int)durabilityLeft + " / " + (int)maxDurability + " (" + NumberUtils.formatMoney(percent) + "%)");
        skullMeta.setLore(lore);

        itemStack.setItemMeta(skullMeta);
        return itemStack;
    }
}
