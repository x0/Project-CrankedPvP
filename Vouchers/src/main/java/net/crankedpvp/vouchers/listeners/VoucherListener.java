package net.crankedpvp.vouchers.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.vouchers.VouchersPlugin;
import net.crankedpvp.vouchers.struct.Voucher;
import net.crankedpvp.vouchers.struct.VoucherRegister;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class VoucherListener implements Listener {

    private final VouchersPlugin plugin;
    public VoucherListener(VouchersPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if(event.getAction() == null) return;
        if(event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) return;
        if(event.getItem() == null) return;

        ItemStack itemStack = event.getItem();
        if(!VoucherRegister.isVoucher(itemStack)) return;

        event.setCancelled(true);
        NBTItem nbtItem = new NBTItem(itemStack);
        Voucher voucher = this.plugin.getVoucherRegister().getVoucher(nbtItem.getString("voucherType"));

        Player player = event.getPlayer();
        for(String permission : voucher.getBlockedPermissions()) {
            if(player.hasPermission(permission)) {
                player.sendMessage(CC.translate("&cYou cannot redeem this due to your current permission set"));
                return;
            }
        }

        int amount = itemStack.getAmount();
        if (amount <= 1) {
            event.getPlayer().setItemInHand(null);
        } else {
            itemStack.setAmount(amount - 1);
            event.getPlayer().setItemInHand(itemStack);
        }

        voucher.getExecuteCommands().forEach(command -> plugin.getServer().dispatchCommand(plugin.getServer().getConsoleSender(), command.replace("%player%", event.getPlayer().getName())));
        voucher.getMessages().forEach(message -> player.sendMessage(CC.translate(message)));
    }


}
