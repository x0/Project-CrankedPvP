package net.crankedpvp.help.struct;

import lombok.Getter;
import net.crankedpvp.adminarmor.inventory.AdminArmorInventory;
import net.crankedpvp.adminweapons.inventory.AdminWeaponsInventory;
import net.crankedpvp.bosses.inventory.BossesInventory;
import net.crankedpvp.crankedenchants.inventories.MainEnchantsUI;
import net.crankedpvp.crankedmasks.inventory.MasksInventory;
import net.crankedpvp.crankedpets.inventory.PetsInventory;
import net.crankedpvp.crankedpets.inventory.PetsMainInventory;
import net.crankedpvp.help.HelpPlugin;
import net.crankedpvp.help.inventory.*;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.inventory.StarItemsInventory;

@Getter
public class InventoryManager {


    private final HelpPlugin plugin;
    public InventoryManager(HelpPlugin plugin) {
        this.plugin = plugin;
    }

    private FactionsHelpInventory factionsHelpInventory;
    private HelpInventory helpInventory;
    private PvPHelpInventory pvPHelpInventory;
    private StartHelpInventory startHelpInventory;
    private BossesInventory bossesInventory;
    private AdminArmorInventory adminArmorInventory;
    private AdminWeaponsInventory adminWeaponsInventory;
    private PetsMainInventory petsInventory;
    private MasksInventory masksInventory;
    private StarItemsInventory starItemsInventory;
    private MainEnchantsUI enchantsInventory;
    private UnderworldHelpInventory underworldHelpInventory;

    public void initializeInventories() {
        this.factionsHelpInventory = new FactionsHelpInventory();
        this.helpInventory = new HelpInventory();
        this.pvPHelpInventory = new PvPHelpInventory();
        this.startHelpInventory = new StartHelpInventory();
        this.bossesInventory = new BossesInventory();
        this.adminArmorInventory = new AdminArmorInventory();
        this.adminWeaponsInventory = new AdminWeaponsInventory();
        this.petsInventory = new PetsMainInventory();
        this.masksInventory = new MasksInventory();
        this.starItemsInventory = StarItemsAPI.getStarItemsUI();
        this.enchantsInventory = new MainEnchantsUI();
    }

}
