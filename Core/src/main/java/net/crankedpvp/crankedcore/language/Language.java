package net.crankedpvp.crankedcore.language;

import com.google.common.collect.ImmutableList;
import net.crankedpvp.crankedutils.utils.CC;
import org.apache.commons.lang3.StringUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.omg.CORBA.NO_PERMISSION;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public enum Language {

    ADMINKIT_HELP,
    ADMINKIT_GIVE_HELP,
    ADMINKIT_CREATE_HELP,
    ADMINKIT_ALREADY_EXISTS,
    ADMINKIT_CREATED,
    KIT_RECEIVED,
    KIT_COOLDOWN,
    KIT_INVALID_NAME,
    KIT_NO_ACCESS,

    WAND_REMOVED_SAND,

    WRONG_TERRITORY,
    NEED_FACTION_TO_USE,

    REBOOT_SCHEDULED,
    REBOOT_CANCEL,
    REBOOT_NOT_SCHEDULED,
    REBOOT_IN,
    REBOOT_CAN_NOT_DO_THIS,

    CANNOT_HAVE_EMPTY_HAND,
    ALREADY_HAS_GIFT,
    GIFT_URSELF,
    RECEIVED_GIFT,
    SENT_GIFT,

    BLESS,
    MOTD,
    NO_PERMISSION,
    INVSEE,
    CANNOT_INVSEE_YOURSELF,
    POTS_RECEIVED,
    POTS_TOO_EXPENSIVE,
    STAFF_CHAT_JOIN,
    STAFF_CHAT_LEAVE,
    FULL_INVENTORY,
    GODSET_SUCCESS,
    EXP_BOTTLE_WITHDRAW,
    EXP_BOTTLE_DEPOSIT,
    EXP_BOTTLE_HELP,
    EXP_BOTTLE_NOT_ENOUGH,
    NOTE_WITHDRAW,
    NOTE_DEPOSIT,
    NOTE_HELP,
    NOTE_NOT_ENOUGH,
    INVALID_NUMBER,
    WITHDRAW_DECIMAL,
    NEAR_TOO_MANY_PLAYERS,
    CANNOT_INVSEE_GHOST_MASK,
    ADMIN_RELOADING,
    CLAIM_MAX_REACHED,
    CLAIM_OBTAINED,
    CLAIM_OBTAINED_OTHER,
    max_warzone_claims,
    ENABLED_FAC_TITLE,
    DISABLED_FAC_TITLE,
    ENABLED_KILL_TITLE,
    ENABLED_BOSS_DEATH_MESSAGES,
    DISABLED_BOSS_DEATH_MESSAGES,
    DISABLED_KILL_TITLE,
    GIVEALL_RECEIVED,
    BLOCKED_COMMAND,
    golden_apple_cooldown,
    GOLDEN_APPLE_ENTERED_COOLDOWN,
    GOLDEN_APPLE_COOLDOWN,
    heal_cooldown,
    HEALED,
    HEAL_COOLDOWN,
    LOOKING_FOR_FACTION,
    LOOKING_FOR_FACTION_COOLDOWN,
    ADMIN_RELOADED



    ;

    private String value;
    private ImmutableList<String> valueList;

    public String getValue() {
        return this.value != null ? this.value : this.name();
    }

    public String getValue(UnaryOperator<String> function) {
        return this.value != null ? function.apply(this.value) : this.name();
    }

    public String getPath() {
        return this.name();
    }

    public List<String> getValuesAsList() {
        return this.valueList;
    }

    public List<String> getValuesAsList(String oldString, String newString) {
        List<String> list = new ArrayList<>(this.valueList);
        list.replaceAll(s -> s.replace(oldString, newString));
        return list;
    }

    void setValue(String value) {
        this.value = CC.translate(value);

        List<String> tempList = Arrays.stream(StringUtils.split(value, System.lineSeparator()))
                .map(CC::translate)
                .collect(Collectors.toList());
        this.valueList = ImmutableList.copyOf(tempList);
    }

    void setValue(List<String> valueList) {
        this.value = CC.translate(valueList.parallelStream().collect(Collectors.joining(System.lineSeparator())));

        List<String> tempList = valueList.stream()
                .map(CC::translate)
                .collect(Collectors.toList());
        this.valueList = ImmutableList.copyOf(tempList);
    }

    public void send(CommandSender sender, UnaryOperator<String> function) {
        sender.sendMessage(CC.translate(this.getValue(function)));
    }

    public void send(CommandSender sender) {
        sender.sendMessage(CC.translate(this.getValue()));
    }


    public void send(List<CommandSender> senders, UnaryOperator<String> function) {
        String msg = CC.translate(this.getValue(function));
        senders.forEach(sender -> sender.sendMessage(msg));
    }

    public void sendPlayers(List<Player> senders, UnaryOperator<String> function) {
        String msg = CC.translate(this.getValue(function));
        senders.forEach(sender -> sender.sendMessage(msg));
    }

    public void send(CommandSender ...senders) {
        String msg = CC.translate(this.getValue());
        Arrays.asList(senders).forEach(sender -> sender.sendMessage(msg));
    }

    public String getMessage() {
        return CC.translate(this.getValue());
    }

    public String getMessage(UnaryOperator<String> function) {
        return CC.translate(this.getValue(function));
    }

}
