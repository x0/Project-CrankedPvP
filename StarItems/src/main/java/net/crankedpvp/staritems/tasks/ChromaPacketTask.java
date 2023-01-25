package net.crankedpvp.staritems.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.Chroma;
import net.minecraft.server.v1_8_R3.DataWatcher;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityMetadata;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.Map;

public class ChromaPacketTask extends BukkitRunnable {

    public static Map<Player, ItemStack> playersWithChromaEquipped = new HashMap<>();
    private static final Chroma CHROMA = (Chroma) StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("chroma");


    private final StarItemsPlugin plugin;
    public ChromaPacketTask(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for(Map.Entry<Player, ItemStack> playerItemStackEntry : playersWithChromaEquipped.entrySet()) {

            Player player = playerItemStackEntry.getKey();
            ItemStack itemStack = player.getInventory().getHelmet();
            if(itemStack == null || StarItemsAPI.getEquippedStarItem(itemStack) != CHROMA) {
                playersWithChromaEquipped.remove(player);
                continue;
            }

            playPacket(player);
        }
    }


    public static void playPacket(Player player) {
        ItemStack itemStack = player.getInventory().getHelmet();
        ItemStack oldItem = playersWithChromaEquipped.get(player);
        ItemStack helmet = new ItemStack(Material.STAINED_GLASS, 1, RainbowArmorTask.currentStainedGlassPaneShort);
        double durability = itemStack.getDurability();
        double maxDurability = itemStack.getType().getMaxDurability();
        double durabilityLeft = maxDurability - durability;
        double percent = durabilityLeft / maxDurability * 100.0;
        ItemBuilder itemBuilder = new ItemBuilder(helmet).setLore(oldItem.getItemMeta().getLore()).addLoreLine(CC.Gray + "Durability: " + (int)durabilityLeft + " / " + (int)maxDurability + " (" + Math.round(percent) + "%)").setName(oldItem.getItemMeta().getDisplayName()).addEnchantments(oldItem.getEnchantments()).colorize();
        PacketPlayOutEntityEquipment packet = new PacketPlayOutEntityEquipment(player.getEntityId(), 4, CraftItemStack.asNMSCopy(itemBuilder.build()).cloneItemStack());
        PacketPlayOutEntityEquipment packet2 = new PacketPlayOutEntityEquipment(player.getEntityId(), 3, CraftItemStack.asNMSCopy(itemBuilder.build()).cloneItemStack());
        ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet2);
        for (Player p : Bukkit.getOnlinePlayers()) {
            ((CraftPlayer) p).getHandle().playerConnection.sendPacket(packet);
        }
    }






}
