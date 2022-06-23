package net.crankedpvp.crankedmasks.listeners;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.events.MaskedItemEquipEvent;
import net.crankedpvp.crankedmasks.struct.Mask;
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

                            Mask mask = CrankedMasksAPI.getMaskOnItem(item);
                            item = SkullUtils.getSkull(mask.getTexture());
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
        Mask mask = CrankedMasksAPI.getMaskFromItem(clicked);
        if(mask == null)
            return;
        e.setCursor(mask.getItem());
        e.setCurrentItem(mask.remove(clicked));

    }

    @EventHandler
    public void onMaskEquip(ArmorEquipEvent e) {
        if(e.getOldArmorPiece() != null && e.getOldArmorPiece().getType().name().endsWith("_HELMET")) {
            if(CrankedMasksAPI.itemHasMaskEquipped(e.getOldArmorPiece())) {
                Mask mask = CrankedMasksAPI.getMaskOnItem(e.getOldArmorPiece());
                if(mask != null)
                    mask.onUnequip(e.getPlayer());
            }
        }
        if(e.getNewArmorPiece() != null && e.getNewArmorPiece().getType().name().endsWith("_HELMET")) {
            if(CrankedMasksAPI.itemHasMaskEquipped(e.getNewArmorPiece())) {
                Mask mask = CrankedMasksAPI.getMaskOnItem(e.getNewArmorPiece());
                if(mask != null) {
                    MaskedItemEquipEvent event = new MaskedItemEquipEvent(e.getPlayer(), mask, e);
                    Bukkit.getPluginManager().callEvent(event);
                    if(!event.isCancelled()) 
                        mask.onEquip(e.getPlayer());
                }
            }
        }
    }
}
