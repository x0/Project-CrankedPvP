package net.crankedpvp.chattitles.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.storageutils.utils.KeyToSave;

import java.util.List;
import java.util.UUID;

@Getter @AllArgsConstructor
public class TitlePlayer implements KeyToSave {

    private UUID playerUUID;
    private final List<String> titlesIDs;
    private Title currentTitle;


    public void setCurrentTitle(String title) {
    }

    public void setCurrentTitle(Title title) {
        this.currentTitle = title;
    }

    public void addTitle(String title) {
        this.titlesIDs.add(title);
    }


    @Override
    public String getKey() {
        return playerUUID.toString();
    }

    @Override
    public void setKey(String s) {
        this.playerUUID = UUID.fromString(s);
    }

}
