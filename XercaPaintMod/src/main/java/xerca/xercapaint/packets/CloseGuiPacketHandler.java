package xerca.xercapaint.packets;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import xerca.xercapaint.client.ClientPacketHandlers;

public final class CloseGuiPacketHandler {
    private CloseGuiPacketHandler() {
    }

    public static void handle(CloseGuiPacket payload, IPayloadContext context) {
        context.enqueueWork(() -> ClientPacketHandlers.closeGui());
    }
}
