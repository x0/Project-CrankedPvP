package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Completion;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.data.CrankedUserManager;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.Player;

@Command("gift")
public class GiftCommand extends CommandBase {

    private final CrankedUserManager crankedUserManager;

    public GiftCommand(CrankedCore plugin) {
        this.crankedUserManager = plugin.getCrankedUserManager();
    }

    @Default
    @WrongUsage("&c/gift <player> <message>")
    public void giftToPlayer(Player sender, @Completion("#players") Player receiver, String[] message) {
        if (sender.equals(receiver)) {
            Language.GIFT_URSELF.send(sender);
            return;
        }

        if (ItemUtils.isAirOrNull(sender.getItemInHand())) {
            Language.CANNOT_HAVE_EMPTY_HAND.send(sender);
            return;
        }

        CrankedUser crankedUser = this.crankedUserManager.getCrankedUser(receiver.getUniqueId());
        if (crankedUser == null) {
            sender.sendMessage(CC.Red + "Please enter a valid online player!");
            return;
        }

        if (crankedUser.alreadyHasOver5GiftsFromPlayer(sender)) {
            Language.ALREADY_HAS_GIFT.send(sender);
            return;
        }

        crankedUser.addGift(sender, sender.getItemInHand(), message);
        crankedUser.getPlayer().sendMessage(CC.translate(Language.RECEIVED_GIFT.getMessage().replace("{sender}", sender.getName())));
        sender.sendMessage(CC.translate(Language.SENT_GIFT.getMessage().replace("{receiver}", crankedUser.getPlayer().getName())));
        sender.setItemInHand(null);
    }
}
