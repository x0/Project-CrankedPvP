package net.crankedpvp.staritems.tasks;

import com.google.common.collect.Lists;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.Chroma;
import net.crankedpvp.staritems.struct.Rotating;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChromaPacketTask extends BukkitRunnable {

    public static Map<Player, ItemStack> playersWithChromaEquipped = new HashMap<>();
    private static final Chroma CHROMA = (Chroma) StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("chroma");
    private int index = 0;
    private int currentColor = 0;


    private final StarItemsPlugin plugin;
    public ChromaPacketTask(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        if(index >= ((Rotating) CHROMA).getMaterials().size() -1) index = 0;
        index++;
        Pair<Material, Short> materialShortPair = ((Rotating)CHROMA).getMaterials().get(index);
        for(Map.Entry<Player, ItemStack> playerItemStackEntry : playersWithChromaEquipped.entrySet()) {

            Player player = playerItemStackEntry.getKey();
            ItemStack itemStack = player.getInventory().getHelmet();
            if(itemStack == null || StarItemsAPI.getEquippedStarItem(itemStack) != CHROMA) {
                playersWithChromaEquipped.remove(player);
                continue;
            }
            ItemStack playersHelmet = playerItemStackEntry.getValue();
            ItemStack helmet = new ItemStack(materialShortPair.getLeft(), 1, materialShortPair.getRight());
            double durability = itemStack.getDurability();
            double maxDurability = itemStack.getType().getMaxDurability();
            double durabilityLeft = maxDurability - durability;
            double percent = durabilityLeft / maxDurability * 100.0;
            ItemBuilder itemBuilder = new ItemBuilder(helmet).setLore(playersHelmet.getItemMeta().getLore()).addLoreLine(CC.Gray + "Durability: " + (int)durabilityLeft + " / " + (int)maxDurability + " (" + Math.round(percent) + "%)").setName(playersHelmet.getItemMeta().getDisplayName()).addEnchantments(playersHelmet.getEnchantments()).colorize();
            PacketPlayOutEntityEquipment packet = new PacketPlayOutEntityEquipment(player.getEntityId(), 4, CraftItemStack.asNMSCopy(itemBuilder.build()).cloneItemStack());
            PacketPlayOutEntityEquipment packet2 = new PacketPlayOutEntityEquipment(player.getEntityId(), 3, CraftItemStack.asNMSCopy(itemBuilder.build()).cloneItemStack());
            ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet2);
            for (Player p : Bukkit.getOnlinePlayers()) {
                ((CraftPlayer) p).getHandle().playerConnection.sendPacket(packet);
            }
        }
    }

    private ItemStack copyItemStack(ItemStack itemStack, Material material, short data) {
        double durability = itemStack.getDurability();
        double maxDurability = itemStack.getType().getMaxDurability();
        double durabilityLeft = maxDurability - durability;
        double percent = durabilityLeft / maxDurability * 100.0;

        ItemMeta itemMeta = itemStack.getItemMeta();
        List<String> lore = itemMeta.hasLore() ? itemMeta.getLore() : Lists.newArrayList();
        lore.add(CC.Gray + "Durability: " + (int)durabilityLeft + " / " + (int)maxDurability + " (" + Math.round(percent) + "%)");
        itemMeta.setLore(lore);

        itemStack.setType(material);
        itemStack.setDurability(data);

        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
}
