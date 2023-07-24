package net.crankedpvp.grindingsword.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.grindingsword.GrindingSwordPlugin;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

@Getter
@AllArgsConstructor
public abstract class Enchant implements Listener {

    private final String id;
    private final int maxLevel;
    private final Material guiMaterial;
    private final String guiName;
    private final String[] guiLore;
    private final int guiPosition;
    private final int[] prices;

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player && event.getEntity() instanceof LivingEntity) {
            if(!event.getEntity().getType().isSpawnable()) return;
            ItemStack itemStack = ((Player) event.getDamager()).getItemInHand();
            NBTItem nbtItem = new NBTItem(itemStack);
            if (nbtItem.hasKey("crankedCustomItem") && nbtItem.getString("crankedCustomItem").equalsIgnoreCase("grindingSword")) {
                event.setDamage(((LivingEntity) event.getEntity()).getHealth());
                event.getEntity().setVelocity(new Vector());
                if(nbtItem.getCompound("grindingSwordEnchants").getInteger(getId()) > 0) {
                    runEntityDamageEvent(event);
                }
                GrindingSwordPlugin.getInstance().getServer().getScheduler().runTaskLater(GrindingSwordPlugin.getInstance(), () -> event.getEntity().setVelocity(new Vector()), 1L);
            }
        }
    }

    @EventHandler
    public void onDeath(EntityDeathEvent event) {
        if (event.getEntity().getKiller() != null && event.getEntity() != null) {
            if(!event.getEntity().getType().isSpawnable()) return;
            ItemStack itemStack = event.getEntity().getKiller().getItemInHand();
            NBTItem nbtItem = new NBTItem(itemStack);
            if (nbtItem.hasKey("crankedCustomItem") && nbtItem.getString("crankedCustomItem").equalsIgnoreCase("grindingSword")) {
                event.setDroppedExp(event.getDroppedExp() * 2);
            }
        }
    }
    protected abstract void runEntityDamageEvent(EntityDamageByEntityEvent event);

}
