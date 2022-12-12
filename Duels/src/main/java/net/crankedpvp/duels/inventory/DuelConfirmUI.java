package net.crankedpvp.duels.inventory;

import de.tr7zw.nbtapi.NBTItem;
import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.duels.struct.DuelMatch;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class DuelConfirmUI {
    private final boolean forceClose = false;
    private final List<String> settingsLore;
    private final List<Player> clickCooldown;
    private DuelMatch duelMatch;
    private int maxPlayers;
    private int acceptedPlayers = 0;

    @Getter
    private final Gui duelConfirmUI;

    public DuelConfirmUI(DuelMatch duelMatch) {
        this.maxPlayers = duelMatch.getAllPlayers().size();
        this.duelMatch = duelMatch;
        this.clickCooldown = new ArrayList<>();
        List<String> settingsLore = new ArrayList<>();
        duelMatch.getSettings().forEach((key, value) -> settingsLore.add("&4&l* &c" + key.getSettingName() + ": " + getEnabled(value)));
        this.settingsLore = settingsLore;
        this.duelConfirmUI = new Gui(GuiType.HOPPER, "Duel Accept");
        this.duelConfirmUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.duelConfirmUI.setCloseGuiAction(inventoryCloseEvent -> {});

        splitGui(0);
        addPlayersConfirmButtonsToUI();
    }

    private void addPlayersConfirmButtonsToUI() {
        List<Player> teamOne = duelMatch.getTeamOne().getDuelPlayersAsPlayers();
        List<Player> teamTwo = duelMatch.getTeamTwo().getDuelPlayersAsPlayers();
        int[] teamOneSlots = new int[] {0, 1, 2, 3, 9, 10, 11, 12, 18, 19, 20, 21};
        int[] teamTwoSlots = new int[] {5, 6, 7, 8, 14, 15, 16, 17, 23, 24, 25, 26};
        for(int i = 0; i < teamOne.size(); i++) {
            this.duelConfirmUI.updateItem(teamOneSlots[i], new GuiItem(setupPlayersAcceptButton(teamOne.get(i), false)));
        }
        for(int i = 0; i < teamTwo.size(); i++) {
            this.duelConfirmUI.updateItem(teamTwoSlots[i], new GuiItem(setupPlayersAcceptButton(teamTwo.get(i), false), event -> {
            }));
        }
    }

    private ItemStack setupPlayersAcceptButton(Player player, boolean accepted) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (short) 14, "&a&lAccept? &7(" + player.getName() + ")", "&fClick to accept the duel");
        NBTItem nbtItem = new NBTItem(itemBuilder.setGlowing().colorize().build());
        nbtItem.setString("playerUUID", player.getUniqueId().toString());
        nbtItem.setBoolean("accepted", accepted);
        return nbtItem.getItem();
    }

    private void splitGui(int num) {
        for(int i = 1; i < 7; i++) {
            this.duelConfirmUI.updateItem(i, 5, new GuiItem(this.getSplitterItem(num)));
        }
    }

    private ItemStack getSplitterItem(int num) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, num);
        itemBuilder.setLore(this.settingsLore);
        switch(num) {
            case 0:
                itemBuilder.setName("&fWaiting for players to accept...");
            case 4:
            case 3:
                itemBuilder.setDurability((short) 1);
                itemBuilder.setName("&6&l" + num + "..");
                break;
            case 2:
            case 1:
                itemBuilder.setDurability((short) 14);
                itemBuilder.setName("&c&l" + num + "..");
                break;
            default:
                itemBuilder.setDurability((short) 4);
                itemBuilder.setName("&e&l" + num + "..");
        }
        return itemBuilder.colorize().build();
    }

    private String getEnabled(boolean enabled) {
        return enabled ? "&a&lENABLED" : "&c&lDISABLED";
    }

}
