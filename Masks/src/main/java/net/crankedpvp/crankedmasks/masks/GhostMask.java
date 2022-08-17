package net.crankedpvp.crankedmasks.masks;

import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class GhostMask extends Mask {
    @Override
    public String getName() {
        return "Ghost";
    }

    @Override
    public String getDisplayName() {
        return CC.translate("&8&lGhost Mask");
    }

    @Override
    public String getTexture() {
        return "eyJ0aW1lc3RhbXAiOjE1NDAzNTY0MjgwMjAsInByb2ZpbGVJZCI6ImEzOWVmNTdhMzg3YzRjZDE5NzQwNTliNzMyZWJjN2E1IiwicHJvZmlsZU5hbWUiOiJNZXJjaGFudCIsInRleHR1cmVzIjp7IlNLSU4iOnsidXJsIjoiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS8xMDVjNDg3NjllY2MzMjg4YWJkYjcyMThlYmZmMzEyZGNhMmEyOGJjZmNkMjlkMGFjMjk5YWNjMjMyM2VhNzhjIn19fQ==";
    }

    @Override
    public List<String> getPerks() {
        return Arrays.asList(
                "&8Abilities:",
                "&8 ● &8Immune to /invsee",
                "&8 ● &8Invisible on /near"

                );
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&7&oNo one knows what or how",
                "&7&ohe looks. Some call him the",
                "&7&oghost of crankedpvp.");
    }

    @Override
    public void onEquip(Player player) {

    }

    @Override
    public void onUnequip(Player player) {

    }
}
