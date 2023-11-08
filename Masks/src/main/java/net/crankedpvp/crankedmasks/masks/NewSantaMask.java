package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class NewSantaMask extends Mask {
    @Override
    public String getName() {
        return "Santa";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&c&lSanta Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0aW1lc3RhbXAiOjE1Mzk2ODUyNDc4MjgsInByb2ZpbGVJZCI6ImM3ZmRkYjlhYWRmZDRiZTNiMzI2ZDcwMGRmMjUyZTg4IiwicHJvZmlsZU5hbWUiOiJTYW50YSIsInRleHR1cmVzIjp7IlNLSU4iOnsidXJsIjoiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS8zZjg2NjgyMWJmYmY1MWMwNWZmNzk4YWYxMDk1NzVhZmZhMThjNzc5MTUxODEwYjUyZTk5YzU0N2MzMzc5ZWI3In19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&cAbilities:",
                "&8 ● &c2x Chance for Santas Beard star item to proc"
        );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList("&7&oAn eerie mask imbued with", "&7&oChristmas Joy that knows", "&7&owho is naughty or nice.");
    }

    @Override
    public void onEquip(Player player) {
    }

    @Override
    public void onUnequip(Player player) {
    }
}
