package net.crankedpvp.staritems.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.FounderStar;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FounderStarPacketTask extends BukkitRunnable {

    public static List<Pair<Material, Short>> materials = Arrays.asList(
            new Pair<>(Material.GOLD_PLATE, (short)0),
            new Pair<>(Material.STAINED_GLASS, (short)14),
            new Pair<>(Material.JACK_O_LANTERN, (short)0),
            new Pair<>(Material.ICE, (short)0),
            new Pair<>(Material.TNT, (short)0)
    );
    public static int index = 0;


    public static Map<Player, ItemStack> playersWithFounderStarEquipped = new HashMap<>();
    private static final FounderStar FOUNDER_STAR = (FounderStar) StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("founderstar");


    private final StarItemsPlugin plugin;
    public FounderStarPacketTask(StarItemsPlugin plugin) {
        this.plugin = plugin;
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
            index++;
            if(index >= materials.size()) index = 0;
        }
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
