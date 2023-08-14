package net.crankedpvp.adminweapons.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.struct.config.ConfigManager;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.HookUtils;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class HookListener implements Listener {

    private final ConfigManager configManager;

    public HookListener(AdminWeaponsPlugin plugin) {
        this.configManager = plugin.getConfigManager();
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void hookDamageListener(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || !(event.getEntity() instanceof Player)) return;
        if(event.getDamager() == null || !(event.getDamager() instanceof Player)) return;

        Player attacker = ((Player) event.getDamager());
        ItemStack itemStack = attacker.getItemInHand();
        if(itemStack == null || !itemStack.getType().name().endsWith("_HOE")) return;
        NBTItem nbtItem = new NBTItem(attacker.getItemInHand());
        if(!nbtItem.hasNBTData()) return;
        if(!nbtItem.hasKey(HookUtils.NBT_KEY)) return;
        if(nbtItem.getString(HookUtils.NBT_KEY).equals(HookUtils.NBT_STRING)) {
            CrankedUtils.instance.getDamageHandler().increaseDamage(this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS).getInt("hook.damage-buff"), event, "Base Hook Damage");
        }
    }

    @EventHandler
    public void makeSharpVI(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || !(event.getEntity() instanceof Player)) return;
        if(event.getDamager() == null || !(event.getDamager() instanceof Player)) return;

        Player attacker = ((Player) event.getDamager());
        ItemStack itemStack = attacker.getItemInHand();
        if(itemStack == null || !itemStack.getType().name().endsWith("_HOE")) return;
        NBTItem nbtItem = new NBTItem(attacker.getItemInHand());
        if(!nbtItem.hasNBTData()) return;
        if(!nbtItem.hasKey(HookUtils.NBT_KEY)) return;
        if(nbtItem.getString(HookUtils.NBT_KEY).equals(HookUtils.NBT_STRING)) {
           if (itemStack.getItemMeta().hasEnchant(Enchantment.DAMAGE_ALL)) {
               if (itemStack.getEnchantments().get(Enchantment.DAMAGE_ALL) < 6) {
                   ItemStack sharp6hook = itemStack.clone();
                   sharp6hook.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 6);
                   attacker.setItemInHand(sharp6hook);
                   attacker.updateInventory();
               }
           }
        }
    }
}
