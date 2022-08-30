package net.crankedpvp.crankedutils;

import org.bukkit.ChatColor;

import java.util.ArrayList;
import java.util.List;

public class HoverText {
    String text;
    List<ChatColor> lastColors = new ArrayList<>();


    public List<ChatColor> getLastColors() {
        return this.lastColors;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

