package net.crankedpvp.crankedarmor.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public class LootboxListener implements Listener {

    private final CrankedArmor plugin;
    public LootboxListener(CrankedArmor plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void armorLootboxInteract(PlayerInteractEvent event) {
        if(event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if(event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) return;
        if(event.getPlayer() == null) return;

        Player player = event.getPlayer();
        ItemStack itemStack = event.getItem();
        NBTItem nbtItem = new NBTItem(itemStack);

        if(nbtItem.hasNBTData() &&
                nbtItem.hasKey("crankedCustomItem") &&
                nbtItem.getString("crankedCustomItem").equals("armorSetLootbox") &&
                nbtItem.hasKey("armorSetLootboxType")) {

            event.setCancelled(true);

            if(!hasAvaliableSlot(event.getPlayer(), 1)) {
                event.getPlayer().sendMessage(CC.translate("&cYour inventory does not have enough open slots to open this"));
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.LAVA_POP, 1.0F, 1.0F);
                return;
            }

            int amount = itemStack.getAmount();
            if (amount <= 1) {
                event.getPlayer().setItemInHand(null);
            } else {
                itemStack.setAmount(amount - 1);
                event.getPlayer().setItemInHand(itemStack);
            }
            String armorSetType = nbtItem.getString("armorSetLootboxType");
            ArmorSet armorSet = ArmorSetRegister.getInstance().getArmorSetFromID(armorSetType);
            ItemStack randomPiece = armorSet.applyData(armorSet.getArmorSet().get(ThreadLocalRandom.current().nextInt(4)));
            player.getInventory().addItem(randomPiece);
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);

        }

    }

    private boolean hasAvaliableSlot(Player player, int amount){
        int amountOpen = 0;
        Inventory inv = player.getInventory();
        for (ItemStack item : inv.getContents()) {
            if(item == null) {
                amountOpen += 1;
            }
        }
        return amountOpen >= amount;
    }

}
