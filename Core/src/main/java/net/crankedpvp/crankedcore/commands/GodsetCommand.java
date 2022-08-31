package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.struct.items.SoulTrackerBuilder;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.apache.commons.codec.language.bm.Lang;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Command("godset")
@Alias("quickenchant")
public class GodsetCommand extends CommandBase {

    private final CrankedCore plugin;
    private final EnchantRegister enchantRegister;
    private final Map<String, List<String>> enchantments = new HashMap<>();

    public GodsetCommand(CrankedCore plugin) {
        this.plugin = plugin;
        this.enchantRegister = CrankedEnchants.getInstance().getEnchantRegister();

        setupEnchantments();
    }


    @Default
    @Permission("cc.*")
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;

        ItemStack itemStack = player.getItemInHand();

        if(!ItemUtils.isArmor(itemStack) && !ItemUtils.isWeapon(itemStack)) {
            player.sendMessage(CC.translate("&cThis is not an armor piece or a weapon"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }


        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(player.getItemInHand());

        for(String enchantName : this.enchantments.get(itemStack.getType().name().split("_")[1].toLowerCase())) {
            Enchantment enchantment = this.enchantRegister.getEnchantmentFromID(enchantName);
            enchantedItemBuilder.addEnchantment(enchantment, enchantment.getMax());
        }

        enchantedItemBuilder.sortEnchantLore();
        enchantedItemBuilder.setProtected(true);

        Language.GODSET_SUCCESS.send(player);
        player.getInventory().setItemInHand(enchantedItemBuilder.build());
        player.playSound(player.getLocation(), Sound.VILLAGER_YES, 2.0F, 2.0F);

    }


    private void setupEnchantments() {

        this.enchantments.put("boots", Arrays.asList(
                "enlighted",
                "gears",
                "springs",
                "rocketescape",
                "valor",
                "angelic",
                "tank",
                "armored",
                "poisoned",
                "metaphysical"
        ));

        this.enchantments.put("leggings", Arrays.asList(
                "enlighted",
                "valor",
                "angelic",
                "tank",
                "armored",
                "cactus",
                "voodoo",
                "obsidianshield",
                "wither"
        ));

        this.enchantments.put("chestplate", Arrays.asList(
                "enlighted",
                "valor",
                "angelic",
                "tank",
                "armored",
                "overload",
                "deathbringer",
                "curse"
        ));

        this.enchantments.put("helmet", Arrays.asList(
                "enlighted",
                "valor",
                "angelic",
                "tank",
                "armored",
                "smokebomb",
                "drunk",
                "deathgod",
                "dodge",
                "implants",
                "endershift"
        ));

        this.enchantments.put("sword", Arrays.asList(
                "rage",
                "doublestrike",
                "divineimmolation",
                "enrage",
                "iceaspect",
                "dominate",
                "block",
                "assassin",
                "execute",
                "silence",
                "solitude",
                "lifesteal",
                "paralyze",
                "inversion"
        ));

        this.enchantments.put("axe", Arrays.asList(
                "rage",
                "bleed",
                "cleave",
                "hex"
        ));
    }
}




