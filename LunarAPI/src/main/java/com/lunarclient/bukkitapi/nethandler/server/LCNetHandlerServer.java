package com.lunarclient.bukkitapi.nethandler.server;

import com.lunarclient.bukkitapi.nethandler.client.LCPacketClientVoice;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketVoiceMute;
import com.lunarclient.bukkitapi.nethandler.shared.LCNetHandler;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketVoiceChannelSwitch;

public interface LCNetHandlerServer extends LCNetHandler {

    void handleStaffModStatus(LCPacketStaffModStatus packet);
    void handleVoice(LCPacketClientVoice packet);
    void handleVoiceMute(LCPacketVoiceMute packet);
    void handleVoiceChannelSwitch(LCPacketVoiceChannelSwitch packet);
}