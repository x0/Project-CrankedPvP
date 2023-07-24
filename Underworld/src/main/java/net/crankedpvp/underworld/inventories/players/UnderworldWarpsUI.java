package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.entity.Player;

import static net.crankedpvp.crankedutils.utils.GuiUtil.createFillerItem;

public class UnderworldWarpsUI {

    @Getter
    private final Gui underworldInventory;

    public UnderworldWarpsUI() {
        this.underworldInventory = setupGui("Cranked Underworld Warps");
        this.underworldInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.underworldInventory.setItem(2, 3, this.getGuiItem(WaveSpawnerTier.TIER_I));
        this.underworldInventory.setItem(2, 5, this.getGuiItem(WaveSpawnerTier.TIER_II));
        this.underworldInventory.setItem(2, 7, this.getGuiItem(WaveSpawnerTier.TIER_III));
        this.underworldInventory.setItem(3, 4, this.getGuiItem(WaveSpawnerTier.TIER_IV));
        this.underworldInventory.setItem(3, 6, this.getGuiItem(WaveSpawnerTier.TIER_V));
        this.underworldInventory.setItem(4, 5, this.getGuiItem(WaveSpawnerTier.TIER_VI));
    }

    private GuiItem getGuiItem(WaveSpawnerTier tier) {
        return new GuiItem(new ItemBuilder(tier.getMaterial())
                .setName(tier.getColor() + tier.getFormatedName() + " &7Warp")
                .setLore(
                        "&7Click this to warp to the " + tier.getFormatedName() + " area",
                        "&7Each area of the map has a different tier of mob"
                )
                .colorize()
                .build(), event -> {
            UnderworldPlayer underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate((Player) event.getWhoClicked());
            underworldPlayer.warpToTheUnderworld(UnderworldPlugin.UNDERWORLD_SPAWN_LOCATIONS.get(tier.ordinal()));
        });
    }

    public static Gui setupGui(String title) {
        Gui gui = new Gui(5, title);
        gui.getFiller().fillBorder(new GuiItem(createFillerItem()));
        return gui;
    }
}
