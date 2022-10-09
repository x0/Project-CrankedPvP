package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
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
import net.crankedpvp.crankedutils.utils.GodsetUtils;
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

    public GodsetCommand(CrankedCore plugin) {
        this.plugin = plugin;
        this.enchantRegister = CrankedEnchants.getInstance().getEnchantRegister();
    }


    @Default
    @Permission("cranked.admin")
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;

        ItemStack itemStack = player.getItemInHand();

        if(!ItemUtils.isArmor(itemStack) && !ItemUtils.isWeapon(itemStack)) {
            player.sendMessage(CC.translate("&cThis is not an armor piece or a weapon"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }


        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(player.getItemInHand());

        for(String enchantName : GodsetUtils.enchantments.get(itemStack.getType().name().split("_")[1].toLowerCase())) {
            Enchantment enchantment = this.enchantRegister.getEnchantmentFromID(enchantName);
            enchantedItemBuilder.addEnchantment(enchantment, enchantment.getMax());
        }

        enchantedItemBuilder.sortEnchantLore();
        enchantedItemBuilder.setProtected(true);

        Language.GODSET_SUCCESS.send(player);
        player.getInventory().setItemInHand(enchantedItemBuilder.build());
        player.playSound(player.getLocation(), Sound.VILLAGER_YES, 2.0F, 2.0F);

    }
}




