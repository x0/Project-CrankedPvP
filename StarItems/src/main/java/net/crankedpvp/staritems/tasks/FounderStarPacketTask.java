package net.crankedpvp.staritems.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.FounderStar;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class FounderStarPacketTask extends BukkitRunnable {

    public static List<Pair<Material, Short>> materials = new ArrayList<>();
    public static int index = 0;


    public static Map<Player, ItemStack> playersWithFounderStarEquipped = new HashMap<>();
    private static final FounderStar FOUNDER_STAR = (FounderStar) StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("founderstar");


    private final StarItemsPlugin plugin;
    public FounderStarPacketTask(StarItemsPlugin plugin) {
        this.plugin = plugin;
        for(StarItem starItem : this.plugin.getStarItemManager().getStarItems()) {
            if(starItem.getArmorType() != ArmorType.HELMET) continue;
            materials.add(new Pair<>(starItem.getVisualMaterial(), starItem.getData()));
        }
    }

    @Override
    public void run() {
        for(Map.Entry<Player, ItemStack> playerItemStackEntry : playersWithFounderStarEquipped.entrySet()) {

            Player player = playerItemStackEntry.getKey();
            ItemStack itemStack = player.getInventory().getHelmet();
            if(itemStack == null || StarItemsAPI.getEquippedStarItem(itemStack) != FOUNDER_STAR) {
                playersWithFounderStarEquipped.remove(player);
                continue;
            }

            playPacket(player);
        }
        index++;
        if(index >= materials.size()) index = 0;
    }


    public static void playPacket(Player player) {
        ItemStack itemStack = player.getInventory().getHelmet();
        ItemStack oldItem = playersWithFounderStarEquipped.get(player);
        ItemStack helmet = new ItemStack(materials.get(index).getLeft(), 1, materials.get(index).getRight());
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
