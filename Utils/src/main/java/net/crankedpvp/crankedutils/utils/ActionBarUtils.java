package net.crankedpvp.crankedutils.utils;

import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import net.minecraft.server.v1_8_R3.PacketPlayOutChat;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class ActionBarUtils {
    private final PacketPlayOutChat packet;

    public ActionBarUtils(String text) {
        this.packet = new PacketPlayOutChat(IChatBaseComponent.ChatSerializer.a("{\"text\":\"" + text + "\"}"), (byte)2);
    }

    public void sendToPlayer(Player p) {
        (((CraftPlayer)p).getHandle()).playerConnection.sendPacket(this.packet);
    }

    public void sendToAll() {
        for (Player p : Bukkit.getServer().getOnlinePlayers())
            (((CraftPlayer)p).getHandle()).playerConnection.sendPacket(this.packet);
    }
}