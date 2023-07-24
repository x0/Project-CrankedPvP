package net.crankedpvp.grindingsword.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.grindingsword.GrindingSwordAPI;
import net.crankedpvp.grindingsword.GrindingSwordPlugin;
import net.crankedpvp.grindingsword.struct.Enchant;
import net.crankedpvp.grindingsword.struct.EnchantRegister;
import net.crankedpvp.grindingsword.struct.GrindingSword;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GrindingSwordInventory {

    private final Gui grindingSwordInventory;
    private final GrindingSword grindingSword;
    private final EnchantRegister enchantRegister;

    public Gui getUI() {
        return this.grindingSwordInventory;
    }

    public GrindingSwordInventory(ItemStack itemStack) {
        this.enchantRegister = GrindingSwordPlugin.getInstance().getEnchantRegister();
        this.grindingSword = new GrindingSword(GrindingSwordAPI.getGrindingSwordUUID(itemStack), GrindingSwordAPI.getEnchantsOnGrindingSword(itemStack));
        this.grindingSwordInventory = new Gui(3, "Grinding Sword");
        this.grindingSwordInventory.setDefaultClickAction(event -> event.setCancelled(true));


        this.addEnchantsToInventory();
    }

    private void addEnchantsToInventory() {
        for(Enchant enchant : this.enchantRegister.getEnchants()) {
            List<String> lore = new ArrayList<>(Arrays.asList(enchant.getGuiLore()));
            lore.add("");
            lore.add("&7Current Level: " + this.grindingSword.getEnchantLevel(enchant) + "&f/&7" + enchant.getMaxLevel());
            lore.add("");
            lore.add("&b&lCOST &f" + enchant.getPrices()[this.grindingSword.getEnchantLevel(enchant)] + " XP");
            ItemStack itemStack = new ItemBuilder(enchant.getGuiMaterial(), enchant.getGuiName(), lore).colorize().build();
            this.grindingSwordInventory.setItem(enchant.getGuiPosition(), new GuiItem(itemStack, event -> {

            }));
        }
    }

}
