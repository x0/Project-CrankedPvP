package net.crankedpvp.events.inventories;

import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.KothFeature;
import com.golfing8.kore.object.Koth;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.deadmanschest.DeadmansChestPlugin;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.utils.item.ItemBuilder;
import net.crankedpvp.pvptop.data.FactionData;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class EventsInventory {

    private EventsPlugin plugin;

    @Getter
    private final Gui newEventsUI;

    public EventsInventory(EventsPlugin plugin) {
        this.plugin = plugin;
        this.newEventsUI = new Gui(1, "Cranked Events");
        this.newEventsUI.setDefaultClickAction(event -> event.setCancelled(true));

        this.addAndScheduleCerberusItemStack();
        this.addAndScheduleWarpKothItemStack();
        this.addAndScheduleCitadelItemStack();
        this.addAndScheduleDeadMansChestItemStack();
        this.addKothItemStack();

    }

    private void addAndScheduleDeadMansChestItemStack() {
        this.newEventsUI.setItem(1, 3, new GuiItem(DeadmansChestPlugin.getInstance().getDeadmansChestInventory().getDeadMansChestItemStack(), event -> {
            event.getWhoClicked().closeInventory();
            DeadmansChestPlugin.getInstance().getDeadmansChestInventory().getUI().open(event.getWhoClicked());
        }));
        Bukkit.getScheduler().runTaskTimer(plugin, () -> this.newEventsUI.updateItem(1, 3, new GuiItem(DeadmansChestPlugin.getInstance().getDeadmansChestInventory().getDeadMansChestItemStack(), event -> {
            event.getWhoClicked().closeInventory();
            DeadmansChestPlugin.getInstance().getDeadmansChestInventory().getUI().open(event.getWhoClicked());
        })), 20L, 20L);
    }

    private void addAndScheduleCitadelItemStack() {
        this.newEventsUI.setItem(1, 5, new GuiItem(EventsPlugin.getInstance().getCitadelInventory().getCitadelItemStack(), event -> {
            event.getWhoClicked().closeInventory();
            EventsPlugin.getInstance().getCitadelInventory().getUI().open(event.getWhoClicked());
        }));
        Bukkit.getScheduler().runTaskTimer(plugin, () -> this.newEventsUI.updateItem(1, 5, new GuiItem(EventsPlugin.getInstance().getCitadelInventory().getCitadelItemStack(), event -> {
            event.getWhoClicked().closeInventory();
            EventsPlugin.getInstance().getCitadelInventory().getUI().open(event.getWhoClicked());
        })), 20L, 20L);
    }

    private void addAndScheduleWarpKothItemStack() {
        this.newEventsUI.setItem(1, 1, new GuiItem(EventsPlugin.getInstance().getWarpKothInventory().getWarpKothItemstack(), event -> {
            event.getWhoClicked().closeInventory();
            EventsPlugin.getInstance().getWarpKothInventory().getUI().open(event.getWhoClicked());
        }));
        Bukkit.getScheduler().runTaskTimer(plugin, () -> this.newEventsUI.updateItem(1, 1, new GuiItem(EventsPlugin.getInstance().getWarpKothInventory().getWarpKothItemstack(), event -> {
            event.getWhoClicked().closeInventory();
            EventsPlugin.getInstance().getWarpKothInventory().getUI().open(event.getWhoClicked());
        })), 20L, 20L);
    }

    private void addAndScheduleCerberusItemStack() {
        this.newEventsUI.setItem(1, 7, new GuiItem(EventsPlugin.getInstance().getCerberusInventory().getCerberusItemStack(), event -> {
            event.getWhoClicked().closeInventory();
            EventsPlugin.getInstance().getCerberusInventory().getUI().open(event.getWhoClicked());
        }));
        Bukkit.getScheduler().runTaskTimer(plugin, () -> this.newEventsUI.updateItem(1, 7, new GuiItem(EventsPlugin.getInstance().getCerberusInventory().getCerberusItemStack(), event -> {
            event.getWhoClicked().closeInventory();
            EventsPlugin.getInstance().getCerberusInventory().getUI().open(event.getWhoClicked());
        })), 20L, 20L);
    }

    private void addKothItemStack() {
        this.newEventsUI.setItem(1, 9, new GuiItem(this.buildKothItemStack(), event -> {
            event.getWhoClicked().closeInventory();
            if(event.getWhoClicked() instanceof Player) {
                ((Player)event.getWhoClicked()).performCommand("koth gui");
            }
        }));
    }

    public void updateKothItem() {
        this.newEventsUI.updateItem(1, 9, new GuiItem(this.buildKothItemStack(), event -> {
            event.getWhoClicked().closeInventory();
            if(event.getWhoClicked() instanceof Player) {
                ((Player)event.getWhoClicked()).performCommand("koth gui");
            }
        }));
    }

    private ItemStack buildKothItemStack() {
        return new ItemBuilder(Material.WOOL, 1, DyeColor.RED.getWoolData(), "&c&lKing of the Hill",
                "&fCapture a zone for a certain amount of",
                "&ftime without leaving the zone to become",
                "&fthe King of the Hill with your team.",
                "",
                "&cInformation:",
                " &f• First player on the &cZone &fis the Capper",
                " &f• Capper leaving the Zone &cresets &fprogress",
                " &f• Multiple &cKOTH &flocations.",
                "",
                "&cRewards:",
                " &f• 1x KOTH Lootbag",
                " &f• 1x Random KOTH Piece",
                " &f• 1x Gain &c+" + FactionData.Points.KOTH_CAPTURE.getPoints() + " &fFaction Points",
                "",
                "&cKoth Event",
                " &f• Status: " + getKothIsActive(),
                " &f• Koth Schedule: &cEvery 2 Hours"
        ).colorize().build();
    }

    private String getKothIsActive() {
        for(Koth koth : FactionsKore.get().getFeature(KothFeature.class).getKoths()) {
            if(koth.isActive()) return "&a&lACTIVE &7(" + koth.getName() + "&7)";
        }
        return "&c&lINACTIVE";
    }

}
