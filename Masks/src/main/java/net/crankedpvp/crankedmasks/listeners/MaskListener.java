package net.crankedpvp.crankedmasks.listeners;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.events.MaskedItemEquipEvent;
import net.crankedpvp.crankedmasks.struct.MaskType;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class MaskListener implements Listener {

    public MaskListener() {
        ProtocolLibrary.getProtocolManager().addPacketListener(
                new PacketAdapter(CrankedMasks.getInstance(), PacketType.Play.Server.ENTITY_EQUIPMENT) {
                    @Override
                    public void onPacketSending(PacketEvent event) {
                        //Equipment showing for other players
                        if (event.getPacketType() == PacketType.Play.Server.ENTITY_EQUIPMENT) {
                            PacketContainer packet = event.getPacket();

                            ItemStack item = packet.getItemModifier().read(0);

                            if (!CrankedMasksAPI.itemHasMaskEquipped(item))
                                return;

                            MaskType type = CrankedMasksAPI.getMaskOnItem(item);
                            item = SkullUtils.getSkull(type.getTexture());
                            packet.getItemModifier().write(0, item);

                        }
                    }
                }
        );
    }

    @EventHandler
    public void onRemoveMask(InventoryClickEvent e) {
        ItemStack clicked = e.getCurrentItem();
        ItemStack cursor = e.getCursor();
        if(!CrankedMasksAPI.itemHasMaskEquipped(clicked))
            return;
        if(cursor != null)
            return;
        MaskType type = CrankedMasksAPI.getMaskTypeFromItem(clicked);
        if(type == null)
            return;
        e.setCursor(type.getItem());
        e.setCurrentItem(type.remove(clicked));

    }

    @EventHandler
    public void onMaskEquip(ArmorEquipEvent e) {
        if(e.getOldArmorPiece() != null && e.getOldArmorPiece().getType().name().endsWith("_HELMET")) {
            if(CrankedMasksAPI.itemHasMaskEquipped(e.getOldArmorPiece())) {
                MaskType type = CrankedMasksAPI.getMaskOnItem(e.getOldArmorPiece());
                if(type != null)
                    type.getMask().onUnequip(e.getPlayer());
            }
        }
        if(e.getNewArmorPiece() != null && e.getNewArmorPiece().getType().name().endsWith("_HELMET")) {
            if(CrankedMasksAPI.itemHasMaskEquipped(e.getNewArmorPiece())) {
                MaskType type = CrankedMasksAPI.getMaskOnItem(e.getNewArmorPiece());
                if(type != null) {
                    MaskedItemEquipEvent event = new MaskedItemEquipEvent(e.getPlayer(), type, e);
                    Bukkit.getPluginManager().callEvent(event);
                    if(!event.isCancelled()) 
                        type.getMask().onEquip(e.getPlayer());
                }
            }
        }
    }
}
