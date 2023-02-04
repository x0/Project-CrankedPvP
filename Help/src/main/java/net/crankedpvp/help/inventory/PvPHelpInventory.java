package net.crankedpvp.help.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.adminarmor.inventory.AdminArmorInventory;
import net.crankedpvp.adminweapons.inventory.AdminWeaponsInventory;
import net.crankedpvp.bosses.inventory.BossesInventory;
import net.crankedpvp.crankedarmor.inventory.ArmorSetsInventory;
import net.crankedpvp.crankedenchants.inventories.MainEnchantsUI;
import net.crankedpvp.crankedmasks.inventory.MasksInventory;
import net.crankedpvp.crankedpets.inventory.PetsInventory;
import net.crankedpvp.crankedpets.inventory.PetsMainInventory;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.help.HelpPlugin;
import net.crankedpvp.staritems.inventory.StarItemsInventory;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PvPHelpInventory {

    @Getter
    private final Gui pvpHelpMenu;

    public PvPHelpInventory() {
        this.pvpHelpMenu = new Gui(6, "PvP Help Menu");
        this.pvpHelpMenu.setDefaultClickAction(event -> event.setCancelled(true));
        this.pvpHelpMenu.getFiller().fillBorder(new GuiItem(setupFillerItem()));

        this.setupInformationItem();
        this.setupEnchantsItem();
        this.setupArmorSetsItem();
        this.setupMasksItem();
        this.setupBossesItem();
        this.setupPetsItem();
        this.setupStarItemsItem();
        this.setupAdminWeaponsItem();
        this.setupAdminArmorItem();
        this.setupGoBackButton();
    }

    private void setupGoBackButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.REDSTONE, "&cGo Back", "&7Click here to return to",
                "&7the previous inventory");
        this.pvpHelpMenu.setItem(6, 1, new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            HelpInventory helpInventory = HelpPlugin.getInstance().getInventoryManager().getHelpInventory();
            helpInventory.getHelpMenuInventory().open(event.getWhoClicked());
        }));
    }

    private void setupPetsItem() {
        ItemBuilder itemBuilder = new ItemBuilder(SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2U4OTI4NjY5MjZiNGQzYjk4NmRhNzk3YTUxYWUxOGU3NjJlNmQ4YTZjNzg5N2Q4YmQ5MDc3MzY1Y2I4ZTBmYSJ9fX0="));
        itemBuilder.setName("&b&lPets");
        itemBuilder.setLore(
                "&7Pets are &fphysical &7items which",
                "&7players can use to gain a buff",
                "",
                "&7Each pet has an individual &ccooldown&7,",
                "&7and also a &elevel&7. Pets cannot be used",
                "&7while on cooldown. Once used, they gain",
                "&7pet &fexperience&7. Once a pet has enough",
                "&7experience, it levels up. Enhancing it's",
                "&7pet &eabilities&7.",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL pets");
        this.pvpHelpMenu.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            PetsMainInventory petsInventory = HelpPlugin.getInstance().getInventoryManager().getPetsInventory();
            petsInventory.getUI().open(event.getWhoClicked());
        }));
    }

    private void setupEnchantsItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.BOOK, "&d&lEnchantments",
                "&7Enchantments are items which can be",
                "&7applied to &farmor/weapons/tools&7, each",
                "&7enchantment useful for something &aunique",
                "",
                "&7Enchantments are usually used to create",
                "&7a &f'God Set' &7which is an armor set that",
                "&7has the best enchants on and can be used",
                "&7to fight other players.",
                "",
                "&7There is a &climit &7on how many enchantments",
                "&7you can put on an item, so make sure you",
                "&7choose the &abest &7ones. The default limit",
                "&7is &n9&r&7 enchants, however &f'Enchantment Orbs'",
                "&7can allow you to apply &fmore enchantments.",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL enchantments");
        this.pvpHelpMenu.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            MainEnchantsUI enchantsUI = HelpPlugin.getInstance().getInventoryManager().getEnchantsInventory();
            enchantsUI.getEnchantsGUI().open(event.getWhoClicked());
        }));
    }

    private void setupArmorSetsItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_CHESTPLATE, "&e&lArmor Sets",
                "&7Armor Sets are special sets that",
                "&7players can &fequip &7to give them",
                "&7special &fbuffs.",
                "",
                "&7In order for the &fspecial set &7to",
                "&7work, you must wear &f&nALL&r &ffour pieces",
                "&7of the armor set at the &fsame time",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL sets");
        this.pvpHelpMenu.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            ArmorSetsInventory armorSetsInventory = new ArmorSetsInventory(((Player) event.getWhoClicked()));
            armorSetsInventory.getUI().open(event.getWhoClicked());
        }));
    }

    private void setupMasksItem() {
        ItemBuilder itemBuilder = new ItemBuilder(SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjM4YzUzZTY2ZjI4Y2YyYzdmYjE1MjNjOWU1ZGUxYWUwY2Y0ZDdhMWZhZjU1M2U3NTI0OTRhOGQ2ZDJlMzIifX19"));
        itemBuilder.setName("&a&lMasks");
        itemBuilder.setLore(
                "&7Masks are items that can be",
                "&7applied onto any &fhelmet &7to give",
                "&7it a &fvisual override",
                "",
                "&7There are different types of",
                "&7masks, each with it's own",
                "&eabilities &7and &fvisual overrides",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL masks");
        this.pvpHelpMenu.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            MasksInventory masksInventory = HelpPlugin.getInstance().getInventoryManager().getMasksInventory();
            masksInventory.getUI().open(event.getWhoClicked());
        }));
    }

    private void setupStarItemsItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.SPONGE, 1, (short) 1);
        itemBuilder.setName("&d&lStar Items");
        itemBuilder.setLore(
                "&7Star items are items that can be",
                "&7applied onto any &fhelmet &7to give",
                "&7it a &fvisual override",
                "",
                "&7There are different types of",
                "&7star items, each with it's own",
                "&eabilities &7and &fvisual overrides",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL star items");
        this.pvpHelpMenu.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            StarItemsInventory starItemsInventory = HelpPlugin.getInstance().getInventoryManager().getStarItemsInventory();
            starItemsInventory.getUI().open(event.getWhoClicked());
        }));
    }

    private void setupAdminWeaponsItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_SWORD);
        itemBuilder.setName("&c&lAdmin Weapons");
        itemBuilder.setLore(
                "&7Admin weapons are special weapons",
                "&7that have individual abilities",
                "",
                "&7These admin weapons can be used with",
                "&7any set type.",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL admin weapons");
        this.pvpHelpMenu.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            AdminWeaponsInventory adminWeaponsInventory = HelpPlugin.getInstance().getInventoryManager().getAdminWeaponsInventory();
            adminWeaponsInventory.getUI().open(event.getWhoClicked());
        }));
    }

    private void setupAdminArmorItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_CHESTPLATE);
        itemBuilder.setName("&c&lAdmin Armor");
        itemBuilder.setLore(
                "&7Admin armor are special armor",
                "&7with intensified protection and",
                "&7a range of impressive enchantments",
                "",
                "&7These pieces of admin armor can only",
                "&7be used with the specified armor set type.",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL admin armor");
        this.pvpHelpMenu.addItem(new GuiItem(itemBuilder.setGlowing().colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            AdminArmorInventory adminArmorInventory = HelpPlugin.getInstance().getInventoryManager().getAdminArmorInventory();
            adminArmorInventory.getUI().open(event.getWhoClicked());
        }));
    }

    private void setupBossesItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.MONSTER_EGG, 1, (short) 51);
        itemBuilder.setName("&6&lBosses");
        itemBuilder.setLore(
                "&7Bosses are &cpowerful &7ai &7that",
                "&cattack &7players and drop &fhigh tier",
                "&7loot when they die.",
                "",
                "&7There are different &ftiers &7of bosses,",
                "&7each having different &chealth&7, abilities",
                "&7and loot drops.",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL bosses");
        this.pvpHelpMenu.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            BossesInventory bossesInventory = HelpPlugin.getInstance().getInventoryManager().getBossesInventory();
            bossesInventory.getUI().open(event.getWhoClicked());
        }));
    }

    private ItemStack setupFillerItem() {
        return new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.BLACK.getWoolData(), "&cCranked&fPvP")
                .colorize()
                .build();
    }

    private void setupInformationItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.BOOK, "&c&lPvP Help Menu",
                "&7This inventory will guide you through",
                "&7the pvp related features on the server",
                "",
                "&7If you get stuck, or this menu does",
                "&7not give a sufficient amount of",
                "&7information, feel free to open a",
                "&7support ticket in the cranked discord",
                "",
                "&fDiscord: &7discord.gg/crankedpvp");
        this.pvpHelpMenu.setItem(1, 5, new GuiItem(itemBuilder.colorize().build()));
    }
}
