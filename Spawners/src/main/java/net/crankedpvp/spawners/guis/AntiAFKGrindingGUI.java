package net.crankedpvp.spawners.guis;


import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.spawners.SpawnerPlugin;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Random;
import java.util.UUID;

@Getter
public class AntiAFKGrindingGUI {
    private final PaginatedGui antiAfkGrindingGui;
    private final SpawnerPlugin crankedSpawners;
    private final Player player;

    public AntiAFKGrindingGUI(Player player) {
        this.crankedSpawners = SpawnerPlugin.getInstance();
        this.antiAfkGrindingGui = new PaginatedGui(1, 1, CC.translate("&8Anti AFK Grinding Verification"));
        this.player = player;
        UUID uuid = player.getUniqueId();
        if (!crankedSpawners.getWaitingForAfkGrindingVerification().contains(uuid)) {
            crankedSpawners.getWaitingForAfkGrindingVerification().add(uuid);
        }


        this.antiAfkGrindingGui.setDefaultClickAction(event -> event.setCancelled(true));
        Random random = new Random();
        int randomInt = random.nextInt(9) + 1;
        this.antiAfkGrindingGui.setItem(1, randomInt, new GuiItem(new ItemBuilder(Material.NETHER_STAR, CC.translate("&a&lVerify!")).addLoreLine(CC.translate("&7Click here to verify you are not afk grinding!")).build(), event -> {
            crankedSpawners.getAfkGrinders().put(uuid, 1);
            crankedSpawners.getWaitingForAfkGrindingVerification().remove(uuid);
            player.sendMessage(CC.translate("&a&l(!)&a You have completed the anti afk grinding captcha! You can now enjoy grinding again."));
            player.playSound(player.getLocation(), Sound.VILLAGER_YES, 50, 50);
            player.closeInventory();
        }));
    }


}
