package net.crankedpvp.customblocks.struct.impl;

import net.crankedpvp.customblocks.guis.SlotBotOpenerGUI;
import net.crankedpvp.customblocks.struct.CustomBlock;
import net.crankedpvp.customblocks.struct.CustomBlockType;
import org.bukkit.entity.Player;

public class SlotOpener extends CustomBlock {


    public SlotOpener() {
        super(CustomBlockType.SLOTBOT_OPENER);
    }

    @Override
    public void onClick(Player clicker) {
        SlotBotOpenerGUI slotBotOpenerGUI = new SlotBotOpenerGUI(this, clicker);
        slotBotOpenerGUI.getCustomBlockGui().open(clicker);
    }
}
