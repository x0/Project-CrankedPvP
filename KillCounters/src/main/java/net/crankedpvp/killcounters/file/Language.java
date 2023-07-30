package net.crankedpvp.killcounters.file;


import com.google.common.collect.ImmutableList;
import net.crankedpvp.crankedutils.utils.CC;
import org.apache.commons.lang3.StringUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public enum Language {
    KILLCOUNTER_GIVEN("Messages.Given"),
    KILLCOUNTER_RECEIVED("Messages.Received"),
    KILLCOUNTER_APPLIED("Messages.Applied"),
    KILLCOUNTER_ALREADY_APPLIED("Messages.Already.Applied"),
    KILLCOUNTER_INCREMENTED("Messages.Incremented"),
    KILLCOUNTER_REMOVED("Messages.Removed"),
    KILLCOUNTER_DELETED("Messages.Deleted"),
    KILLCOUNTER_RELOADED("Messages.Reloaded")

    ;


    private final String path;
    private String value;
    private ImmutableList<String> valueList;

    Language(String path) {
        this.path = path;
    }

    public String getValue() {
        return value != null ? value : path;
    }

    public String getValue(UnaryOperator<String> function) {
        return value != null ? function.apply(value) : path;
    }

    public String getPath() {
        return path;
    }

    public ImmutableList<String> getValuesAsList() {
        return valueList;
    }

    void setValue(String value) {
        this.value = CC.translate(value);

        List<String> tempList = Arrays.stream(StringUtils.split(value, System.lineSeparator()))
                .map(CC::translate)
                .collect(Collectors.toList());
        valueList = ImmutableList.copyOf(tempList);
    }

    void setValue(List<String> valueList) {
        value = CC.translate(valueList.parallelStream().collect(Collectors.joining(System.lineSeparator())));

        List<String> tempList = valueList.stream()
                .map(CC::translate)
                .collect(Collectors.toList());
        this.valueList = ImmutableList.copyOf(tempList);
    }

    public void send(CommandSender sender, UnaryOperator<String> function) {
        sender.sendMessage(CC.translate(getValue(function)));
    }

    public void send(CommandSender sender) {
        sender.sendMessage(CC.translate(getValue()));
    }

    public void send(Player player) {
        player.sendMessage(CC.translate(getValue()));
    }
}