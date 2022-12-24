package net.crankedpvp.captcha.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.captcha.CaptchaAPI;
import net.crankedpvp.captcha.CaptchaPlugin;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class CaptchaInventory {

    @Getter
    private final Gui captchaInventory;

    private final Material materialToClick;
    private final Player player;

    private boolean clickSuccess = false;
    private int errors = 0;

    public CaptchaInventory(Player player) {
        player.closeInventory();
        if(CaptchaAPI.getAmountOfInventoriesOpened(player) >= 5) {
            CaptchaAPI.resetAmountOfInventoriesOpened(player);
            player.kickPlayer(CC.translate("&4&lLucifier &8- &cAuto Grinding"));
        }
        this.materialToClick = generateRandomMaterial();
        this.player = player;

        this.captchaInventory = new Gui(6, "Click the " + materialToClick.name());
        this.captchaInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.captchaInventory.setCloseGuiAction(inventoryCloseEvent -> {
            if(clickSuccess) return;
            Bukkit.getScheduler().runTaskLater(CaptchaPlugin.getInstance(), () -> {
                player.closeInventory();
                this.captchaInventory.open(player);
            }, 1L);
        });

        setupRandomMaterials();
        setupFinalMaterial();

    }

    private void setupFinalMaterial() {
        if(!this.player.getOpenInventory().getTopInventory().getName().contains("Click the")) return;
        this.captchaInventory.setItem(new Random().nextInt(this.captchaInventory.getInventory().getContents().length), new GuiItem(materialToClick, event -> {
            if(!event.getCurrentItem().getType().equals(materialToClick)) {
                wrongMaterial();
                return;
            }
            correctMaterial();
        }));
    }

    private void setupRandomMaterials() {
        if(!this.player.getOpenInventory().getTopInventory().getName().contains("Click the")) return;
        for(int i = 0; i < this.captchaInventory.getInventory().getContents().length; i++) {
            Material material = generateRandomMaterial();
            this.captchaInventory.addItem(new GuiItem(new ItemStack(material), event -> {
                if(!event.getCurrentItem().getType().equals(materialToClick)) {
                    wrongMaterial();
                    return;
                }
                correctMaterial();
            }));
        }
    }

    private void correctMaterial() {
        clickSuccess = true;
        this.player.closeInventory();
        this.player.playSound(this.player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0f, 2.0f);
        CaptchaAPI.resetAmountOfInventoriesOpened(this.player);
    }

    private void wrongMaterial() {
        this.errors++;
        if(this.errors >= 10) {
            clickSuccess = true;
            this.player.closeInventory();
            CaptchaInventory captchaInventory = new CaptchaInventory(this.player);
            captchaInventory.getCaptchaInventory().open(this.player);
            CaptchaAPI.incrementInventoriesOpened(player);
        }
        this.player.playSound(this.player.getLocation(), Sound.ANVIL_LAND, 1.0f, 1.0f);
    }

    Material[] validMaterials = new Material[]{
            Material.DIAMOND_HELMET, Material.DIAMOND_LEGGINGS, Material.DIAMOND_CHESTPLATE, Material.DIAMOND_BOOTS,
            Material.DIRT, Material.STAINED_CLAY, Material.STONE, Material.WOOD, Material.GRAVEL, Material.SADDLE,
            Material.SAND, Material.TORCH, Material.REDSTONE, Material.DIODE, Material.JACK_O_LANTERN, Material.PUMPKIN,
            Material.PUMPKIN_PIE, Material.COBBLESTONE, Material.DIAMOND_ORE, Material.GOLD_BLOCK, Material.SLIME_BLOCK,
            Material.CACTUS, Material.FLOWER_POT_ITEM, Material.YELLOW_FLOWER, Material.DAYLIGHT_DETECTOR, Material.VINE,
            Material.RED_SANDSTONE_STAIRS, Material.LAPIS_ORE, Material.SANDSTONE, Material.SHEARS, Material.BOOK,
            Material.BOOKSHELF, Material.BOW, Material.FISHING_ROD, Material.RAW_FISH, Material.QUARTZ_BLOCK
    };

    private Material generateRandomMaterial() {
        int pick = new Random().nextInt(validMaterials.length);
        return validMaterials[pick];
    }
}
