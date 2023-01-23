package net.crankedpvp.staritems.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.Bonanza;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BonanzaPacketTask extends BukkitRunnable {


    public static Map<Player, ItemStack> playersWithCplateEquipped = new HashMap<>();
    private static final Bonanza BONANZA = (Bonanza) StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("bonanza");


    private final StarItemsPlugin plugin;
    public BonanzaPacketTask(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for(Map.Entry<Player, ItemStack> playerItemStackEntry : playersWithCplateEquipped.entrySet()) {

            Player player = playerItemStackEntry.getKey();
            ItemStack itemStack = player.getInventory().getChestplate();
            if(itemStack == null || StarItemsAPI.getEquippedStarItem(itemStack) != BONANZA) {
                playersWithCplateEquipped.remove(player);
                continue;
            }

            playPacket(player);
        }
    }

    public static void playPacket(Player player) {
        ItemStack oldItem = playersWithCplateEquipped.get(player);
        ItemStack itemStack = player.getInventory().getChestplate();
        ItemBuilder itemBuilder = new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherArmorColor(RainbowArmorTask.currentColor);
        ItemStack chestplate = itemBuilder.build();

        double durability = itemStack.getDurability();
        double maxDurability = itemStack.getType().getMaxDurability();
        double durabilityLeft = maxDurability - durability;
        double percent = durabilityLeft / maxDurability * 100.0;
        ItemBuilder itemBuilder2 = new ItemBuilder(chestplate).setLore(oldItem.getItemMeta().getLore()).addLoreLine(CC.Gray + "Durability: " + (int)durabilityLeft + " / " + (int)maxDurability + " (" + Math.round(percent) + "%)").setName(oldItem.getItemMeta().getDisplayName()).addEnchantments(oldItem.getEnchantments()).colorize();
        PacketPlayOutEntityEquipment packet = new PacketPlayOutEntityEquipment(player.getEntityId(), 3, CraftItemStack.asNMSCopy(itemBuilder2.build()).cloneItemStack());
        PacketPlayOutEntityEquipment packet2 = new PacketPlayOutEntityEquipment(player.getEntityId(), 2, CraftItemStack.asNMSCopy(itemBuilder2.build()).cloneItemStack());
        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet2);
        List<Player> playerList = new ArrayList<>(Bukkit.getOnlinePlayers());
        playerList.remove(player);
        for (Player p : playerList) {
            ((CraftPlayer) p).getHandle().playerConnection.sendPacket(packet);
        }
    }
}
