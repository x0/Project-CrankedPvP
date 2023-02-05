package net.crankedpvp.crankedpets.listeners;


import net.crankedpvp.arcade.ArcadeAPI;
import net.crankedpvp.crankedpets.CollarAPI;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PlayerDeathListener implements Listener {

    private final CrankedPets plugin;
    private final List<String> disabledWorlds = new ArrayList<>();
    public PlayerDeathListener(CrankedPets plugin) {
        this.plugin = plugin;
        disabledWorlds.add("world_nether");
        disabledWorlds.add("world_duels");
        disabledWorlds.add(ArcadeAPI.WORLD_NAME);
    }


    @EventHandler(priority = EventPriority.LOWEST)
    public void playerDeathListener(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        if (disabledWorlds.contains(event.getEntity().getWorld().getName())) return;
        final Player victim = event.getEntity();
        List<ItemStack> collaredPets = new ArrayList<>(event.getDrops())
                .stream()
                .filter(CollarAPI::hasPetCollar)
                .collect(Collectors.toList());
        if(collaredPets.isEmpty()) return;
        event.getDrops().removeAll(collaredPets);
        List<ItemStack> finalCollaredPets = collaredPets.stream().map(CollarAPI::removePetCollarFromItem).collect(Collectors.toList());

        Bukkit.getScheduler().runTaskLater(plugin, () -> finalCollaredPets.forEach(itemStack -> {
            victim.getInventory().addItem(itemStack);
            victim.sendMessage(CC.translate("&a&l+ &6&l*COLLAR* PROTECTION &8➥ " + itemStack.getItemMeta().getDisplayName()));
        }), 1L);
    }


}
