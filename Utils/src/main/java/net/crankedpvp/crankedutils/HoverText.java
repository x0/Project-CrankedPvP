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

    public static HoverText formatColors(String s) {
        HoverText text = new HoverText();
        StringBuilder main = new StringBuilder();
        if (s.contains(" ")) {
            ArrayList<ChatColor> letterColors = new ArrayList<ChatColor>();
            for (String word : s.split(" ")) {
                boolean foundColorChar = false;
                boolean lastLetterLegit = true;
                StringBuilder newWord = new StringBuilder();
                for (char c : word.toCharArray()) {
                    if (c == '\u00a7') {
                        foundColorChar = true;
                        if (!lastLetterLegit) continue;
                        letterColors.clear();
                        lastLetterLegit = false;
                        continue;
                    }
                    if (foundColorChar) {
                        ChatColor color = ChatColor.getByChar(c);
                        if (color != null) {
                            letterColors.add(color);
                        }
                        foundColorChar = false;
                        continue;
                    }
                    for (ChatColor color : letterColors) {
                        if (color == null) continue;
                        newWord.append(color.toString());
                    }
                    newWord.append(c);
                    lastLetterLegit = true;
                }
                newWord.append(" ");
                main.append(newWord.toString());
            }
        } else {
            main.append(s);
        }
        text.setText(main.toString().trim());
        return text;
    }
}

