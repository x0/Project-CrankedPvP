package net.crankedpvp.staritems.staritems;

import com.golfing8.winespigot.event.PlayerUpdateSpeedEvent;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;

import java.util.Arrays;
import java.util.List;

public class Blindfold extends StarItem {

    @Override
    public String getName() {
        return "Blindfold";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.GOLD_PLATE;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.GOLD_PLATE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lBlindfold";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fFeeling sleepy? Use this blindfold",
                "&fto harness the true power of your",
                "&fconscious during battle.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to and reflects all freezes",
                "25% reduced enderpearl cooldown",
                "Cursed Mark Ability",
                "Blind Illusion Ability"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    @EventHandler
    public void walkSpeedChangeEvent(PlayerUpdateSpeedEvent event) {
        if(event.getPlayer() == null) return;
        if(!StarItemsAPI.playerHasStarItem(event.getPlayer(), this)) return;
        if(event.getNewSpeed() == 0.2F) return;
        event.setCancelled(true);
    }

}