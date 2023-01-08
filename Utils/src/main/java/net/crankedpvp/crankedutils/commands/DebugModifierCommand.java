package net.crankedpvp.crankedutils.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Completion;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.modifiers.AttributeModifier;
import net.crankedpvp.crankedutils.modifiers.ModifierType;
import org.bukkit.entity.Player;

@Command("debugmodifier")
public class DebugModifierCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void debugModifier(final Player player, @Completion("#enum") ModifierType modifier) {
        System.out.println(AttributeModifier.getModificationAmount(player.getItemInHand(), modifier));
        player.sendMessage("" + AttributeModifier.getModificationAmount(player.getItemInHand(), modifier));
    }
}
