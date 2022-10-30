package net.crankedpvp.staritems.struct;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.google.common.collect.Lists;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.minecraft.server.v1_8_R3.Container;
import net.minecraft.server.v1_8_R3.EntityHuman;
import org.bukkit.GameMode;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class StarItemSkinManager {

    private PacketAdapter entityEquipListener;
    private PacketAdapter windowItemsListener;
    private PacketAdapter setSlotListener;

    public void load(StarItemsPlugin plugin) {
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

    public void loadEntityEquipListener(StarItemsPlugin plugin) {
        this.entityEquipListener = new PacketAdapter(plugin, ListenerPriority.LOWEST, PacketType.Play.Server.ENTITY_EQUIPMENT) {
            public void onPacketSending(PacketEvent event) {
                ItemStack item = event.getPacket().getItemModifier().read(0);

                if (item == null) return;

                ItemStack starItem = StarItemSkinManager.this.getStarItem(item);

                if (starItem == null) return;

                Player observingPlayer = event.getPlayer();
                Integer entityId = null;

                if (observingPlayer.getGameMode() == GameMode.CREATIVE) {
                    entityId = event.getPacket().getIntegers().read(0);
                    if (observingPlayer.getEntityId() == entityId) return;
                }

                if (entityId == null) {
                    entityId = event.getPacket().getIntegers().read(0);
                }

                List<Entity> entitiesInWorld = observingPlayer.getWorld().getEntities();

                if (entityId > entitiesInWorld.size()) return;

                net.minecraft.server.v1_8_R3.Entity entity = (net.minecraft.server.v1_8_R3.Entity) entitiesInWorld.get(entityId);

                if (entity == null) return;
                if (!(entity instanceof EntityHuman)) return;

                event.getPacket().getItemModifier().write(0, starItem);
            }
        };
    }

    public void loadWindowItemsListener(StarItemsPlugin plugin) {
        this.windowItemsListener = new PacketAdapter(plugin, ListenerPriority.LOWEST, PacketType.Play.Server.WINDOW_ITEMS) {
            public void onPacketSending(PacketEvent event) {

                Player observingPlayer = event.getPlayer();
                int slot = event.getPacket().getIntegers().read(0);

                if (slot != ((CraftPlayer) observingPlayer).getHandle().defaultContainer.windowId) {
                    return;
                }

                ItemStack star;
                ItemStack[] items = event.getPacket().getItemArrayModifier().read(0);

                if (items != null && items.length >= 4 && !observingPlayer.getGameMode().equals(GameMode.CREATIVE) && (star = StarItemSkinManager.this.getStarItem(items[5])) != null) {
                    items[5] = star;
                    event.getPacket().getItemArrayModifier().write(0, items);
                }
            }
        };
    }

    public void loadSetSlotListener(StarItemsPlugin plugin) {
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

                ItemStack starItem;
                ItemStack helmet = packet.getItemModifier().read(0);

                if (slot2 == 5 && (starItem = StarItemSkinManager.this.getStarItem(helmet)) != null) {
                    packet.getItemModifier().write(0, starItem);
                }
            }
        };
    }

    public ItemStack getStarItem(ItemStack item) {
        if (!StarItemsAPI.itemHasStarItemEquipped(item)) return null;

        StarItem starItem = StarItemsAPI.getEquippedStarItem(item);

        if (starItem == null) return null;

        return copyItemStackNewSkull(item.clone(), starItem);
    }

    public static ItemStack copyItemStackNewSkull(ItemStack itemStack, StarItem starItem) {
        double durability = itemStack.getDurability();
        double maxDurability = itemStack.getType().getMaxDurability();
        double durabilityLeft = maxDurability - durability;
        double percent = durabilityLeft / maxDurability * 100.0;

        itemStack.setType(starItem.getMaterial());
        itemStack.setDurability(starItem.getData());

        ItemMeta itemMeta = itemStack.getItemMeta();

        List<String> lore = itemMeta.hasLore() ? itemMeta.getLore() : Lists.newArrayList();
        lore.add(CC.Gray + "Durability: " + (int)durabilityLeft + " / " + (int)maxDurability + " (" + NumberUtils.formatMoney(percent) + "%)");
        itemMeta.setLore(lore);

        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
}
